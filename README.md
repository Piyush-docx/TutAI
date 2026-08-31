# TutAI Content Format Solution

> Turning image-heavy Class 1–8 curriculum PDFs into structured, AI-ready learning content.

TutAI Content Format Solution is a framework and toolkit for converting bulky, image-heavy curriculum documents (think 84MB PDFs) into lightweight, text-based, semantic concept files (~3KB JSON per chapter) that AI models can actually reason about.

---

## The Problem

Extracting curriculum content straight from PDF to Markdown has three big issues:

- Loses semantic meaning— headings and paragraphs don't capture *what* is being taught or *why*.
- Still depends on images— diagrams and figures remain opaque to text-based models.
- Poor tutoring context— there isn't enough structure for an AI model to generate quizzes, gauge difficulty, or tutor effectively.

## The Solution

A **concept-based JSON format** that breaks each chapter into discrete learning concepts, each with structured explanations, worked examples, exercises, common misconceptions, and vocabulary.

This format enables:

- AI models to understand learning intent for better, more targeted responses
- Auto-generation of quizzes from predefined exercises
- Progressive difficulty scaling (easy → medium → hard)
- A fully text-based, image-independent curriculum — smaller, faster, and portable

---

## Repository Structure

```
.
├── content/
│   ├── markdown/        # Intermediate markdown extracted from source PDFs
│   └── concepts/        # Final concept JSON files (e.g. class1/math/Chapter_06_Time.json)
├── scripts/
│   └── markdown_to_concepts.py   # Converts markdown chapters into concept JSON templates
├── BEFORE_AFTER.md
├── CONTENT_FORMAT_QUICK_START.md
├── CONTENT_FORMAT_SPEC.md
├── IMPLEMENTATION_GUIDE.md
├── APP_INTEGRATION.md
└── START_HERE.md
```

---

## Documentation Guide

New here? Read the docs in this order:

| # | Document | Time | What you'll learn |
|---|----------|------|--------------------|
| 1 | [`BEFORE_AFTER.md`](BEFORE_AFTER.md) | 5 min | Visual comparison of the old Markdown approach vs. the new concept JSON approach |
| 2 | [`CONTENT_FORMAT_QUICK_START.md`](CONTENT_FORMAT_QUICK_START.md) | 10 min | One-page reference: problem/solution, file structure, and workflows |
| 3 | [`CONTENT_FORMAT_SPEC.md`](CONTENT_FORMAT_SPEC.md) | 15 min | Full format specification, including the JSON schema |
| 4 | [`IMPLEMENTATION_GUIDE.md`](IMPLEMENTATION_GUIDE.md) | 20 min | Step-by-step migration plan and Kotlin data models |
| 5 | [`APP_INTEGRATION.md`](APP_INTEGRATION.md) | 25 min | Integrating concepts into app modes (Tutor, Quiz, Practice, Revision) |

---

Quick Start

### 1. Generate a concept template from a markdown chapter

```bash
python3 scripts/markdown_to_concepts.py 1 content/markdown/class1/math/Chapter_12_Money.md output/
```

Arguments: `<class_number> <input_markdown_path> <output_directory>`

### 2. Inspect a sample concept file

```bash
cat content/concepts/class1/math/Chapter_06_Time.json | jq .concepts[0]
```

### 3. Explore the format

Each concept JSON file bundles, per chapter:

- Structured explanations
- Worked examples
- Practice exercises (easy → medium → hard)
- Common misconceptions
- Key vocabulary

See [`CONTENT_FORMAT_SPEC.md`](CONTENT_FORMAT_SPEC.md) for the complete schema.

---

## Status & Scope

This repository currently covers the content conversion pipeline for **Class 1–5** curricula, starting with Math. See [`IMPLEMENTATION_GUIDE.md`](IMPLEMENTATION_GUIDE.md) for the migration roadmap and current phase.

## Contributing

Contributions are welcome — whether that's converting additional chapters, extending the schema, or improving the conversion scripts. Please open an issue or pull request describing the change.
