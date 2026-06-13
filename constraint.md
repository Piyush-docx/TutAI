# UI/UX Constraints for Offline AI Learning Companion

## Product Constraints

### Single-Prompt Architecture

The application is not chat-based.

Every interaction is treated as an independent request.

The user should never feel like they are talking to a conversational assistant.

Avoid:

* Chat histories
* Long conversations
* Multi-turn tutoring sessions
* Context carryover between questions

Prefer:

* Task-based interactions
* Question cards
* Learning modules
* Topic-focused workflows

---

## Offline-First Design

The application must function completely offline after installation.

Do not design features requiring:

* Internet connectivity
* Cloud synchronization
* Real-time updates
* Online content fetching
* External educational services

The user experience should assume zero network availability.

---

## Low-End Android Constraints

The target devices may have:

* 2–4 GB RAM
* Entry-level processors
* Limited storage
* Small screens
* Older Android versions

UI requirements:

* Lightweight screens
* Minimal animations
* Fast startup
* Low memory usage
* Efficient navigation

Avoid heavy visual effects.

---

## AI Response Constraints

Qwen 3.5 0.8B is a small model.

Responses should be constrained through UX.

Avoid encouraging:

* Open-ended discussions
* Very long answers
* Broad research-style questions

Prefer:

* Structured learning requests
* Topic-specific questions
* Guided educational workflows

---

# Information Architecture Constraints

## Maximum Navigation Depth

No user flow should exceed:

Home → Subject → Topic → Activity

Avoid deep hierarchies.

Children should reach learning content within 2–3 taps.

---

## Subject-First Navigation

The primary navigation structure should be:

Home
├── Mathematics
├── English
├── Hindi
├── EVS / Science
├── Social Science
├── Computer Studies
└── General Knowledge

Subject discovery should be immediate.

---

## Feature Consolidation

Avoid creating separate screens for every AI capability.

Merge related capabilities.

Example:

Topic Screen
├── Explain
├── Simplify
├── Practice
├── Revise
└── Quiz

Instead of:

* Explain Screen
* Simplify Screen
* Quiz Screen
* Revision Screen

for every topic.

---

# Age-Based UX Constraints

## Classes 1–2

Maximum reading load:

* Short sentences
* Large buttons
* Large illustrations
* Minimal typing

Primary interaction:

* Tap
* Select
* Visual navigation

Avoid:

* Long paragraphs
* Dense menus
* Complex settings

---

## Classes 3–5

Support:

* Guided exploration
* Topic learning
* Practice exercises

Use:

* Medium-sized content blocks
* Visual examples
* Step-by-step explanations

Avoid:

* Excessive educational jargon

---

## Classes 6–8

Support:

* Detailed explanations
* Exam preparation
* Revision workflows
* Practice questions

Use:

* More information density
* Chapter organization
* Performance insights

Avoid:

* Childish visual treatment

---

# AI Interaction Constraints

## Controlled Input Design

Do not provide an unrestricted chatbot input as the primary interface.

Instead use:

* Ask a Question
* Explain This Topic
* Help With Homework
* Generate Quiz
* Revise Chapter

This improves educational quality and reduces hallucinations.

---

## Response Length Limits

Class 1–2:

* 50–100 words

Class 3–5:

* 100–200 words

Class 6–8:

* 200–400 words

Long responses increase cognitive load and reduce answer quality.

---

## Structured Answer Format

All AI answers should follow a template.

Example:

Topic
↓
Simple Explanation
↓
Example
↓
Key Points
↓
Practice Question

Avoid free-form responses.

---

# Progress Tracking Constraints

## Offline Analytics Only

Track:

* Completed topics
* Quiz scores
* Subject usage
* Weak topics

Do not require:

* Accounts
* Cloud storage
* Online profiles

---

## Simple Progress Model

Avoid complex educational analytics.

Track only:

* Strong subjects
* Weak subjects
* Completion percentage
* Recent activity

---

# Gamification Constraints

## Educational Motivation Only

Use:

* Learning streaks
* Topic completion
* Subject mastery
* Achievement badges

Avoid:

* Competitive leaderboards
* Social rankings
* Excessive rewards

The goal is learning, not addiction.

---

# MVP Constraints

The MVP should contain only:

* Subject Selection
* Topic Learning
* Ask a Question
* Homework Helper
* Quiz Generator
* Chapter Revision
* Progress Dashboard

Do not include:

* Social features
* Voice assistant
* Multiplayer learning
* Community discussions
* Parent portals
* Online synchronization

These increase complexity without improving the core educational experience.

---

# UI Design Constraints

## Visual Style

Design goals:

* Calm
* Educational
* Friendly
* Trustworthy

Avoid:

* Gaming-style interfaces
* Excessive animations
* Loud colors
* Cluttered dashboards

---

## Accessibility

Support:

* English
* Hindi
* Hinglish

Provide:

* Large touch targets
* Readable typography
* High contrast
* Clear iconography

The application must remain usable for early readers and students in low-resource environments.

---

# Primary Success Metric

A student should be able to:

1. Open the app.
2. Select a subject.
3. Select a topic.
4. Learn, revise, or practice.
5. Receive a useful answer.

within 30 seconds and fewer than 5 taps.
