# TutAI Content Format Specification

## Problem
Classes 1–5 curriculum materials are image-heavy PDFs with visual worksheets, tables, and diagrams. Markdown extraction preserves visual structure but loses semantic meaning, making it unsuitable for a text-based AI tutor that cannot process images.

## Solution: Concept-Based JSON Format

A structured, semantic format that converts visual/worksheet content into **learning concepts** with **text-based explanations, examples, and exercises**.

---

## Schema: Concept Format (JSON)

```json
{
  "metadata": {
    "class": 1,
    "subject": "Math",
    "chapter": "Time",
    "chapter_number": 6,
    "curriculum": "NCERT 2024",
    "grade_level": "Class 1"
  },
  "concepts": [
    {
      "id": "time_001",
      "title": "Daily Routine and Time Sequence",
      "difficulty": "easy",
      "age_group": "5-6",
      
      "explanation": "A day has different times when we do different activities. We do some activities in the morning, some in the afternoon, and some in the evening and night.",
      
      "examples": [
        {
          "type": "real_world",
          "text": "Sampada gets up in the morning for school. She eats breakfast, then goes to school.",
          "key_concept": "Morning activities happen at the start of the day"
        },
        {
          "type": "activity_sequence",
          "text": "Morning: Get up, eat breakfast, go to school. Afternoon: Eat lunch, study. Evening: Play. Night: Go to bed.",
          "key_concept": "Activities happen in a particular order during the day"
        }
      ],
      
      "learning_objectives": [
        "Identify morning, afternoon, evening, and night activities",
        "Sequence daily activities in the correct order",
        "Understand that different activities happen at different times"
      ],
      
      "practice_exercises": [
        {
          "type": "classification",
          "question": "Which of these activities do you do in the morning? (Getting up, eating breakfast, going to school, playing in the park)",
          "answer": "Getting up, eating breakfast, going to school",
          "explanation": "These are the activities we typically do at the start of the day."
        },
        {
          "type": "sequencing",
          "question": "Put these activities in order: Sleep, Eat lunch, Get up, Go to school",
          "answer": "Get up, Go to school, Eat lunch, Sleep",
          "explanation": "This is the correct order of activities in a day."
        },
        {
          "type": "comparison",
          "question": "Which activity takes longer: Playing for 5 minutes or sleeping for 8 hours?",
          "answer": "Sleeping for 8 hours",
          "explanation": "8 hours is much more time than 5 minutes. We need to understand duration."
        }
      ],
      
      "common_misconceptions": [
        {
          "misconception": "Night is part of the evening",
          "clarification": "Night and evening are different times. Evening is after afternoon, and night is when it is very dark and we sleep."
        }
      ],
      
      "related_concepts": ["time_002", "time_003"],
      
      "vocabulary": [
        {
          "term": "Morning",
          "definition": "The early part of the day when the sun rises, from about 5 AM to 12 PM"
        },
        {
          "term": "Evening",
          "definition": "The time of day after afternoon and before night, when the sun sets"
        },
        {
          "term": "Sequence",
          "definition": "The order in which things happen"
        }
      ]
    }
  ],
  
  "assessment": {
    "learning_outcomes": [
      "Students can identify activities in different times of the day",
      "Students can sequence a series of daily activities correctly"
    ],
    "difficulty_progression": ["easy", "medium", "hard"],
    "time_on_topic": "15-20 minutes"
  }
}
```

---

## Format Characteristics

### 1. **Metadata**
- Identifies class, subject, chapter, curriculum standard
- Enables filtering and navigation in the app

### 2. **Concepts** (array)
Each concept represents a **learnable unit**, not a worksheet page.

- **id**: Unique identifier (e.g., `time_001`)
- **title**: Clear, student-friendly learning goal
- **difficulty**: `easy`, `medium`, `hard` for progressive learning
- **explanation**: Plain text, age-appropriate description
- **examples**: Real-world or contextual scenarios
  - `real_world`: Everyday examples
  - `activity_sequence`: Step-by-step actions
  - `analogy`: Comparison to known concepts
  - `visual_description`: Text description of visual concept
  
- **learning_objectives**: What the student should be able to do
- **practice_exercises**: Interactive or thought exercises
  - `classification`: Group items by category
  - `sequencing`: Order items correctly
  - `comparison`: Compare quantities or concepts
  - `fill_in_blank`: Complete statements
  - `problem_solving`: Short scenario-based questions
  - `matching`: Connect related items
  
- **common_misconceptions**: Address typical errors
- **related_concepts**: Cross-references to other concepts (for deeper learning)
- **vocabulary**: Definitions of key terms

### 3. **Assessment**
- Expected learning outcomes
- Difficulty progression for scaffold learning
- Recommended time per topic

---

## Benefits for TutAI

1. **Model-Friendly**: Plain text explanations, no image dependency
2. **Queryable**: Filter by class, subject, topic, difficulty, learning objective
3. **Progressive**: Easy → Medium → Hard progression built-in
4. **Interactive**: Structured exercises for quiz/practice modes
5. **Semantic**: AI can understand learning intent, not just worksheet structure
6. **Extensible**: Add new exercise types, assessments, or concept relationships

---

## Migration Path

### Phase 1: Class 1–5 (Image-Heavy)
- Extract semantic meaning from PDFs and worksheets
- Build concept-based JSON files
- Focus on text descriptions of visual content
- Include practice exercises for each concept

### Phase 2: Class 6–8 (Text-Heavy)
- Convert existing markdown to concept JSON
- Reorganize by learning outcomes rather than page structure
- Add more complex exercises and reasoning

### Phase 3: Integration
- Build app screens to load and display concepts
- Implement quiz/practice modes from structured exercises
- Use concept relationships for revision and deeper learning

---

## Example File Structure

```
/content/
  /concepts/
    /class1/
      /math/
        Chapter_06_Time.json
        Chapter_12_Money.json
        ...
      /english/
        Chapter_01_Letters.json
        ...
    /class2/
      /math/
        ...
    ...
    /class6/
      (converted from markdown)
```

---

## Next Steps

1. Create a Python/Node script to semi-auto-convert markdown → JSON (template-based)
2. Start with Class 1 Math (1–2 chapters) as pilot
3. Validate with actual textbook content and teacher feedback
4. Scale to all of Class 1–5
