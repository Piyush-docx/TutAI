# TutAI App Integration: Using Concept Format

## How the New Format Powers App Modes

The concept-based JSON format directly enables TutAI's core modes: **Tutor**, **Quiz**, **Revision**, and **Practice**.

**⚠️ Critical Design Note:** This document uses **minimal, focused context** for all model prompts. Why? The model has a finite token budget (response must fit 50-400 words per design constraints). Including all concept fields (full explanations, all examples, all vocabulary, all misconceptions) bloats the prompt to 1000+ tokens, leaving little room for actual reasoning. **Only send context the model needs to answer this specific question.** UI shows full concept; model gets focused excerpt.

---

## 1. Tutor Mode: Single-Prompt Q&A

### Current Flow (Model Integration)
User asks question → Model generates answer

### Enhanced Flow (Concept-Based, Minimal Context)
User selects concept → App shows UI with concept + vocab → User asks question → Model answers using **minimal, focused context only**

**Why minimal context?** The model has a token budget. Sending 800+ tokens of context means fewer tokens for reasoning and response. Response must fit 50-400 words (design constraint). Focus context on what the model *actually needs* to answer well.

**Example:**
```
User selects: "Parts of the Day"
↓
App shows:
- Title: "Parts of the Day"
- Explanation: "A day has 4 parts: morning, afternoon, evening, night"
- 2-3 key vocab terms (not all 8)
↓
User asks: "Why do we call it morning?"
↓
Model receives:
  - Topic name
  - One-sentence core idea
  - 2-3 vocab definitions (relevant to question)
  - 1 common misconception (if applicable)
↓
Model answers in 50-150 words (focused, clear)
```

### Implementation

```kotlin
// TutorMode.kt
@Composable
fun TutorConceptScreen(concept: Concept) {
    var userQuestion by remember { mutableStateOf("") }
    var modelAnswer by remember { mutableStateOf("") }
    
    Column {
        // Show only essential concept info in UI
        Text(concept.title, style = MaterialTheme.typography.headlineMedium)
        Text(concept.explanation, style = MaterialTheme.typography.bodyMedium)
        
        // Show only 2-3 most important vocab terms
        Text("Key Words:", style = MaterialTheme.typography.titleSmall)
        concept.vocabulary.take(3).forEach { vocab ->
            Text("${vocab.term}: ${vocab.definition}", 
                style = MaterialTheme.typography.bodySmall)
        }
        
        // User asks question
        OutlinedTextField(
            value = userQuestion,
            onValueChange = { userQuestion = it },
            label = { Text("Ask a question about ${concept.title}") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Button(onClick = {
            // Build MINIMAL prompt with only focused context
            val systemPrompt = buildMinimalTutorPrompt(concept)
            askModel(systemPrompt, userQuestion) { answer ->
                modelAnswer = answer
            }
        }) {
            Text("Ask")
        }
        
        if (modelAnswer.isNotEmpty()) {
            Text("Answer:", style = MaterialTheme.typography.headlineSmall)
            Text(modelAnswer)
        }
    }
}

fun buildMinimalTutorPrompt(concept: Concept): String {
    // Extract first sentence of explanation only
    val coreConcept = concept.explanation.split(".")[0].trim()
    
    // Get 2-3 most relevant vocab terms
    val keyVocab = concept.vocabulary.take(2)
        .joinToString("; ") { "${it.term}: ${it.definition}" }
    
    // Include ONE misconception if it exists
    val misconceptionContext = if (concept.common_misconceptions.isNotEmpty()) {
        val m = concept.common_misconceptions[0]
        "\nCommon mistake: Students think '${m.misconception}'. Actually: ${m.clarification}"
    } else {
        ""
    }
    
    return """
    You are a tutor for Class ${concept.age_group} students (ages 6-11).
    
    Teaching topic: ${concept.title}
    Core idea: $coreConcept
    
    Key vocabulary: $keyVocab$misconceptionContext
    
    Guidelines:
    - Keep response to 75-150 words maximum
    - Use very simple language (Class ${concept.age_group} level)
    - Give one concrete example from the student's daily life
    - If the student is confused, break it into smaller ideas
    """.trimIndent()
}

// Alternative: Adaptive context based on follow-up question sophistication
fun buildAdaptiveTutorPrompt(concept: Concept, userQuestion: String): String {
    val coreConcept = concept.explanation.split(".")[0].trim()
    val keyVocab = concept.vocabulary.take(2)
        .joinToString("; ") { "${it.term}: ${it.definition}" }
    
    // If question seems to address a common mistake, add that context
    val misconceptionContext = if (concept.common_misconceptions.isNotEmpty() &&
        userQuestion.lowercase().contains(
            concept.common_misconceptions[0].misconception.lowercase()
        )) {
        val m = concept.common_misconceptions[0]
        "\nThe student might be thinking: '${m.misconception}'. Correct them gently: ${m.clarification}"
    } else {
        ""
    }
    
    // If question asks for examples, mention we have them but keep it brief
    val exampleHint = if (userQuestion.lowercase().contains("example") || 
                          userQuestion.lowercase().contains("like")) {
        "\nYou can give a concrete example from the student's daily life."
    } else {
        ""
    }
    
    return """
    You are a tutor for Class ${concept.age_group} students (ages 6-11).
    
    Teaching topic: ${concept.title}
    Core idea: $coreConcept
    Key vocabulary: $keyVocab$misconceptionContext$exampleHint
    
    Keep response to 75-150 words. Use simple language.
    """.trimIndent()
}
```

