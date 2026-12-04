# Sources

Cite these. Paraphrase; do not copy text verbatim.

## Android (Google)
- Accessibility overview: https://developer.android.com/guide/topics/ui/accessibility
- Compose accessibility: https://developer.android.com/develop/ui/compose/accessibility
- Compose semantics: https://developer.android.com/develop/ui/compose/accessibility/semantics
- Compose merging and clearing: https://developer.android.com/develop/ui/compose/accessibility/merging-clearing
- Compose traversal order: https://developer.android.com/develop/ui/compose/accessibility/traversal
- Make apps more accessible (Views): https://developer.android.com/guide/topics/ui/accessibility/apps
- Test accessibility: https://developer.android.com/guide/topics/ui/accessibility/testing
- Accessibility Test Framework (ATF): https://github.com/google/Accessibility-Test-Framework-for-Android
- Accessibility Scanner: https://support.google.com/accessibility/android/answer/6376570
- TalkBack user guide: https://support.google.com/accessibility/android/answer/6283677

## Material Design
- Material 3 accessible design: https://m3.material.io/foundations/accessible-design/overview

## WCAG 2.2 (W3C)
- Specification: https://www.w3.org/TR/WCAG22/
- Understanding docs: https://www.w3.org/WAI/WCAG22/Understanding/

Most relevant success criteria for mobile:

| SC | Name | Typical Android issue |
|---|---|---|
| 1.1.1 | Non-text Content | Icon without `contentDescription` |
| 1.3.1 | Info and Relationships | No headings, label not linked to field |
| 1.4.4 | Resize Text | Clipped text at large font scale |
| 2.2.1 | Timing Adjustable | Snackbar/banner disappears too fast |
| 2.4.2 | Page Titled | Screen change not announced |
| 2.4.3 | Focus Order | Illogical TalkBack traversal, focus escapes a modal |
| 2.4.6 | Headings and Labels | Missing or vague labels |
| 2.5.1 | Pointer Gestures | Swipe-only actions |
| 2.5.8 | Target Size (Minimum) | Tiny tap targets (Android recommends 48dp) |
| 3.3.1 / 3.3.2 | Error Identification / Labels or Instructions | Error not described in text, placeholder as label |
| 4.1.2 | Name, Role, Value | Custom controls without role or state |
| 4.1.3 | Status Messages | Errors, loading, results not announced |

## Community
- Appt (platform-specific how-tos, incl. Compose and Android Views): https://appt.org/en/docs
