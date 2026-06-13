# Phase 1 Pilot Staging Area

**Status:** ⏳ In Progress (conversion phase complete, enrichment phase starting)

This directory contains templates and enriched concepts for the Phase 1 pilot.

---

## Contents

```
pilot_staging/
└── class1/
    └── math/
        ├── Class_1_Shapes and Space.json           [TEMPLATE]
        ├── Class_1_Numbers from One to Nine.json   [TEMPLATE]
        ├── Class_1_Addition.json                    [TEMPLATE]
        ├── Class_1_Subtraction.json                 [TEMPLATE]
        └── Class_1_Numbers from Ten to Twenty.json [TEMPLATE]
```

---

## What is Each File?

| File | Type | Status | Concepts | Est. Size |
|------|------|--------|----------|-----------|
| Shapes and Space | Template | Ready for enrichment | 3-4 | 15-20 KB |
| Numbers 1-9 | Template | Ready for enrichment | 3-4 | 15-20 KB |
| Addition | Template | Ready for enrichment | 3-4 | 15-20 KB |
| Subtraction | Template | Ready for enrichment | 3-4 | 15-20 KB |
| Numbers 10-20 | Template | Ready for enrichment | 3-4 | 15-20 KB |

**Total:** ~5 templates, ~15-20 concepts to enrich

---

## Enrichment Status

- [ ] Chapter 1: Shapes and Space
- [ ] Chapter 2: Numbers from One to Nine
- [ ] Chapter 3: Addition
- [ ] Chapter 4: Subtraction
- [ ] Chapter 5: Numbers from Ten to Twenty

---

## How to Enrich

1. **Start here:** Read `PHASE_1_PILOT.md` for detailed enrichment instructions
2. **Reference:** Use `content/concepts/class1/math/Chapter_06_Time.json` as quality standard
3. **For each template:**
   - Fill in Title, Explanation, Examples
   - Write Learning Objectives
   - Create 4-6 Practice Exercises
   - Add Common Misconceptions
   - Define Key Vocabulary
4. **Quality check:** Validate against checklist in PHASE_1_PILOT.md
5. **Move to production:** Once complete, move to `content/concepts/class1/math/`

---

## Key Resources

| Document | Purpose |
|----------|---------|
| `PHASE_1_PILOT.md` | Enrichment guide + checklist + templates |
| `CONTENT_FORMAT_SPEC.md` | Format specification (what each field means) |
| `Chapter_06_Time.json` | Complete sample (quality reference) |
| `CONTEXT_OPTIMIZATION.md` | How model uses context |

---

## Important Notes

⚠️ **This is staging only — NOT merged into production**
- Templates are ready for enrichment
- No Android app changes have been made
- No files have been moved to `content/concepts/class1/math/` yet
- All enrichment happens in this staging area first

✅ **Workflow:**
1. Enrich templates here
2. Validate quality
3. Move to `content/concepts/class1/math/` when complete
4. Test in app (read-only, no UI changes)
5. Gather feedback
6. Iterate before Phase 2

---

## Estimated Timeline

- Enrichment: 2-4 hours per chapter = 10-20 hours total
- Validation: 1-2 hours per chapter = 5-10 hours total
- **Total Phase 1:** 2 weeks

---

## Next Checkpoints

1. **Enrichment complete:** All 5 chapters fully enriched
2. **Quality validated:** All concepts pass checklist
3. **JSON verified:** All files parse without errors
4. **Feedback gathered:** Used in staged testing (no app changes)
5. **Phase 2 approved:** Ready to scale to complete Class 1 + other classes

---

## Questions?

Refer to:
- Format questions → `CONTENT_FORMAT_SPEC.md`
- Enrichment questions → `PHASE_1_PILOT.md`
- Sample reference → `content/concepts/class1/math/Chapter_06_Time.json`
- Integration questions → `APP_INTEGRATION.md`
