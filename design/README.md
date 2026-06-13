# TutAI — Developer Handoff

An offline AI-tutor mobile-app prototype for Indian school students (Classes 1–8), runnable as-is and built to be **extended directly**. This document is self-sufficient: a developer who wasn't in the original conversation should be able to run it, understand it, and start adding features.

---

## 1. What this is (and isn't)

- **This is a working React prototype**, not a static mockup. Every screen, the router, the flashcard/quiz/mock-test engines, and the local grading are real, runnable code. You can keep building features *in this codebase*.
- **Fidelity: low-fi wireframe.** Deliberate "paper + charcoal ink + one warm accent" hand-drawn look (font: *Patrick Hand*, sketchy wobbly borders). The goal is to prove **workflows and UX**, not final visuals. Treat colours/type as a placeholder system, not a brand.
- **No build step.** It loads React 18 + Babel from a CDN and transpiles the `.jsx` files in the browser. Great for fast iteration; see §9 if you want a production build.

> **Product premise** (important context, not yet fully built): offline-only, on-device small language model (~0.8B). The design principle is **"content-first, model-assist — retrieve first, generate second, grade locally."** Authored curriculum renders instantly and is trustworthy; the model is only a gap-filler. Everything graded is multiple-choice, checked locally with **zero inference**. See `HANDOFF.md` (in the project root) for the full product rationale, constraints, and risk log.

---

## 2. How to run it locally  ⚠️ read this first

The HTML loads the `.jsx` files with `<script src="...">`. Browsers **block those fetches over `file://`** (CORS), so **double-clicking the HTML will show a blank screen.** You must serve the folder over HTTP:

**Option A — VS Code Live Server (easiest)**
1. Open this folder in VS Code.
2. Install the **Live Server** extension (Ritwick Dey).
3. Right-click `TutAI Tile Launcher.html` → **"Open with Live Server."**

**Option B — any static server**
```bash
cd design_handoff_tutai
python3 -m http.server 8080      # then open http://localhost:8080/TutAI%20Tile%20Launcher.html
# or:  npx serve .
```

You also need an internet connection the first time (React + Babel load from `unpkg.com`). To go fully offline, download those three scripts and repoint the `<script src>` tags in the HTML at local copies.

---

## 3. File map & load order

Scripts load **in this exact order** (set in `TutAI Tile Launcher.html`); later files depend on globals set by earlier ones:

| Order | File | Role |
|---|---|---|
| 1 | `wf-kit.jsx` | Design-system primitives + tokens. Sets `window.WF` and all UI components (`Box`, `Btn`, `Tile`-style, `Chip`, `Ico`, `Ring`, `Bar`, `Bars`, `Slot`, `Status`, `Streak`) and `window.SUBJECTS`. |
| 2 | `tl-content.jsx` | **Authored lesson bank** (Maths · Fractions, En/Hi/Hinglish). Exposes `window.lessonFor(topic, lang)` → `{ source:'authored'\|'generated', explanation, example, keyPoints }`. |
| 3 | `tl-exam.jsx` | Exam-prep screens **factory** (`window.makeExamScreens`): Flashcards, Practice Questions, Mock Test. Owns the MCQ question bank + flashcard bank + the shared mastery store. Exposes `window.TLExam = { qFor, cardsFor, MASTERY, mkey }`. |
| 4 | `tl-session.jsx` | **Study Session** engine **factory** (`window.makeSessionScreens`): one arc **Learn → Check → Done**. Renders authored content instantly; simulates a single "thinking" pass only for generated content. |
| 5 | `tl-app.jsx` | Main app: the router, profile/onboarding, all core screens, and the `SCREENS` registry. Exposes `window.TLApp`, which the HTML mounts into `#root`. |

**Two patterns you must know:**
- **`window.*` globals for sharing.** Each `<script type="text/babel">` is transpiled in its own scope, so components are shared by assigning to `window` (see the bottom of `wf-kit.jsx`: `Object.assign(window, {...})`). If you add a new component file, export the same way.
- **Factory functions for screens that need app internals.** `tl-exam.jsx` and `tl-session.jsx` export a `make…Screens(deps)` factory. `tl-app.jsx` calls them near the bottom, passing shared deps (`ScreenShell`, `Row`, `BackArrow`, `CHAPTERS`, `subjOf`, `topicsOf`, `useProfile`) and spreads the returned screens into `SCREENS`.

---

## 4. The router

