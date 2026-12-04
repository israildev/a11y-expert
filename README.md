# a11y-doctor 🩺

**An Android accessibility expert for AI coding assistants.**
It doesn't just tell you *that* something is inaccessible — it shows you **how to fix it correctly**, for both **Jetpack Compose** and **Android Views**, and what **TalkBack** announces before and after.

```
❌ TalkBack now:   "Unlabelled, button"
✅ TalkBack after: "Delete, button, double-tap to delete message"
```

## Why

Linters and scanners (Android Lint, Accessibility Scanner, ATF) are great at finding problems.
The hard part is knowing the *right* fix — and not making things worse with double announcements,
hidden actions or broken touch behavior. a11y-doctor is a curated catalog of fixes built on
Google's Android accessibility guidance, Material Design and WCAG 2.2.

## What's inside

| | |
|---|---|
| `/a11y-doctor:a11y-fix <component or issue>` | Correct fix with explanation, Compose and Views |
| `/a11y-doctor:a11y-audit <file / folder / diff>` | Prioritized audit report with fixes |
| `/a11y-doctor:a11y-explain <what TalkBack says>` | Why TalkBack announces it that way |
| `a11y-auditor` agent | Reviews screens or merge requests |
| Pattern skills | 8 UI patterns, each its own skill (`a11y-doctor:icon-button`, `a11y-doctor:custom-toggle`, …), loaded automatically when relevant |
| Core skill | Principles, answer format, Compose ↔ View API cheat sheet, sources |

### Pattern catalog

| Pattern | Status |
|---|---|
| Icon-only button | ✅ |
| List item / card with actions | ✅ |
| Text field with label and error | ✅ |
| Checkbox / switch / radio (incl. custom) | ✅ |
| Tabs and bottom navigation | ✅ |
| Bottom sheets, dialogs and overlays | ✅ |
| Carousel / pager | planned |
| OTP / PIN keypad | planned |
| Charts and progress | planned |
| Loading, progress and status messages | ✅ |
| Headings, screen titles and reading order | ✅ |
| Large fonts and display size | planned |

## Install

### Claude Code

```
/plugin marketplace add israildev/a11y-doctor
/plugin install a11y-doctor@a11y-doctor
```

Commands are namespaced: `/a11y-doctor:a11y-fix`, `/a11y-doctor:a11y-audit`, `/a11y-doctor:a11y-explain`.

### Other assistants (Cursor, Copilot, Gemini CLI, Codex…)

The knowledge base is plain Markdown. Copy or submodule this repo and point your assistant at
[`AGENTS.md`](AGENTS.md), which links to the pattern files in `skills/`.

## Try it on the sample app

[`sample-app/`](sample-app) is a small Android app. Every screen comes in **two versions**: one with intentional accessibility issues, and a fixed one built with the a11y-doctor patterns (package [`fixed/`](sample-app/app/src/main/java/dev/a11ydoctor/sample/fixed)). Open both with TalkBack on and hear the difference.

| Screen | Stack | What's broken (examples) |
|---|---|---|
| Products list | Compose | unlabeled icons, swipe-only delete, row not grouped |
| Sign-up form | Compose | placeholder as label, generic red-only error, custom checkbox without role/state |
| Orders list | Views | unlabeled `ImageView`s, `ItemTouchHelper` swipe-only cancel, status icon without text, `textSize` in dp |
| Login form | Views | `contentDescription` on `EditText`, unlabeled password toggle, deprecated `announceForAccessibility` |
| Shop | Compose | custom tabs without state, icon-only bottom nav, custom overlay sheet, silent loading and banners |
| Settings | Views | unlabeled switches, custom radio list, in-window confirm overlay, silent progress |

```bash
claude --plugin-dir .           # from the repo root, then: /a11y-doctor:a11y-audit sample-app/app/src/main
```

To compare both versions with TalkBack on a device:

```bash
cd sample-app && ./gradlew installDebug
```

Compare the result with the answer key in [`evals/expected-findings.md`](evals/expected-findings.md) (53 issues: 12 critical, 25 major, 16 minor). The fixed screens should get no findings: anything reported there counts as a false positive.

## Each pattern contains

Problem → What TalkBack says now → Correct behavior → Fix (Compose) → Fix (Views) →
What TalkBack says after → Pitfalls → How to verify → References (WCAG, Android docs).

## Limits

Color contrast and color choices are out of scope for now.

a11y-doctor reviews code. It does **not** replace testing with TalkBack on a real device, and
ideally with people with disabilities. TalkBack wording varies by version, language and settings.

## Contributing

New patterns and corrections are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md) for the rules and a pattern template.

## License

[MIT](LICENSE)
