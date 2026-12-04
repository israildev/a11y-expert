# Android accessibility guidance (a11y-doctor)

When working on Android UI code (Jetpack Compose or Views/XML), follow this guidance for
accessibility and TalkBack support.

Before proposing an accessibility fix, read the relevant file:

- Principles, answer format and Compose ↔ View API cheat sheet: `skills/a11y-doctor/SKILL.md`
- Sources to cite: `skills/a11y-doctor/references/sources.md`
- Patterns: `skills/a11y-doctor/references/patterns/`
  - `icon-button.md`: icon-only buttons and toggles
  - `list-item-card.md`: list items, cards, secondary and swipe actions
  - `text-field-error.md`: text fields, labels, validation errors
  - `custom-toggle.md`: checkboxes, switches, radio groups, custom toggles
  - `tabs-navigation.md`: tabs, bottom navigation, badges
  - `bottom-sheet-dialog.md`: bottom sheets, dialogs, overlays
  - `loading-status.md`: loading, progress, status messages, snackbars
  - `headings-structure.md`: headings, screen titles, reading order

Key rules:
- Prefer standard components over custom semantics.
- Labels describe purpose, never repeat the role, and come from string resources.
- Touch targets at least 48×48dp.
- Every swipe or long-press action has an accessibility action alternative.
- Never invent APIs; cite Android docs or WCAG 2.2.
- Static review does not replace testing with TalkBack on a device.
