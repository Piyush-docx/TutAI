package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.ai.edge.gallery.data.Model

private val AAccent     = Color(0xFFD8693A)
private val AAccentSoft = Color(0xFFF3D9C8)
private val AInk        = Color(0xFF2B2824)
private val AInk60      = Color(0x992B2824)
private val AInk25      = Color(0x402B2824)
private val APaper      = Color(0xFFFBFAF6)
private val APaper2     = Color(0xFFF3F0E8)

enum class AnswerMode { ASK, SIMPLIFY, TEACHER, HOMEWORK }

@Composable
fun AnswerScreen(
  initialQuestion: String,
  resolvedModel: Model,
  initialMode: AnswerMode = AnswerMode.ASK,
  subject: String = "",
  chapter: String = "",
  topic: String = "",
  onBack: () -> Unit,
  tutAiViewModel: TutAiViewModel = viewModel(),
) {
  val context = LocalContext.current
  val uiState by tutAiViewModel.uiState.collectAsState()

  var question by remember { mutableStateOf(initialQuestion) }
  var draft by remember { mutableStateOf("") }
  val keyboard = LocalSoftwareKeyboardController.current

  LaunchedEffect(Unit) {
    tutAiViewModel.initialize(
      context,
      resolvedModel,
      question,
      TutAiViewModel.TutContext(subject = subject, chapter = chapter, topic = topic),
    )
  }

  val submitDraft = {
    if (draft.isNotBlank()) {
      question = draft.trim()
      draft = ""
      keyboard?.hide()
      tutAiViewModel.ask(question)
    }
  }

  Surface(modifier = Modifier.fillMaxSize(), color = APaper) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
      // ── Top bar ───────────────────────────────────────────
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 10.dp),
      ) {
        IconButton(onClick = {
          tutAiViewModel.stopResponse()
          onBack()
        }, modifier = Modifier.size(36.dp)) {
          Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = AInk)
        }
      }

      // ── Question bubble ───────────────────────────────────
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(AAccentSoft)
          .border(1.5.dp, AInk25, RoundedCornerShape(12.dp))
          .padding(horizontal = 12.dp, vertical = 10.dp),
      ) {
        Text("\"$question\"", fontSize = 15.sp, color = AInk)
      }

      Spacer(modifier = Modifier.height(10.dp))

      // ── Answer content area ───────────────────────────────
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(14.dp))
          .background(APaper2)
          .border(1.5.dp, AInk25, RoundedCornerShape(14.dp))
          .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Box(
            modifier = Modifier
              .size(28.dp)
              .clip(CircleShape)
              .background(AAccentSoft),
            contentAlignment = Alignment.Center,
          ) {
            Text("◉", fontSize = 14.sp, color = AInk)
          }
          Text("Here's the answer", fontSize = 14.sp, color = AInk)

          if (uiState.state == InferenceState.LOADING || uiState.state == InferenceState.STREAMING) {
            Spacer(modifier = Modifier.width(6.dp))
            CircularProgressIndicator(
              modifier = Modifier.size(14.dp),
              color = AAccent,
              strokeWidth = 2.dp,
            )
          }
          if (uiState.state == InferenceState.STREAMING) {
            Spacer(modifier = Modifier.weight(1f))
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(AAccentSoft)
                .border(1.dp, AAccent, RoundedCornerShape(6.dp))
                .clickable { tutAiViewModel.stopResponse() }
                .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
              Text("Stop", fontSize = 12.sp, color = AAccent)
            }
          }
        }

        when (uiState.state) {
          InferenceState.ERROR -> {
            Text(
              text = "Something went wrong. Please try again.",
              fontSize = 14.sp,
              color = Color(0xFFB00020),
              lineHeight = 20.sp,
            )
          }
          InferenceState.LOADING -> {
            Text(
              text = "Loading model, please wait…",
              fontSize = 14.sp,
              color = AInk60,
              lineHeight = 20.sp,
            )
          }
          else -> {
            if (uiState.answer.isNotBlank()) {
              Text(
                text = uiState.answer,
                fontSize = 15.sp,
                color = AInk,
                lineHeight = 22.sp,
              )
            } else if (uiState.state == InferenceState.IDLE) {
              Text(
                text = "Thinking…",
                fontSize = 14.sp,
                color = AInk60,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // ── No memory notice ──────────────────────────────────
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(10.dp))
          .background(APaper2)
          .padding(horizontal = 11.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp),
      ) {
        Text("↻", fontSize = 13.sp, color = AInk60)
        Text(
          "Each answer is fresh — no chat memory between questions",
          fontSize = 11.sp,
          color = AInk60,
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // ── Ask your own question ─────────────────────────────
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(APaper2)
          .border(1.5.dp, AInk25, RoundedCornerShape(12.dp))
          .padding(start = 14.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        OutlinedTextField(
          value = draft,
          onValueChange = { draft = it },
          placeholder = { Text("Ask your own question…", fontSize = 14.sp, color = AInk60) },
          singleLine = true,
          modifier = Modifier.weight(1f),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
          ),
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
          keyboardActions = KeyboardActions(onSend = { submitDraft() }),
        )
        Box(
          modifier = Modifier
            .size(38.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (draft.isNotBlank()) AAccent else APaper2)
            .clickable { submitDraft() },
          contentAlignment = Alignment.Center,
        ) {
          Text("↑", fontSize = 17.sp, color = if (draft.isNotBlank()) Color.White else AInk60)
        }
      }
    }
  }
}
