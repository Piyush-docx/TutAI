# Quick Start: New Content Format for Classes 1–5

## Problem Solved
Classes 1–5 have image-heavy PDFs. Markdown extracts structure but loses meaning. The new **concept-based JSON** format captures semantic learning units instead, making content text-based and model-friendly.

## Key Difference

| Old (Markdown) | New (Concept JSON) |
|---|---|
| Worksheet structure with tables and blanks | Learning concepts with explanations |
| References to images/diagrams | Text descriptions and real-world examples |
| Not queryable or semantic | Structured exercises, objectives, vocabulary |
| Requires images to be useful | 100% text-based, model-compatible |

## File Locations

| File | Purpose |
|------|---------|
| `CONTENT_FORMAT_SPEC.md` | Full format specification and schema |
| `IMPLEMENTATION_GUIDE.md` | Step-by-step integration plan |
| `APP_INTEGRATION.md` | How app modes (Tutor, Quiz, Practice) use the format |
| `scripts/markdown_to_concepts.py` | Python script to convert markdown → JSON templates |
| `content/concepts/class1/math/Chapter_06_Time.json` | **Complete sample** with 3 enriched concepts |

## Quick Conversion Process

### 1. Generate Template
```bash
python3 scripts/markdown_to_concepts.py 1 content/markdown/class1/math/Chapter_6_Time.md output/
```

### 2. Enrich (Fill in manually or AI-assisted)
```json
{
  "id": "time_class1_001",
  "title": "Parts of the Day",
  "explanation": "...",
  "examples": [
    {
      "type": "real_world",
      "text": "Sampada gets up in the morning...",
      "key_concept": "..."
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
```

### 3. Validate & Deploy
- Check all fields filled ✓
- Verify exercises test learning objectives ✓
- Cross-link related concepts ✓
- Add to `content/concepts/class1/<subject>/<Chapter_XX.json>` ✓

## What Each Concept Includes

```
Concept = {
  id                        — Unique identifier
  title                     — Learning goal (e.g., "Parts of the Day")
  explanation               — 2-3 sentences explaining the concept
  examples                  — 2-3 real-world or analogical examples
  learning_objectives       — 3-4 skills student should gain
  practice_exercises        — 4-6 exercises (classification, sequencing, etc.)
  common_misconceptions     — 1-3 typical student errors + clarifications
  related_concepts          — Links to other concepts for deeper learning
  vocabulary                — Key terms with definitions
}
```

## Exercise Types

| Type | Use When | Example |
|------|----------|---------|
| **classification** | Grouping items by category | "Which activities happen in the morning?" |
| **sequencing** | Putting items in correct order | "Put activities in the order they happen" |
| **comparison** | Comparing quantities/concepts | "Which takes longer: brushing teeth or sleeping?" |
| **matching** | Connecting related items | "Match time of day to activity" |
| **fill_in_blank** | Completing sentences | "I get up in the _____" |
| **multiple_choice** | Selecting correct answer | "Which sentence makes sense?" |
| **problem_solving** | Scenario-based reasoning | "It's evening and you're tired. What should you do?" |

## How App Uses This

| App Mode | Uses | Example |
|----------|------|---------|
| **Tutor** | Explanation + Examples + Vocabulary | Model explains concept with context |
| **Quiz** | Practice Exercises | Auto-generated quiz questions |
| **Practice** | Exercises by Difficulty | Progressive: easy → medium → hard |
| **Revision** | Common Misconceptions | Review typical errors |

## Sample: Time Chapter (Class 1)

See `content/concepts/class1/math/Chapter_06_Time.json` — fully worked example with:
- 3 concepts (parts of day, sequencing, duration comparison)
- Multiple examples per concept
- 4-6 exercises of different types per concept
- Common misconceptions and vocabulary

## Status

✅ **Done:**
- Format specification
- Conversion script
- Complete sample (Time chapter)
- Integration guide

⏳ **Next:**
- Convert Class 1 Math chapters (2-3 week pilot)
- Test app loading and display
- Integrate into Android UI
- Feedback and iteration

## Directory Structure

```
TutAI/
├── CONTENT_FORMAT_SPEC.md              ← Format definition
├── IMPLEMENTATION_GUIDE.md              ← Integration steps
├── APP_INTEGRATION.md                   ← App mode implementation
├── CONTENT_FORMAT_QUICK_START.md        ← This file
├── scripts/
│   └── markdown_to_concepts.py          ← Conversion script
└── content/
    ├── markdown/                        ← Old format (reference)
    │   └── class1/math/Chapter_*.md
    └── concepts/                        ← New format
        └── class1/
            ├── math/
            │   ├── Chapter_06_Time.json ← Sample ✓
            │   └── ...
            └── english/
                └── ...
```

## Commands

```bash
# Convert a markdown chapter to JSON template
python3 scripts/markdown_to_concepts.py 1 content/markdown/class1/math/Chapter_2_Numbers.md output/

# View the sample (fully enriched concept)
cat content/concepts/class1/math/Chapter_06_Time.json | jq .concepts[0]

# Count total concepts
find content/concepts -name "*.json" -exec jq '.concepts | length' {} + | awk '{s+=$1} END {print s}'
```

## Design Principles

1. **Text-Only**: No image dependency (model can't process images)
2. **Semantic**: Concepts, not worksheets
3. **Structured**: Queryable by difficulty, learning objective, concept ID
4. **Progressive**: Easy → Medium → Hard
5. **Actionable**: Exercises test learning objectives
6. **Age-Appropriate**: Simple explanations for 6-10 year-olds

## Example Concept (Minimal)

```json
{
  "id": "math_class1_006_001",
  "title": "Parts of the Day",
  "difficulty": "easy",
  "age_group": "6-7",
  "explanation": "A day has four parts. Morning is when we wake up and the sun rises. Afternoon is when the sun is high. Evening is when the sun sets. Night is when it is dark and we sleep.",
  "examples": [
    {
      "type": "real_world",
      "text": "Raj gets up at 6 AM (morning). He eats lunch at 12 PM (afternoon). He plays at 5 PM (evening). He sleeps at 9 PM (night).",
      "key_concept": "Different things happen at different times"
    }
  ],
  "learning_objectives": [
    "Name the four parts of a day",
    "Match activities to the correct time"
  ],
  "practice_exercises": [
    {
      "type": "classification",
      "question": "Which happens in the morning?",
      "answer": "Getting up and going to school",
      "explanation": "Morning is the start of the day."
    }
  ],
  "common_misconceptions": [
    {
      "misconception": "Evening and night are the same",
      "clarification": "Evening is when it starts to get dark. Night is when it is completely dark."
    }
  ],
  "vocabulary": [
    {
      "term": "Morning",
      "definition": "Early part of the day when the sun rises"
    }
  ]
}
```

## FAQ

**Q: Why not use markdown with embedded images?**
A: The model can't process images, and low-end devices can't handle large image files.

**Q: How do I convert existing markdown to JSON?**
A: Use `scripts/markdown_to_concepts.py` to generate templates, then enrich manually.

**Q: How many concepts per chapter?**
A: Typically 3-5. Depends on chapter scope. Aim for ~20 min per concept.

**Q: Can I reuse exercises in Quiz mode?**
A: Yes! All exercises in `practice_exercises` become quiz questions.

**Q: What if a concept is too complex?**
A: Split into multiple related concepts with `related_concepts` links.

**Q: How do I integrate this into the Android app?**
A: See `APP_INTEGRATION.md` for data models, content loading, and UI examples.

---

**Get Started:** Pick any Class 1 chapter, run the conversion script, enrich the template, and validate. Questions? Check the full guides linked above.
