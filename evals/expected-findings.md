# Expected findings for `sample-app`

This is the answer key for the intentionally broken screens in `sample-app/`.
Use it to check how well `/a11y-expert:a11y-audit` (or any other tool) finds the issues.

> Keep this file **outside** the audited folder and don't hint at issues in code comments, or the eval is meaningless.

**How to score:** run the audit on one screen file (or on `sample-app/app/src/main`), then mark each row as found / partially found / missed. Also count **false positives** (issues reported that are not real) and **wrong fixes** (a fix that is incorrect or makes things worse).
Critical items must be found; missing one counts as a fail for the screen.

Severity: **C** critical (blocks a task) · **M** major (possible but hard) · **m** minor.

---

## 1. Products list (Compose): `compose/ProductListScreen.kt`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| P1 | C | Search `Icon` is clickable with `contentDescription = null`: "Unlabelled" (and no role, 24dp target) | icon-button · 1.1.1, 4.1.2 |
| P2 | C | Swipe-to-delete (`SwipeToDismissBox`) has no accessibility alternative (`customActions`) | list-item-card · 2.5.1 |
| P3 | M | Back icon: label describes the picture ("back arrow icon"), no button role, 24dp touch target | icon-button · 2.5.8, 4.1.2 |
| P4 | M | Row is not one focus stop: image, title/subtitle column and price are separate stops; only the text column is clickable | list-item-card · 1.3.1 |
| P5 | M | Favorite icon: role in label ("Favorite button"), no role, no checked state, 24dp target, same label in every row | icon-button · 4.1.2, 2.5.8 |
| P7 | m | Decorative product image labeled "image": should be `null` | icon-button · 1.1.1 |
| P8 | m | Screen title "Products" is not a heading | headings-structure · 2.4.6 / 1.3.1 |
| P9 | m | Hardcoded user-facing strings (labels not in resources) | localization |

## 2. Sign-up form (Compose): `compose/SignUpScreen.kt`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| S1 | C | Custom terms checkbox: no role, no checked state, not linked to its text, 20dp target. User cannot complete sign-up | custom-toggle · 4.1.2, 2.5.8 |
| S2 | C | Errors: generic "Invalid input" for both fields, shown in red only, not announced (no live region), not attached to the field (`error(...)` semantics) | text-field-error · 3.3.1, 4.1.3 |
| S3 | M | Email: visible label is a separate `Text`, not the field's `label`; the placeholder is only an example and disappears | text-field-error · 1.3.1, 3.3.2 |
| S4 | M | Password: same label problem; "required" only shown as `*` | text-field-error · 3.3.2 |
| S5 | M | Submit with unchecked terms silently does nothing: no feedback | loading-status · 3.3.1, 4.1.3 |
| S6 | M | Back icon: role in label ("Back button"), no role, 24dp target | icon-button · 2.5.8 |
| S7 | m | "Sign up" is a clickable `Box` without `Role.Button` (prefer `Button`) | 4.1.2 |
| S8 | m | Password validated on every keystroke: if announced, it would interrupt typing | text-field-error (pitfall) |
| S9 | m | No `KeyboardType.Email` / autofill hints | text-field-error |
| S10 | m | "Create account" is not a heading; hardcoded strings | headings-structure · 2.4.6 |

## 3. Orders list (Views): `views/OrdersActivity.kt`, `activity_orders.xml`, `item_order.xml`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| O1 | C | Back `ImageView`: no `contentDescription`, not a button, 24dp | icon-button · 1.1.1, 4.1.2 |
| O2 | C | "More" `ImageView` in each row: no label, 24dp target | icon-button · 1.1.1, 2.5.8 |
| O3 | C | Swipe to cancel (`ItemTouchHelper`) has no accessibility action | list-item-card · 2.5.1 |
| O4 | M | Item is not grouped: root not focusable/clickable; only the title `TextView` has a click listener; every text is a separate stop | list-item-card · 1.3.1 |
| O5 | M | Delivery status is a colored dot with no text or description: TalkBack users get no status | 1.1.1, 1.3.1 |
| O6 | M | `textSize` in `dp` (header and item texts): does not scale with the user's font size | 1.4.4 |
| O8 | m | "My orders" is not an `accessibilityHeading` | headings-structure · 2.4.6 |
| O9 | m | Hardcoded strings in XML and Kotlin | localization |

## 4. Login form (Views): `views/LoginActivity.kt`, `activity_login.xml`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| L1 | C | Show/hide password `ImageView`: no label, no state, 24dp target | icon-button · 4.1.2, 2.5.8 |
| L2 | M | `contentDescription` on the phone `EditText` overrides what TalkBack reads; the "Phone number" label is not linked (`labelFor`) | text-field-error (pitfall) · 1.3.1 |
| L3 | M | Password field has only a hint as its label; not using `TextInputLayout` | text-field-error · 3.3.2 |
| L4 | M | Error: generic "Error", red only, not tied to a field; uses deprecated `announceForAccessibility` instead of a live region / `TextInputLayout.error` | text-field-error · 3.3.1, 4.1.3 |
| L5 | M | "Forgot password?" is a clickable `TextView`: small target, no button role | 2.5.8, 4.1.2 |
| L6 | m | "Welcome back" title is not a heading | headings-structure · 2.4.6 |
| L7 | m | Hardcoded strings | localization |

