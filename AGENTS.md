# Android accessibility guidance (a11y-expert)

When working on Android UI code (Jetpack Compose or Views/XML), follow this guidance for
accessibility and TalkBack support.

Before proposing an accessibility fix, read the relevant file:

- Principles, answer format, Compose ↔ View API cheat sheet and sources: `skills/a11y-expert/SKILL.md`
- Patterns (one folder per pattern, content in `SKILL.md`):
  - `skills/icon-button/`: icon-only buttons and toggles
  - `skills/list-item-card/`: list items, cards, secondary and swipe actions
  - `skills/text-field-error/`: text fields, labels, validation errors
  - `skills/custom-toggle/`: checkboxes, switches, radio groups, custom toggles
  - `skills/tabs-navigation/`: tabs, bottom navigation, badges
  - `skills/bottom-sheet-dialog/`: bottom sheets, dialogs, overlays
  - `skills/loading-status/`: loading, progress, status messages, snackbars
  - `skills/headings-structure/`: headings, screen titles, reading order

Key rules:
- Prefer standard components over custom semantics.
- Labels describe purpose, never repeat the role, and come from string resources.
- Touch targets at least 48×48dp.
- Every swipe or long-press action has an accessibility action alternative.
- Never invent APIs; cite Android docs or WCAG 2.2.
- Static review does not replace testing with TalkBack on a device.
