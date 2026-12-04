# Contributing to a11y-doctor

Thanks for helping make Android apps more accessible! The most valuable contributions are **new patterns** and **corrections** to existing ones.

## Ground rules

- **Paraphrase, don't copy.** Write in your own words and link the source. Do not paste text from Android docs, Material or WCAG.
- **Every claim has a source.** Link the official Android docs, Material Design or a WCAG 2.2 success criterion. Add new sources to the Sources section of `skills/a11y-doctor/SKILL.md`.
- **Fixes for both stacks.** Each pattern shows a Jetpack Compose fix *and* an Android Views fix.
- **Native first.** Prefer standard components over custom semantics or accessibility delegates.
- **Verify on a device.** Check that TalkBack actually behaves as described. Write announcements as "roughly": they vary by TalkBack version and language.
- **In scope:** screen readers, labels, roles, states, grouping, traversal, actions, touch targets, forms, status messages, font scaling. **Out of scope for now:** color contrast and color choices.

## Adding a pattern

1. Create `skills/<name>/SKILL.md` from the template below. Each pattern is its own skill, so Claude Code loads it without asking for file permissions. Write a specific `description`: it decides when the skill triggers.
2. Add it to the table in `skills/a11y-doctor/SKILL.md`, the `skills:` list in `agents/a11y-auditor.md`, the list in `AGENTS.md`, and the catalog in `README.md`.
3. Optional but encouraged: add a broken example to `sample-app/` and its expected findings to `evals/expected-findings.md`. Don't hint at the issues in code comments.
4. Run `claude plugin validate .`, then run an audit on the sample app and include the result in your PR.

## Pattern template

````markdown
---
name: <name>
description: Android accessibility pattern (TalkBack) for <UI pattern>: <what it covers>, in Compose and Views.
---

# Pattern: <UI pattern name>

<Where this appears: one or two lines.>

## Problem
<What goes wrong for TalkBack / motor-impaired users, in user terms.>

## TalkBack now (roughly)
- <What is announced today.>

## Correct behavior
- <Name, role, state, grouping, target size... as bullet points.>

## Fix: Compose
```kotlin
// ❌ Before
// ✅ After
```

## Fix: Views
```xml
<!-- ✅ After -->
```

## TalkBack after (roughly)
- <What is announced after the fix.>

## Pitfalls
- **<Common mistake when fixing>**: <why it's wrong>.

## Verify
- TalkBack: <gestures to check>.
- Test: <Compose test / Espresso + ATF>.

## Reference
- WCAG <SC number and name>
- <Official docs link>
````