### Why This Works Better

| Aspect | Old (Full Context) | New (Minimal) |
|--------|-------------------|---------------|
| **Context tokens** | 1000+ | 200-300 |
| **Model focus** | Scattered | Concentrated |
| **Response quality** | Diluted | Sharp |
| **Token budget for response** | Low | Higher |
| **Response coherence** | Weak | Strong |

### What Gets Excluded (On Purpose)

❌ All learning objectives (too many, model doesn't need them)  
❌ All examples upfront (model can generate its own when asked)  
❌ All vocabulary (only 2-3 most relevant)  
❌ All misconceptions (only the most common one)  

✅ These go in the **UI** where students read them, not in the model prompt.

### Progressive Context (Optional)

If user asks a follow-up question that indicates confusion:

```kotlin
if (userQuestion.contains("but") || userQuestion.contains("confused")) {
    // User is confused; add one clarification example
    systemPrompt += "\nThe student seems confused. Try explaining with a concrete, everyday example."
}
```

This keeps context minimal by default, expands only when needed.

---

## 2. Quiz Mode: Auto-Generated from Exercises

### Current Flow
Static quiz questions → Fixed answers

### Enhanced Flow
Exercises from concepts → Shuffle types → Track performance → Adaptive difficulty

**Example:**
```json
{
  "practice_exercises": [
    {
      "type": "classification",
      "question": "Which activities happen in the morning?",
      "answer": "Getting up, eating breakfast, going to school",
      "explanation": "..."
    },
    {
      "type": "sequencing",
      "question": "Put these in order: Sleep, Play, Get up, Eat lunch",
      "answer": "Get up, Eat lunch, Play, Sleep",
      "explanation": "..."
    }
  ]
}
```

### Implementation

```kotlin
// QuizMode.kt
data class QuizQuestion(
    val concept_id: String,
    val exercise: Exercise,
    val user_answer: String? = null,
    val is_correct: Boolean? = null,
    val attempt_number: Int = 1
)

class QuizViewModel(private val contentRepo: ContentRepository) : ViewModel() {
    val currentQuestion = mutableStateOf<QuizQuestion?>(null)
    val score = mutableStateOf(0)
    val totalQuestions = mutableStateOf(0)
    
    fun loadQuiz(className: Int, subject: String, chapterNumber: Int) {
        viewModelScope.launch {
            val chapter = contentRepo.loadConcept(className, subject, chapterNumber)
            val allExercises = chapter.concepts.flatMap { concept ->
                concept.practice_exercises.map { exercise ->
                    QuizQuestion(
                        concept_id = concept.id,
                        exercise = exercise
                    )
                }
            }
            // Shuffle and load
            val shuffled = allExercises.shuffled()
            totalQuestions.value = shuffled.size
            currentQuestion.value = shuffled.firstOrNull()
        }
    }
    
    fun submitAnswer(userAnswer: String) {
        val question = currentQuestion.value ?: return
        val isCorrect = checkAnswer(userAnswer, question.exercise)
        
        currentQuestion.value = question.copy(
            user_answer = userAnswer,
            is_correct = isCorrect,
            attempt_number = question.attempt_number + 1
        )
        
        if (isCorrect) score.value++
    }
    
    private fun checkAnswer(userAnswer: String, exercise: Exercise): Boolean {
        // For classification/sequencing: check key items present
        // For comparison: check direction (longer/shorter)
        // For matching: check pairs
        return userAnswer.contains(exercise.answer, ignoreCase = true)
        // TODO: More sophisticated matching
    }
}

@Composable
fun QuizScreen(viewModel: QuizViewModel) {
    val question = viewModel.currentQuestion.value ?: return
    var userAnswer by remember { mutableStateOf("") }
    
    Column {
        Text("Question ${viewModel.totalQuestions.value - (viewModel.totalQuestions.value - 1)} / ${viewModel.totalQuestions.value}")
        
        // Display exercise based on type
        when (question.exercise.type) {
            "classification" -> ClassificationQuiz(question.exercise, userAnswer) { userAnswer = it }
            "sequencing" -> SequencingQuiz(question.exercise, userAnswer) { userAnswer = it }
            "multiple_choice" -> MultipleChoiceQuiz(question.exercise, userAnswer) { userAnswer = it }
            else -> DefaultQuiz(question.exercise, userAnswer) { userAnswer = it }
        }
        
        Button(onClick = {
            viewModel.submitAnswer(userAnswer)
            if (question.is_correct == true) {
                // Load next question
                viewModel.loadNextQuestion()
            }
        }) {
            Text("Check Answer")
        }
        
        if (question.is_correct != null) {
            if (question.is_correct!!) {
                Text("Correct! ${question.exercise.explanation}", color = Color.Green)
            } else {
                Text("Try again. Hint: ${question.exercise.explanation}", color = Color.Red)
            }
        }
    }
}

@Composable
fun ClassificationQuiz(
    exercise: Exercise,
    selectedAnswer: String,
    onAnswerChange: (String) -> Unit
) {
    // Parse question to extract options
    // Show checkboxes for each option
    // Track selected items
    Text(exercise.question)
    // UI for classification
}

@Composable
fun SequencingQuiz(
    exercise: Exercise,
    selectedOrder: String,
    onOrderChange: (String) -> Unit
) {
    // Extract items from question
    // Show drag-and-drop or numbered list UI
    // Track order
    Text(exercise.question)
    // UI for sequencing
}
```

---

## 3. Revision Mode: Concept-Based Review

### Flow
Show all concepts for a chapter → Focus on weaker areas → Model explains misconceptions

**Implementation:**

```kotlin
// RevisionMode.kt
@Composable
fun RevisionScreen(
    className: Int,
    subject: String,
    chapterNumber: Int
) {
    val chapter = remember { mutableStateOf<ConceptChapter?>(null) }
    
    LaunchedEffect(className, subject, chapterNumber) {
        chapter.value = contentRepo.loadConcept(className, subject, chapterNumber)
    }
    
    val ch = chapter.value ?: return
    
    LazyColumn {
        items(ch.concepts.size) { index ->
            val concept = ch.concepts[index]
            var isExpanded by remember { mutableStateOf(false) }
            
            ConceptCard(
                concept = concept,
                isExpanded = isExpanded,
                onExpandChange = { isExpanded = it }
            ) {
                if (isExpanded) {
                    // Show explanation
                    Text(concept.explanation, style = MaterialTheme.typography.bodySmall)
                    
                    // Show misconceptions with model-based clarifications
                    concept.common_misconceptions.forEach { misconception ->
                        MisconceptionCard(
                            misconception = misconception,
                            onAskModel = { userQuestion ->
                                askModel(
                                    systemPrompt = "You are correcting a common student misconception. " +
                                                  "Misconception: ${misconception.misconception}. " +
                                                  "Clarification: ${misconception.clarification}",
                                    userQuestion = userQuestion
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MisconceptionCard(
    misconception: Misconception,
    onAskModel: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Text("❌ Common Mistake: ${misconception.misconception}", color = Color.Red)
        Text("✓ Remember: ${misconception.clarification}", color = Color.Green)
        
        Button(onClick = { onAskModel("Explain this more") }) {
            Text("Need help?")
        }
    }
}
```

---

## 4. Practice Mode: Progressive Difficulty

### Flow
Select concept → Start with "easy" exercises → Track correct answers → Unlock "medium" and "hard"

**Implementation:**

```kotlin
// PracticeMode.kt
class PracticeViewModel : ViewModel() {
    fun loadConceptExercisesByDifficulty(
        concept: Concept,
        difficulty: String
    ): List<Exercise> {
        return when (difficulty) {
            "easy" -> concept.practice_exercises.filter { 
                it.type in listOf("classification", "fill_in_blank") 
            }
            "medium" -> concept.practice_exercises.filter { 
                it.type in listOf("sequencing", "comparison", "matching") 
            }
            "hard" -> concept.practice_exercises.filter { 
                it.type == "problem_solving" 
            }
            else -> concept.practice_exercises
        }
    }
    
    fun unlockDifficulty(currentDifficulty: String, score: Int): String? {
        return when {
            currentDifficulty == "easy" && score >= 4 -> "medium"  // 4+ correct out of 5
            currentDifficulty == "medium" && score >= 4 -> "hard"
            else -> null
        }
    }
}

@Composable
fun PracticeScreen(concept: Concept) {
    val viewModel: PracticeViewModel = viewModel()
    var currentDifficulty by remember { mutableStateOf("easy") }
    var score by remember { mutableStateOf(0) }
    
    val exercises = viewModel.loadConceptExercisesByDifficulty(concept, currentDifficulty)
    
    Column {
        Text("Difficulty: $currentDifficulty", style = MaterialTheme.typography.headlineSmall)
        Text("Score: $score/${exercises.size}")
        
        LazyColumn {
            items(exercises) { exercise ->
                PracticeExerciseUI(exercise) { isCorrect ->
                    if (isCorrect) score++
                    
                    val unlockedDifficulty = viewModel.unlockDifficulty(currentDifficulty, score)
                    if (unlockedDifficulty != null && score == exercises.size) {
                        currentDifficulty = unlockedDifficulty
                        score = 0
                    }
                }
            }
        }
    }
}
```

---

## 5. Prompt Engineering: Using Concepts (Minimal Context)

### Principle: Only Include Context the Model Actually Needs

**Why?** Token budget is fixed. Every token of context is a token NOT used for reasoning and response. The model must compress its answer into 50-400 words (design constraint). Keep context **sharp and focused**.

### Minimal System Prompt Template

```
You are an offline AI tutor for Class [1-5] students (ages 6-11).

Topic: [CONCEPT_TITLE]

Core idea: [ONE_SENTENCE_EXPLANATION]

Key vocabulary: [2-3 TERMS WITH DEFINITIONS]

[IF APPLICABLE: Common misconception: [MISTAKE]. Actually: [CORRECTION]]

Keep response to 75-150 words. Use simple language. Give concrete examples.
```

### What Gets Excluded (On Purpose)

❌ All learning objectives (not needed for answering a question)  
❌ All examples (model generates its own when relevant)  
❌ All vocabulary (only 2-3 most relevant)  
❌ All misconceptions (only the most common one)  

### Implementation: Minimal Tutor Prompt

```kotlin
fun buildMinimalTutorPrompt(concept: Concept): String {
    // Extract first sentence only (core idea)
    val coreConcept = concept.explanation.split(".")[0].trim()
    
    // Get only 2-3 most relevant vocab terms
    val keyVocab = concept.vocabulary.take(2)
        .joinToString("; ") { "${it.term}: ${it.definition}" }
    
    // Include only ONE misconception (the most common)
    val misconceptionContext = if (concept.common_misconceptions.isNotEmpty()) {
        val m = concept.common_misconceptions[0]
        "Common misconception: Students think '${m.misconception}'. Actually: ${m.clarification}"
    } else {
        ""
    }
    
    return """
        You are a tutor for Class ${concept.age_group} students (ages 6-11).
        
        Topic: ${concept.title}
        Core idea: $coreConcept
        
        Key vocabulary: $keyVocab
        
        $misconceptionContext
        
        Keep response to 75-150 words maximum. Use very simple language.
        Give one concrete example from the student's daily life.
    """.trimIndent()
}

// In TutAiViewModel
fun askModel(concept: Concept, userQuestion: String) {
    val systemPrompt = buildMinimalTutorPrompt(concept)
    val response = inferenceHelper.streamInference(
        systemPrompt = systemPrompt,
        userPrompt = userQuestion,
        onResponse = { response ->
            // Update UI
        }
    )
}
```

### Progressive Context (Add Only If Needed)

For follow-up questions that indicate confusion, add one relevant example:

```kotlin
fun buildAdaptivePrompt(concept: Concept, userQuestion: String, 
                        previousResponse: String): String {
    val base = buildMinimalTutorPrompt(concept)
    
    // Detect confusion signals
    val isConfused = userQuestion.lowercase().contains("confused") ||
                     userQuestion.lowercase().contains("don't understand") ||
                     userQuestion.lowercase().contains("why")
    
    if (isConfused && concept.examples.isNotEmpty()) {
        val example = concept.examples.first()
        return base + "\n\nExample to clarify: ${example.text}"
    }
    
    return base
}
```

### Context Budget Analysis

| Component | Tokens | Included? | Why? |
|-----------|--------|-----------|------|
| Tutor role + topic | 20 | ✅ | Essential |
| Core explanation | 30-50 | ✅ | Essential |
| 2-3 vocab terms | 40-60 | ✅ | Essential |
| 1 misconception | 20-30 | ✅ | Common errors |
| ALL learning objectives | 50-80 | ❌ | Bloat; not needed |
| ALL examples | 100+ | ❌ | Bloat; model can generate |
| ALL vocabulary | 200+ | ❌ | Bloat; only need 2-3 |
| ALL misconceptions | 100+ | ❌ | Bloat; only need most common |
| **TOTAL** | **110-160** | ✅ | Focused, efficient |

**Old approach (full context):** 1000+ tokens → model struggles  
**New approach (minimal):** 110-160 tokens → model focuses → better response

---

## Summary

| Mode | Uses From Concepts | Benefit |
|------|-------------------|---------|
| **Tutor** | explanation, examples, vocabulary | Model answers in concept context |
| **Quiz** | practice_exercises | Auto-generated, varied, graded |
| **Revision** | common_misconceptions | Focused review of problem areas |
| **Practice** | practice_exercises + difficulty | Progressive skill building |

All modes are powered by the same semantic content, enabling:
- Consistency across modes
- Reusable exercises
- Easy content updates
- AI-friendly structure

---

## Next: Start the Pilot

With this format ready, the next steps are:
1. Convert 3-5 Class 1 chapters
2. Integrate JSON loading into Android app
3. Test each app mode (Tutor, Quiz, Practice, Revision)
4. Gather feedback and iterate