A tiny stack-based router lives in `tl-app.jsx` → `useNav()`:

- `nav.stack` — array of `{ s: screenName, p: params }`.
- `nav.go(screenName, params)` — push (forward animation).
- `nav.back()` — pop.
- `nav.home()` — reset to `[{ s:'home' }]`.
- `nav.top` — current `{ s, p }`; `App` renders `SCREENS[nav.top.s]` with `p={nav.top.p}`.

**Persistence:** the whole stack is saved to `localStorage['tutai-tl-nav']` on every change and restored on load — so a refresh keeps your place. To deep-link a screen for testing, seed that key, e.g.:
```js
localStorage['tutai-tl-nav'] = JSON.stringify([{s:'home',p:{}},{s:'subject',p:{id:'math'}}]);
```
Clear it to return Home: `localStorage.removeItem('tutai-tl-nav')`.

---

## 5. Adding a feature — the common recipes

### Add a new screen
1. Write a component `function MyScreen({ nav, p }) { return <ScreenShell>…</ScreenShell>; }` (in `tl-app.jsx`, or a new factory file).
2. Register it in the `SCREENS` map in `tl-app.jsx`:
   ```js
   const SCREENS = { home: Home, /* … */, myscreen: MyScreen, ...examScreens, ...sessionScreens };
   ```
3. Navigate to it: `nav.go('myscreen', { id: subj.id })`.
4. Wrap any tappable element with `className="wf-tap"` (adds the press-scale affordance) and an `onClick`.

### Add curriculum content (the real bottleneck — see §8)
- **Lesson text:** add a topic to `LESSONS` in `tl-content.jsx` (each field is `{ en, hi, hing }`). `lessonFor()` returns `source:'authored'` automatically once present; otherwise it returns `source:'generated'` and the UI shows the "AI HELPER · CHECK YOUR BOOK" treatment.
- **Quiz questions:** add to `QBANK` in `tl-exam.jsx` (`{ q, opts:[…], correct: index, why }`). `qFor(topic)` falls back to generated placeholders if a topic is missing.
- **Flashcards:** add to `FCARDS` in `tl-exam.jsx` (`[front, back]` pairs).
- **Mock-test pool:** `MOCK` array in `tl-exam.jsx` (`{ ch, q, opts, correct }`).
- **Chapters/topics structure:** `CHAPTERS` and `TOPICS` maps in `tl-app.jsx`; subjects in `SUBJECTS` (`wf-kit.jsx`).

### Reuse the grading engine
MCQ grading is local and zero-inference. The Study Session's `CheckStep` (`tl-session.jsx`) and `TopicQ` (`tl-exam.jsx`) both read `window.TLExam.qFor(topic)` and write results into the shared `MASTERY` store via `mkey(ch, topic)`. Reuse these rather than writing a new grader.

---

## 6. Design system (tokens & components)

All in `wf-kit.jsx` → `window.WF`:

| Token | Value | Use |
|---|---|---|
| `WF.paper` | `#fbfaf6` | screen background |
| `WF.paper2` | `#f3f0e8` | subtle fill |
| `WF.ink` | `#2b2824` | text / borders |
| `WF.ink60 / ink40 / ink25` | rgba ink at 0.6 / 0.4 / 0.22 | secondary text, hints, faint lines |
| `WF.accent` | `#d8693a` (warm clay, ~oklch 0.66/0.15/45) | primary actions, progress |
| `WF.accentSoft` | `#f3d9c8` | accent fills / highlighted cards |
| `WF.font` | `"Patrick Hand", cursive` | all UI text |
| `WF.mono` | system mono | tags, placeholders, formulae |

The "sketchy" look comes from irregular `border-radius` values (`.wf-box`, `.r1/.r2/.r3` variants) injected once as a `<style>` block in `wf-kit.jsx`. Key components: `Box` (sketchy card, `r` 1–3 = radius variant, `soft` = lighter border), `Btn` (`solid`/`soft`), `Chip` (`active`), `Ico` (single-glyph in a wobbly circle — **no complex SVG, by design**), `Ring`/`Bar` (progress), `Bars` (text-line placeholders), `Slot` (dashed image/diagram placeholder with a mono caption), `Status` (faux status bar).

The phone frame itself (340×716, scaled to fit the viewport) is drawn in `tl-app.jsx` → `App`.

---

## 7. Screen inventory

