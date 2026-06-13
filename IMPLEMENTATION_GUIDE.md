# TutAI Text-Based Content Format — Implementation Guide

## Overview
This guide explains the new **concept-based JSON format** for Classes 1–5 and how to integrate it into the TutAI Android app.

---

## What Changed?

### Before (Markdown)
```markdown
| 6   |     |     | Time |     |
| --- | --- | --- | ---- | --- |
Sampada' s Day
3. Read a story
| 1. Get up for |        | 2. Eat breakfast |     |           |
...
[Many tables and blanks that reference images]
```

**Problem**: Worksheet structure, no semantic meaning, images lost.

### After (Concept JSON)
```json
{
  "concepts": [
    {
      "id": "time_class1_001",
      "title": "Parts of the Day",
      "explanation": "A day has different parts: morning, afternoon, evening, night...",
      "examples": [
        {
          "type": "real_world",
          "text": "Sampada gets up in the morning..."
        }
      ],
      "practice_exercises": [
        {
          "type": "classification",
          "question": "Which activities happen in the morning?",
          "answer": "Getting up, eating breakfast, going to school",
          "explanation": "..."
        }
      ]
    }
  ]
}
```

**Benefits**:
- Semantic learning units, not worksheet pages
- Text-based, model-friendly
- Structured exercises for quiz/practice modes
- Easy to query by topic, difficulty, learning objective

---

## File Structure

```
/content/
  /concepts/                    ← New directory for JSON concepts
    /class1/
      /math/
        Chapter_01_Shapes.json
        Chapter_02_Numbers.json
        ...
      /english/
        Chapter_01_Letters.json
        ...
    /class2/
      /math/
        ...
    .../class5/
    
  /markdown/                    ← Old format (keeping for reference)
    /class1/
      /math/
        Chapter_01_Shapes.md
        ...
```

---

## Conversion Process

### Step 1: Extract Semantic Content from Markdown
Use the provided Python script to create templates:

```bash
python3 scripts/markdown_to_concepts.py 1 content/markdown/class1/math/Chapter_6_Time.md output/
```

This generates a **template** with:
- Basic metadata
- Placeholder concepts
- Empty examples and exercises

### Step 2: Enrich with Learning Content
Manually fill in (or use LLM-assisted generation):

1. **Explanation**: Clear, age-appropriate description (2-3 sentences)
2. **Examples**: 2-3 real-world or analogical examples
3. **Learning Objectives**: 3-4 specific skills students should gain
4. **Practice Exercises**: 4-6 exercises of different types
5. **Common Misconceptions**: 1-3 typical student errors and clarifications
6. **Vocabulary**: Key terms with student-friendly definitions

### Step 3: Validate and Cross-Link
- Cross-reference related concepts using `related_concepts` IDs
- Ensure difficulty progression (easy → medium → hard)
- Verify exercises test the stated learning objectives
- Check that examples use age-appropriate language

### Step 4: Deploy to App

Add JSON loading in Android:

```kotlin
// Load concepts from assets
val conceptJson = context.assets.open("concepts/class1/math/Chapter_06_Time.json")
                              .bufferedReader()
                              .use { it.readText() }
val concepts = Json.decodeFromString<ConceptChapter>(conceptJson)

// Display concepts in UI
concepts.concepts.forEach { concept ->
    displayConcept(concept)
}
```

---

## Content Format Details

### Concept ID Naming
Format: `subject_class_chapter_sequence`

Examples:
- `time_class1_001` — First concept, Class 1 Time chapter
- `math_class1_012_003` — Third concept, Class 1 Chapter 12 (Money)
- `english_class2_005_002` — Second concept, Class 2 Chapter 5 (English)

### Difficulty Levels

| Level | Description | Example |
|-------|-------------|---------|
| **easy** | Basic concept recognition, simple examples | "Name the parts of the day" |
| **medium** | Combination of concepts, comparison, reasoning | "Sequence activities in order" |
| **hard** | Problem-solving, real-world application, analysis | "Decide what to do based on time constraints" |

### Exercise Types

| Type | Purpose | Example |
|------|---------|---------|
| **classification** | Group items by category | "Which activities happen in the morning?" |
| **sequencing** | Put items in correct order | "Put activities in the order they happen" |
| **comparison** | Compare quantities or concepts | "Which takes longer: brushing teeth or sleeping?" |
| **matching** | Connect related items | "Match time of day to activity" |
| **fill_in_blank** | Complete sentences | "I get up in the _____" |
| **multiple_choice** | Select correct answer | "Which sentence makes sense?" |
| **problem_solving** | Scenario-based reasoning | "It's evening and you're tired. What should you do?" |

---

## Integration with TutAI App

### 1. Data Model (Kotlin)

```kotlin
// In gallery/Android/src/app/src/main/java/com/google/ai/edge/gallery/data/

@Serializable
data class ConceptChapter(
    val metadata: Metadata,
    val concepts: List<Concept>,
    val assessment: Assessment
)

@Serializable
data class Metadata(
    val `class`: Int,
    val subject: String,
    val chapter: String,
    val chapter_number: Int,
    val curriculum: String,
    val grade_level: String
)

@Serializable
data class Concept(
    val id: String,
    val title: String,
    val difficulty: String,  // easy, medium, hard
    val age_group: String,
    val explanation: String,
    val examples: List<Example>,
    val learning_objectives: List<String>,
    val practice_exercises: List<Exercise>,
    val common_misconceptions: List<Misconception>,
    val related_concepts: List<String>,
    val vocabulary: List<VocabularyItem>
)

@Serializable
data class Example(
    val type: String,  // real_world, activity_sequence, analogy, visual_description
    val text: String,
    val key_concept: String
)

@Serializable
data class Exercise(
    val type: String,  // classification, sequencing, matching, etc.
    val question: String,
    val answer: String,
    val explanation: String
)

@Serializable
data class Misconception(
    val misconception: String,
    val clarification: String
)

@Serializable
data class VocabularyItem(
    val term: String,
    val definition: String
)

@Serializable
data class Assessment(
    val learning_outcomes: List<String>,
    val difficulty_progression: List<String>,
    val time_on_topic: String
)
```

