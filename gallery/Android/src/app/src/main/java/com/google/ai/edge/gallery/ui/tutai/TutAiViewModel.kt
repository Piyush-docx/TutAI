package com.google.ai.edge.gallery.ui.tutai

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.edge.gallery.data.Model
import com.google.ai.edge.gallery.data.BuiltInTaskId
import com.google.ai.edge.gallery.data.UserProfileStore
import com.google.ai.edge.gallery.ui.llmchat.LlmChatModelHelper
import com.google.ai.edge.litertlm.Contents
import com.google.ai.edge.litertlm.ExperimentalApi
import com.google.ai.edge.litertlm.ExperimentalFlags
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

private const val TAG = "TutAiViewModel"
private val THINK_BLOCK_REGEX = Regex("<think>[\\s\\S]*?</think>", RegexOption.IGNORE_CASE)

// Cleans model output: strips LaTeX delimiters, markdown symbols, and special formatting
// that Qwen produces despite system prompt instructions.
private fun cleanModelOutput(text: String): String {
  var s = text
  // Remove display math blocks: $$...$$ and \[...\]
  s = s.replace(Regex("\\$\\$[\\s\\S]*?\\$\\$"), "")
  s = s.replace(Regex("\\\\\\[[\\s\\S]*?\\\\]"), "")
  // Remove inline math delimiters $...$ — keep the inner content
  s = s.replace(Regex("\\$([^$\n]+)\\$"), "$1")
  // Remove \(...\) inline math delimiters — keep inner content
  s = s.replace(Regex("\\\\\\(([\\s\\S]*?)\\\\\\)"), "$1")
  // Remove common LaTeX commands: \frac{a}{b} → a/b, \times → x, etc.
  s = s.replace(Regex("\\\\frac\\{([^}]+)\\}\\{([^}]+)\\}"), "$1/$2")
  s = s.replace(Regex("\\\\times"), "x")
  s = s.replace(Regex("\\\\div"), "/")
  s = s.replace(Regex("\\\\cdot"), ".")
  s = s.replace(Regex("\\\\[a-zA-Z]+\\{([^}]*)\\}"), "$1")
  s = s.replace(Regex("\\\\[a-zA-Z]+"), "")
  // Remove markdown: bold (**text** or __text__), italic (*text* or _text_), headers (#)
  s = s.replace(Regex("\\*\\*([^*]+)\\*\\*"), "$1")
  s = s.replace(Regex("__([^_]+)__"), "$1")
  s = s.replace(Regex("\\*([^*]+)\\*"), "$1")
  s = s.replace(Regex("_([^_]+)_"), "$1")
  s = s.replace(Regex("^#{1,6}\\s+", RegexOption.MULTILINE), "")
  // Strip emojis (Unicode emoji blocks)
  s = s.replace(Regex("[\\uD83C-\\uDBFF\\uDC00-\\uDFFF]|[\\u2600-\\u27FF]|[\\u2300-\\u23FF]|[\\uFE00-\\uFE0F]"), "")
  // Collapse excess blank lines
  s = s.replace(Regex("\n{3,}"), "\n\n")
  return s.trim()
}

const val TUTAI_MODEL_NAME = "Qwen3.5-0.8B-LiteRT"

enum class InferenceState { IDLE, LOADING, STREAMING, DONE, ERROR }

data class TutAiUiState(
  val answer: String = "",
  val state: InferenceState = InferenceState.IDLE,
  val error: String = "",
)

class TutAiViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(TutAiUiState())
  val uiState: StateFlow<TutAiUiState> = _uiState

  private var model: Model? = null
  private val initialized = AtomicBoolean(false)
  private val initializing = AtomicBoolean(false)
  @Volatile private var pendingQuestion: String? = null
  @Volatile private var currentContext: TutContext = TutContext()

  data class TutContext(val subject: String = "", val chapter: String = "", val topic: String = "")

  @OptIn(ExperimentalApi::class)
  fun initialize(context: Context, resolvedModel: Model, initialQuestion: String = "", tutContext: TutContext = TutContext()) {
    currentContext = tutContext
    if (initialQuestion.isNotBlank()) pendingQuestion = initialQuestion
    if (initialized.get()) {
      pendingQuestion?.let { q -> pendingQuestion = null; ask(q) }
      return
    }
    if (!initializing.compareAndSet(false, true)) return

    viewModelScope.launch(Dispatchers.Default) {
      _uiState.value = TutAiUiState(state = InferenceState.LOADING)
      model = resolvedModel
      val profile = UserProfileStore.load(context)
      val grade = profile?.cls ?: 5
      val basePrompt = context.resources
        .openRawResource(com.google.ai.edge.gallery.R.raw.tutai_system_prompt)
        .bufferedReader()
        .use { it.readText() }
      val level = when (grade) {
        1, 2 -> "Give one or two sentences. Use very simple words. Use examples from everyday life like food, toys, or animals."
        3, 4, 5 -> "Give two to four sentences. Use simple words. Include one relatable Indian example."
        else -> "Give up to six sentences. Use correct subject terms. Explain the concept then give one real-life example."
      }
      val systemPrompt = basePrompt
        .replace("{{GRADE}}", grade.toString())
        .replace("{{LEVEL}}", level)

      // Force Qwen3.5 ChatML format. LiteRT-LM defaults to Gemma4DataProcessor which applies
      // the wrong chat template. This overrides it with the correct im_start/im_end structure,
      // with an empty <think></think> block to suppress thinking before the answer.
      ExperimentalFlags.overwritePromptTemplate = """
        {%- if messages[0].role == 'system' %}<|im_start|>system
{{ messages[0].content }}<|im_end|>
{%- endif %}
{%- for message in messages %}
{%- if message.role == 'user' %}<|im_start|>user
{{ message.content }}<|im_end|>
<|im_start|>assistant
<think>

</think>

{%- elif message.role == 'assistant' %}{{ message.content }}<|im_end|>
{%- endif %}
{%- endfor %}""".trimIndent()

      LlmChatModelHelper.initialize(
        context = context,
        model = resolvedModel,
        taskId = BuiltInTaskId.LLM_CHAT,
        supportImage = false,
        supportAudio = false,
        systemInstruction = Contents.of(systemPrompt),
        onDone = { error ->
          ExperimentalFlags.overwritePromptTemplate = null
          if (error.isEmpty()) {
            initialized.set(true)
            val q = pendingQuestion
            if (q != null && q.isNotBlank()) {
              pendingQuestion = null
              ask(q)  // fire directly from ViewModel — no Compose race
            } else {
              _uiState.value = TutAiUiState(state = InferenceState.IDLE)
            }
          } else {
            Log.e(TAG, "Model init error: $error")
            initializing.set(false)
            _uiState.value = TutAiUiState(state = InferenceState.ERROR, error = error)
          }
        },
      )
    }
  }

  fun ask(question: String) {
    if (!initialized.get()) {
      pendingQuestion = question
      return
    }
    val m = model ?: return

    val ctx = currentContext
    val subjectLabel = SUBJECTS.find { it.id == ctx.subject }?.label ?: ctx.subject
    val input = buildString {
      if (subjectLabel.isNotBlank() && ctx.chapter.isNotBlank() && ctx.topic.isNotBlank()) {
        append("I am studying $subjectLabel, chapter ${ctx.chapter}, topic ${ctx.topic}. ")
      } else if (subjectLabel.isNotBlank() && ctx.chapter.isNotBlank()) {
        append("I am studying $subjectLabel, chapter ${ctx.chapter}. ")
      } else if (subjectLabel.isNotBlank()) {
        append("I am studying $subjectLabel. ")
      }
      append(question)
    }

    Log.d(TAG, "ask() input: $input")

    resetForNewQuestion()
    _uiState.value = TutAiUiState(state = InferenceState.STREAMING, answer = "")

    LlmChatModelHelper.runInference(
      model = m,
      input = input,
      resultListener = { token, done, thought ->
        if (done) {
          val noThink = THINK_BLOCK_REGEX.replace(_uiState.value.answer, "")
          val cleaned = cleanModelOutput(noThink)
          _uiState.value = _uiState.value.copy(answer = cleaned, state = InferenceState.DONE)
        } else if (thought == null) {
          // Only append tokens that are NOT part of the thought channel.
          _uiState.value = _uiState.value.copy(answer = _uiState.value.answer + token)
        }
      },
      cleanUpListener = {},
      onError = { err ->
        Log.e(TAG, "Inference error: $err")
        _uiState.value = TutAiUiState(state = InferenceState.ERROR, error = err)
      },
    )
  }

  fun stopResponse() {
    model?.let { LlmChatModelHelper.stopResponse(it) }
  }

  fun resetForNewQuestion() {
    model?.let { LlmChatModelHelper.resetConversation(model = it) }
  }

  override fun onCleared() {
    super.onCleared()
    model?.let { LlmChatModelHelper.cleanUp(it) {} }
    initialized.set(false)
    initializing.set(false)
  }
}