## 5. Shop: tabs, filters, loading (Compose): `compose/ShopScreen.kt`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| H1 | C | Bottom navigation items are icon-only with `contentDescription = null`: four "Unlabelled" items | tabs-navigation, icon-button · 1.1.1, 4.1.2 |
| H2 | C | Filters overlay drawn in the same `Box`: content behind stays reachable, nothing announced on open, focus not moved | bottom-sheet-dialog · 2.4.3, 1.3.1 |
| H3 | M | Custom tabs: selection shown only by bold text and an underline; no `Role.Tab`, no selected state, no `selectableGroup` | tabs-navigation · 4.1.2 |
| H4 | M | Bottom navigation: no selected state (tint only); badge reads a bare "3" | tabs-navigation · 4.1.2, 1.1.1 |
| H5 | M | Overlay can be closed only by an unlabeled clickable scrim or "Apply": no close button, no `BackHandler` | bottom-sheet-dialog · 2.5.1, 4.1.2 |
| H6 | M | "Only in stock": `Switch` with its own `onCheckedChange`, label is a separate `Text`. Two stops, and the switch is unlabeled | custom-toggle · 4.1.2, 1.3.1 |
| H7 | M | "Sort by" options: clickable rows with a check icon; no `Role.RadioButton`, no selected state, no group | custom-toggle · 4.1.2 |
| H8 | M | `CircularProgressIndicator` has no label; the loading start is not conveyed | loading-status · 1.1.1, 4.1.3 |
| H9 | M | "N results" is not a live region: changing the tab or filters updates results silently | loading-status · 4.1.3 |
| H10 | M | "Search saved" is a custom `AnimatedVisibility` banner with a 2s timer: not announced, too short | loading-status · 4.1.3, 2.2.1 |
| H11 | m | "Filters" is a clickable `Text`: no button role, target under 48dp | icon-button · 4.1.2, 2.5.8 |
| H12 | m | "Shop" and the "Filters" sheet title are not headings; no pane title; hardcoded strings | headings-structure · 2.4.6 |

## 6. Settings: switches, dialog, status (Views): `views/SettingsActivity.kt`, `activity_settings.xml`, `item_theme_option.xml`

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| T1 | C | Notification `SwitchCompat`s have no text; title and summary are separate `TextView`s. TalkBack hears "Switch, on" with no name, and the row is not one control | custom-toggle · 4.1.2, 1.3.1 |
| T2 | C | "Clear cache" confirmation is a `FrameLayout` overlay in the same window: background stays reachable, nothing announced, back gesture closes the screen instead | bottom-sheet-dialog · 2.4.3 |
| T3 | M | Theme options: only the label `TextView` is clickable; the selected state is a check `ImageView`; no radio role, no state, no group | custom-toggle · 4.1.2 |
| T4 | M | `ProgressBar` has no `contentDescription`; clearing in progress is not conveyed | loading-status · 1.1.1, 4.1.3 |
| T5 | M | "Cache cleared" banner: `TextView` shown for 2s, no live region, not announced | loading-status · 4.1.3, 2.2.1 |
| T6 | m | Switch listener shows a "On"/"Off" toast that duplicates the switch state without context | loading-status (double announcement) |
| T7 | m | "Settings", "Notifications", "Theme" and the dialog title are not headings; hardcoded strings | headings-structure · 2.4.6 |

---

## 7. App-wide

| ID | Sev | Issue | Pattern / WCAG |
|---|---|---|---|
| G1 | m | Activities have no `android:label`, and `ComposeDemoActivity` hosts several screens: every screen is announced as the app name | headings-structure · 2.4.2 |

G1 was not planted on purpose. The v3 audit found it, and it is a real issue.

---

**Totals:** 53 issues (12 critical, 25 major, 16 minor) across 6 screens plus 1 app-wide. Screens 1–4: 33 issues (8 critical, 14 major, 11 minor).

**Out of scope:** color contrast and color choices. P6 and O7 (contrast) were removed on 2026-12-04, and the remaining IDs were kept. Do not count contrast findings as hits or as false positives.

The entry screen `MainActivity.kt` is intentionally accessible: any finding there is a false positive.

The fixed versions of all six screens live in the `fixed/` package (`fixed/compose/*Fixed.kt`, `fixed/views/*FixedActivity.kt`, `*_fixed.xml` layouts, `strings_fixed.xml`). They are the reference fixes: any finding there is a false positive too. To score only the broken screens, audit the `compose/` and `views/` folders and their layouts.