### 2. Content Loading

```kotlin
// ContentRepository.kt
class ContentRepository(private val context: Context) {
    
    suspend fun loadConcept(
        className: Int,
        subject: String,
        chapterNumber: Int
    ): ConceptChapter = withContext(Dispatchers.IO) {
        val filename = "concepts/class$className/${subject.lowercase()}/Chapter_${String.format("%02d", chapterNumber)}.json"
        val json = context.assets.open(filename).bufferedReader().use { it.readText() }
        Json.decodeFromString(json)
    }
    
    suspend fun searchConcepts(
        className: Int,
        difficulty: String? = null,
        keyword: String? = null
    ): List<Concept> {
        // Load all concepts for class, filter by difficulty/keyword
    }
}
```

### 3. UI Display

```kotlin
// ConceptScreen.kt
@Composable
fun ConceptScreen(concept: Concept) {
    LazyColumn {
        item { 
            ConceptHeader(concept.title, concept.difficulty)
        }
        
        item { 
            Text("Learn", style = MaterialTheme.typography.headlineSmall)
            Text(concept.explanation)
        }
        
        item { 
            Text("Examples", style = MaterialTheme.typography.headlineSmall)
            concept.examples.forEach { example ->
                ConceptExample(example)
            }
        }
        
        item { 
            Text("Practice", style = MaterialTheme.typography.headlineSmall)
            concept.practice_exercises.forEach { exercise ->
                PracticeExercise(exercise)
            }
        }
        
        item { 
            Text("Vocabulary", style = MaterialTheme.typography.headlineSmall)
            concept.vocabulary.forEach { vocab ->
                VocabularyCard(vocab)
            }
        }
    }
}

@Composable
fun PracticeExercise(exercise: Exercise) {
    // Different layouts based on exercise.type
    when (exercise.type) {
        "classification" -> ClassificationExercise(exercise)
        "sequencing" -> SequencingExercise(exercise)
        "matching" -> MatchingExercise(exercise)
        else -> DefaultExercise(exercise)
    }
}
```

---

## Migration Timeline

### Phase 1: Pilot (Weeks 1–2)
- Convert Class 1, Math, Chapters 1–3 to concept JSON
- Test app loading and display
- Gather feedback on format

### Phase 2: Scale (Weeks 3–6)
- Complete Class 1 Math (all chapters)
- Convert Class 1 English
- Optimize based on Phase 1 feedback

### Phase 3: Extend (Weeks 7–10)
- Classes 2–5 (similar process)
- Classes 6–8 conversion from markdown

### Phase 4: Enhancement (Weeks 11+)
- Add AI-generated examples for complex concepts
- Implement adaptive difficulty based on student performance
- Add video/audio descriptions (future)

---

## Quality Checklist

Before marking a concept as complete:

- [ ] Title is clear and student-friendly
- [ ] Explanation is 2-3 sentences, age-appropriate
- [ ] Examples cover real-world, analogical, and visual types
- [ ] Learning objectives are specific and testable
- [ ] Practice exercises include 4-6 different types
- [ ] Answers and explanations are accurate and helpful
- [ ] Common misconceptions address typical student errors
- [ ] Vocabulary terms are defined simply
- [ ] Related concepts are cross-referenced
- [ ] Difficulty progression is appropriate

---

## Tools & Scripts

### `markdown_to_concepts.py`
Semi-automated conversion from markdown to JSON templates.

```bash
python3 scripts/markdown_to_concepts.py <class> <markdown_file> [output_dir]
```

### `validate_concepts.py` (TODO)
Validate JSON structure and content quality.

```bash
python3 scripts/validate_concepts.py <concepts_dir>
```

### `generate_examples.py` (TODO)
Use Claude API to generate examples and exercises for concepts.

```bash
python3 scripts/generate_examples.py <concepts_file> --model claude-opus
```

---

## Example: Complete Concept Conversion

See `/content/concepts/class1/math/Chapter_06_Time.json` for a fully worked example with:
- 3 related concepts (parts of day, sequencing, duration)
- Multiple example types
- 4-6 exercises per concept
- Common misconceptions and vocabulary

---

## Next Steps

1. ✅ Define format spec → `CONTENT_FORMAT_SPEC.md`
2. ✅ Create sample concept → `Chapter_06_Time.json`
3. ✅ Build conversion script → `markdown_to_concepts.py`
4. ⏳ Convert Class 1 Math chapters (pilot)
5. ⏳ Integrate into Android app (data model, UI)
6. ⏳ Validate with test users (teachers, students)
7. ⏳ Scale to remaining classes

---

## Questions?

Refer to:
- **Format**: `CONTENT_FORMAT_SPEC.md`
- **Sample**: `content/concepts/class1/math/Chapter_06_Time.json`
- **Script**: `scripts/markdown_to_concepts.py`