**Core loop (`tl-app.jsx`):** `onboarding` (4 steps: intro → name → class → language) · `home` (greeting, Ask tile, subject grid, Daily Practice) · `subject` (Continue/Start fast-path → Session, Revise, Exam Prep, chapters) · `chapter` (topic list) · `topic` (topic hub) · `answer` (unified Q&A template) · `ask` (Ask TutAI — single input + photo) · `revselect` · `revision` · `progress` · `settings`.

**Exam prep (`tl-exam.jsx`):** `flashcards` (flip + swipe, active recall) · `chaprevision` (Practice Questions, topic-wise, mastery dots) · `topicq` (per-topic MCQ runner) · `mocksetup` → `mocktest` (sealed runner: timer, mark/flag, question palette) → `mockreport` (per-chapter breakdown + weak-topic chips).

**Study session (`tl-session.jsx`):** `session` — Learn (authored content, language + Simple/Full toggles) → Check (3 local-graded MCQs) → Done (score ring, next topic).

---

## 8. State & persistence — know what survives a reload

| State | Where | Persists? |
|---|---|---|
| Navigation stack | `localStorage['tutai-tl-nav']` | ✅ yes |
| User profile (name/class/language) | `localStorage['tutai-profile']` | ✅ yes |
| "Continue learning" pointer | `localStorage['tutai-continue']` | ✅ yes |
| **Mastery** (quiz/session scores) | `window.TLExam.MASTERY` (in-memory) | ❌ **session-only** |
| Flashcard got/again | component state | ❌ **session-only** |
| Mock-test results | passed via nav params | ❌ **session-only** |

> The learning signal is **not** persisted yet. For a study app, that's the highest-value gap to close — see next steps.

---

## 9. Known gaps & recommended next features

Ordered by impact. (Fuller risk log in `HANDOFF.md`.)

1. **Route the `answer` screen through `lessonFor()`** and show the authored-vs-generated provenance tag. Right now `Answer` renders placeholder bars regardless of source — so the app's core safety affordance ("FROM YOUR TEXTBOOK" / "AI HELPER · CHECK YOUR BOOK," already built in `tl-session.jsx`'s `SourceTag`) is missing on the screen where hallucination actually happens. **Correctness blocker, not a nicety.**
2. **Persist the learning signal.** Move `MASTERY`, flashcard recall, and mock results into `localStorage` (mirror the nav/profile pattern). Then add spaced repetition for flashcards (`got`/`again` is captured then thrown away today).
3. **Close the weak-topic loop.** Mock report computes weak chapters; surface a "Practise this next" card on Home to hit the ~30s / ~5-tap "useful learning" target.
4. **Accessibility pass.** Several hit targets (back chevron, ✕, palette toggle) are below the 44px floor; the cursive display font + low-contrast ink tokens are borderline for early readers (Classes 1–2). Decide whether Classes 1–2 are even in scope — the typing/reading-first model effectively assumes literacy.
5. **Expand the authored content pack** beyond Maths·Fractions. This is content-ops, not engineering, but the app is only as good as this bank.
6. **Math rendering** (fractions/exponents) needs a real display convention — plain model text is ambiguous.

---

## 10. Optional: moving to a production build

If you'd rather develop with hot-reload, JSX type-checking, and a bundler:
- Scaffold **Vite + React** (`npm create vite@latest tutai -- --template react`).
- Convert each `window.*` global / factory into a normal ES module `import`/`export`. The component code itself barely changes — it's already idiomatic React with hooks.
- Replace the CDN `<script>` tags with `npm` deps; drop in-browser Babel.
- Keep the `WF` tokens as a single exported module (or migrate to CSS variables / a CSS-in-JS solution).

The current globals/factory structure is the only thing standing between this and a standard React app — it's a mechanical refactor, not a rewrite.

---

## 11. Files in this bundle

- `TutAI Tile Launcher.html` — entry point (mounts `window.TLApp`).
- `wf-kit.jsx` — design tokens + primitives.
- `tl-content.jsx` — authored lesson bank.
- `tl-exam.jsx` — flashcards, practice questions, mock test (factory).
- `tl-session.jsx` — Study Session engine (factory).
- `tl-app.jsx` — router, core screens, screen registry, app shell.
- `README.md` — this file.

(The original project also contains `HANDOFF.md` with product context, plus earlier wireframe explorations — `TutAI Wireframes.html`, `wf-dir-*.jsx`, `design-canvas.jsx` — and a `backup/` snapshot. Those are **not** part of the live app and are intentionally excluded from this bundle.)
