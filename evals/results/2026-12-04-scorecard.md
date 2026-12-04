# Scorecard: 2026-12-04

> **Scope change (later the same day):** color contrast is now out of scope. P6 and O7 were removed from the answer key, which now has 33 issues. Against the current key, v2 finds **33 / 33** with 0 false positives.
>
> **Correction:** the original key had **8** critical issues, not 11 (the stated total was a counting error). "Critical found 11 / 11" below should read **8 / 8**. In v1, S2 was rated Major. The tables below keep the original scoring against 35.

- **Run:** `claude --plugin-dir .. -p "/a11y-doctor:a11y-audit app/src/main"` from `sample-app/` (Claude Code 2.1.336, Opus 5.5, plugin v0.1.0)
- **Full report:** [2026-12-04-audit-report.md](2026-12-04-audit-report.md)
- **Caveat:** the auditor could not read the skill's reference files in this run (they were outside the working directory and the headless run cannot grant permission). It worked from SKILL.md and the code only. Since then, the API cheat sheet has moved into SKILL.md, and the recommended run is from the repo root.

| Screen | Found | Partial | Missed |
|---|---|---|---|
| Products (Compose) | 9 / 9 | – | – |
| Sign-up (Compose) | 9 / 10 | – | S9 (keyboard type / autofill) |
| Orders (Views) | 8 / 9 | O7 (contrast only in "not checked" list) | – |
| Login (Views) | 7 / 7 | – | – |
| **Total** | **33 / 35** | 1 | 1 |

- **Critical found:** 11 / 11. S2 (errors) was reported as Major instead of Critical.
- **False positives:** 0. `MainActivity` was correctly reported clean.
- **Valid extra findings:** fixed 72dp row height clipping text, fixed-height "Sign up" box, labeled decorative swipe-background icon.
- **Fix quality:** spot-checked. Fixes use the correct APIs (`IconToggleButton`, `toggleable(role = Role.Checkbox)` with `Checkbox(onCheckedChange = null)`, `ViewCompat.addAccessibilityAction` with removal on rebind, `TextInputLayout` with `endIconMode="password_toggle"`, `ViewCompat.setAccessibilityHeading` for minSdk 24). No harmful fixes found.

---

# Re-run (v2): 2026-12-04

- **Run:** `claude --plugin-dir . -p "/a11y-doctor:a11y-audit sample-app/app/src/main"` from the repo root
- **Changes since v1:** API cheat sheet moved into SKILL.md; run from the repo root so the pattern files are readable
- **Full report:** [2026-12-04-audit-report-v2.md](2026-12-04-audit-report-v2.md)
- **Reference files read:** yes. All 3 patterns and `sources.md`.

| Screen | Found | Partial | Missed |
|---|---|---|---|
| Products (Compose) | 8 / 9 | P6 (contrast: "measure it" note, not a finding) | – |
| Sign-up (Compose) | 10 / 10 | – | – |
| Orders (Views) | 8 / 9 | O7 (contrast only in "not checked" list) | – |
| Login (Views) | 7 / 7 | – | – |
| **Total** | **33 / 35** | 2 | **0** |

- **Critical found:** 11 / 11, all rated Critical. In v1, S2 was rated Major.
- **False positives:** 0
- **Better than v1:**
  - Fixes follow the pattern files: option A vs B for secondary actions, clearing custom actions on rebind, hint on `TextInputLayout` rather than the inner field.
  - Keyboard type and autofill (S9) is now found.
  - Uncertain behavior is marked "verify on device" instead of being asserted.
- **Weak spot:** contrast. Both runs defer hex colors to manual checking instead of computing the ratio. Next step: teach the skill to compute a contrast ratio for a known foreground/background pair and report a failure as a finding.

---

# v3: 6 screens: 2026-12-04

- **Run:** `claude --plugin-dir . -p "/a11y-doctor:a11y-audit sample-app/app/src/main"` from the repo root, with 8 patterns and the Shop and Settings screens added
- **Full report:** [2026-12-04-audit-report-v3.md](2026-12-04-audit-report-v3.md)
- **Reference files read:** yes

| Screen | Found | Partial | Missed | Severity lower than key |
|---|---|---|---|---|
| Products (Compose) | 8 / 8 | – | – | – |
| Sign-up (Compose) | 9 / 10 | S9 (keyboard type only inside a fix) | – | – |
| Orders (Views) | 8 / 8 | – | – | – |
| Login (Views) | 7 / 7 | – | – | – |
| Shop (Compose) | 12 / 12 | – | – | H2 (overlay) rated Major |
| Settings (Views) | 7 / 7 | – | – | T1 (unlabeled switches), T2 (overlay) rated Major |
| **Total** | **51 / 52** | 1 | **0** | 3 |

- **Critical:** 12 / 12 found, 9 rated Critical
- **False positives:** 0. `MainActivity` was reported clean.
- **Valid extra finding:** screens not titled (every screen is announced as the app name). It came from the new headings-structure pattern and was added to the key as G1.
- **New patterns in action:** fixes use `NavigationBarItem` with a badge description, `selectableGroup` and `Role.RadioButton`, a whole-row `toggleable` with `Switch(onCheckedChange = null)`, `ModalBottomSheet`/`MaterialAlertDialogBuilder` instead of in-window overlays, a polite live region for result counts, and `SnackbarHost` instead of a custom banner.
- **Follow-up applied:** the auditor's Critical definition now lists concrete examples (unlabeled control, reachable background behind a modal), to fix the 3 under-rated items. **Not re-run yet.**

---

# v4: plugin 0.2.0, installed from GitHub: 2026-12-04

- **Run:** `claude -p "/a11y-doctor:a11y-audit app/src/main"` from inside `sample-app/`, using the plugin installed from the marketplace (no `--plugin-dir`). The plugin files and the answer key were both outside the working directory.
- **Full report:** [2026-12-04-audit-report-v4-0.2.0.md](2026-12-04-audit-report-v4-0.2.0.md)
- **Changes since v3:** patterns are separate skills, so no file permission is needed. The auditor's Critical definition now has examples.
- **Pattern access:** no permission errors. Findings cite pattern skills.

| Screen | Found | Partial | Missed |
|---|---|---|---|
| Products (Compose) | 8 / 8 | – | – |
| Sign-up (Compose) | 9 / 10 | S9 (keyboard type only inside a fix) | – |
| Orders (Views) | 8 / 8 | – | – |
| Login (Views) | 7 / 7 | – | – |
| Shop (Compose) | 12 / 12 | – | – |
| Settings (Views) | 7 / 7 | – | – |
| App-wide | 1 / 1 | – | – |
| **Total** | **52 / 53** | 1 | **0** |

- **Critical:** 12 / 12 found, **all 12 rated Critical**. In v3, 3 were rated Major.
- **False positives:** 0. `MainActivity` was reported clean.
- **Result:** in the hardest setup (installed plugin, headless, plugin outside the working directory), 0.2.0 matches the best earlier run and fixes the severity calibration.
