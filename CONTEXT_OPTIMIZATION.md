# Context Optimization: Why Minimal Context Works Better

## The Problem with Full Context

Original APP_INTEGRATION.md sent everything to the model:

```python
# OLD APPROACH (context bloat)
systemPrompt = f"""
Topic: {concept_title}
Full explanation: {concept.explanation}           # 80 words
ALL vocabulary: {ALL_8_vocab_definitions}        # 200 words
ALL examples: {ALL_3_examples_with_context}      # 250 words
Learning objectives: {ALL_4_objectives}          # 80 words
All misconceptions: {ALL_3_misconceptions}       # 150 words
"""
# Total: 760+ tokens

# Model must answer in 50-400 words (design constraint)
# Response space: 400 words ≈ 500 tokens
# Tokens available for reasoning: 500 - 760 = NEGATIVE (doesn't fit!)
```

**Result:** Model can't fit everything + generate a good response.

---

## The Solution: Minimal, Focused Context

Send **only what the model needs** for this specific question:

```python
# NEW APPROACH (minimal context)
systemPrompt = f"""
Topic: {concept_title}
Core idea: {FIRST_SENTENCE_ONLY}               # 15 words
Key vocab: {ONLY_2-3_TERMS}                     # 40 words
Common misconception: {MOST_COMMON_ONLY}        # 25 words
"""
# Total: 80-120 tokens

# Model response: 400 words ≈ 500 tokens
# Tokens available for reasoning: 500 - 120 = 380 tokens (plenty!)
```

**Result:** Model focuses, reasons better, generates sharp responses.

---

## Key Principle

| What | Belongs In | Why |
|-----|----------|-----|
| **Full explanation** | UI for student to read | Student needs to understand concept |
| **All examples** | UI for student to read | Helps student learn visually |
| **All vocabulary** | UI for student to read | Reference material |
| **All misconceptions** | UI for student to read | Helps student catch errors |
| **First sentence only** | Model prompt | Core idea, nothing more |
| **2-3 vocab terms** | Model prompt | Only relevant ones |
| **Most common misconception** | Model prompt | If it applies, include it |

---

## Where Context Is Used

### UI Layer (What Student Sees)
- Full concept explanation
- 3+ examples
- All vocabulary definitions
- All misconceptions

**→ Shows complete learning material**

### Model Prompt Layer (What Model Gets)
- Core idea only (1 sentence)
- 2-3 most relevant vocab terms
- Most common misconception (if applicable)

**→ Focused guidance for answer generation**

---

## Why This Matters for Low-End Devices

TutAI targets 2-4 GB RAM devices. Full context means:

1. **Longer inference time** — More tokens to process
2. **More memory pressure** — Larger prompts require more RAM
3. **Slower responses** — User perceives lag
4. **More failures** — Device might OOM (out of memory)

**Minimal context:**
- ✅ Faster inference
- ✅ Lower memory footprint
- ✅ Better UX on low-end devices
- ✅ More reliable on constrained hardware

---

## Practical Example

### Question: "What is morning?"

**OLD APPROACH:**
```
System prompt: 760 tokens
- Full explanation of day parts
- All 8 vocabulary definitions
- All 3 examples with explanations
- All 4 learning objectives
- All 3 misconceptions

User question: 5 tokens

Model must respond in < 500 tokens (to fit 400-word response)
Result: Fails or returns garbled response
```

**NEW APPROACH:**
```
System prompt: 100 tokens
- "A day has 4 parts (morning, afternoon, evening, night)"
- "Morning: early part when sun rises"
- "Common mistake: Evening and night are the same"

User question: 5 tokens

Model responds: 200 tokens (clear, focused, on-point)
Result: "Morning is the early part of the day..."
```

---

## Where Minimal Context is Used in This Update

### Tutor Mode
- **Minimal** system prompt (110-160 tokens)
- Core concept + key vocab + common misconception
- UI shows all details for student reference

### Quiz Mode
- Context-free (exercises are self-contained)
- No system prompt needed for multiple-choice

### Practice Mode
- Context-free (exercises are self-contained)
- Grading is automatic, not model-based

### Revision Mode
- **Minimal** system prompt focused on misconception being reviewed
- Model helps clarify the specific error

---

## Progressive Context (Optional Enhancement)

If the student asks a follow-up question that indicates confusion:

```kotlin
// Detect: "I'm confused", "I don't understand", "Why?"
if (userQuestion.contains_confusion_signal) {
    // Add ONE relevant example
    systemPrompt += "\nExample: ${concept.examples[0].text}"
}
```

**How it works:**
1. First question → minimal context (100 tokens)
2. Student confused → add one example (130 tokens)
3. Still confused → add another example (160 tokens)
4. Max: 160 tokens (never bloat beyond this)

**Result:** Context scales with student need, not exhaustively upfront.

---

## Token Budget Reality Check

Using Haiku (model in production):

```
Haiku context: ~8000 tokens
Reserved for response: 400 words ≈ 500 tokens
Reserved for user question: 50 words ≈ 60 tokens
_______________________________________________
Available for system prompt: 8000 - 500 - 60 = 7440 tokens
```

**Can we fit 760 tokens of context?** Technically yes.  
**Should we?** No. Why?

1. More context = model attention spread thin
2. More tokens = longer inference time
3. More tokens = more memory on low-end devices
4. Diminishing returns: adding all vocab doesn't make responses 10x better

**Optimal:** 100-150 tokens system prompt → sharp, focused responses.

---

## Changes Made to APP_INTEGRATION.md

### Tutor Mode (Section 1)
✅ Replaced full-context approach with minimal-context approach  
✅ Added `buildMinimalTutorPrompt()` function  
✅ Added `buildAdaptiveTutorPrompt()` for progressive context  
✅ Included context budget analysis table

### Prompt Engineering (Section 5)
✅ Replaced full-template with minimal-template  
✅ Explained what gets excluded and why  
✅ Added progressive context logic  
✅ Included token budget table

### Overall
✅ Added warning note at top explaining minimal-context philosophy  
✅ Added comments throughout explaining token constraints

---

## Validation Against Design Constraints

**Design Constraint:** Response max 50-400 words per [constraint.md](constraint.md)

| Approach | Response Space | Context Space | Result |
|----------|---|---|---|
| Old (full) | 400 words | 760 tokens | 🔴 Fails or mediocre |
| New (minimal) | 400 words | 100 tokens | 🟢 Sharp, focused |

---

## Summary

**Minimal context works because:**

1. **Token efficiency** — More tokens for reasoning, fewer for context
2. **Model focus** — Smaller prompt = clearer intent
3. **Device efficiency** — Less memory pressure on 2-4GB devices
4. **Design compliance** — Fits 50-400 word response constraint
5. **Quality** — Focused answers beat context-bloated answers

**The rule:** Send only the context the model *needs to answer this question right now.* Everything else goes in the UI for the student.
