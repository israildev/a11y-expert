## Accessibility audit: sample-app/app/src/main (Compose + Views)

The auditor read all three pattern files (`icon-button.md`, `list-item-card.md`, `text-field-error.md`) and `sources.md`. Every finding below is based on them, except where it says it relies on the SKILL.md cheat sheet. `MainActivity.kt` is accessible as written: it uses standard `Button`s, its heading has `heading()`, and its strings come from resources.

TalkBack wording below is approximate. It varies by TalkBack version, language and settings.

| # | Severity | Location | Issue | Pattern / WCAG |
|---|---|---|---|---|
| 1 | Critical | ProductListScreen.kt:76-82 | Search icon is clickable, has no label and no role, and its target is 24dp | icon-button / 1.1.1, 4.1.2, 2.5.8 |
| 2 | Critical | ProductListScreen.kt:85-117 | Swipe-to-delete has no accessibility action. The swipe background icon is a stray "delete" focus stop | list-item-card / 2.5.1 |
| 3 | Critical | SignUpScreen.kt:83-96 | Custom checkbox: 20dp, no role, no state, label not linked. Sign-up quietly fails without it | cheat sheet (toggleable) / 4.1.2, 2.5.8 |
| 4 | Critical | SignUpScreen.kt:79-81, 104-110 | Generic "Invalid input" error is shown only by color, never announced, and not attached to a field. Password is checked on every keystroke | text-field-error / 3.3.1, 4.1.3 |
| 5 | Critical | activity_orders.xml:16-20 | Back `ImageView` has no label, 24dp target, no button role | icon-button / 1.1.1, 2.5.8, 4.1.2 |
| 6 | Critical | item_order.xml:43-48; OrdersActivity.kt:76 | "More" `ImageView` has no label and a 24dp target | icon-button / 1.1.1, 2.5.8 |
| 7 | Critical | OrdersActivity.kt:37-50 | `ItemTouchHelper` swipe-to-cancel has no accessibility action | list-item-card / 2.5.1 |
| 8 | Critical | activity_login.xml:42-48; LoginActivity.kt:19 | Password visibility toggle has no label, no state, 24dp target | icon-button / 1.1.1, 4.1.2, 2.5.8 |
| 9 | Major | ProductListScreen.kt:63-69; SignUpScreen.kt:48-52 | Back icons: label describes the picture or repeats the role, no role, small target | icon-button / 2.4.6, 4.1.2, 2.5.8 |
| 10 | Major | ProductListScreen.kt:151-158 | Favorite: "Favorite button" label, no on/off state, 24dp, unlabeled in context | icon-button / 4.1.2, 2.5.8 |
| 11 | Major | ProductListScreen.kt:128-149 | Product row is not one unit: only title and subtitle are clickable, price is separate, thumbnail is read as "image" | list-item-card / 1.3.1, 1.1.1 |
| 12 | Major | SignUpScreen.kt:55-77 | Placeholder used as the label. Visible labels are not linked. "*" is the only sign that a field is required | text-field-error / 1.3.1, 3.3.2 |
| 13 | Major | SignUpScreen.kt:98-114 | "Sign up" is a `Box`, so no Button role. Its fixed 48dp height clips text at large font sizes | cheat sheet / 4.1.2, 1.4.4 |
| 14 | Major | item_order.xml:1-48; OrdersActivity.kt:73-75 | Order row is not grouped. Only the title text is clickable, and that target is small | list-item-card / 1.3.1, 2.5.8 |
| 15 | Major | item_order.xml:10-14; OrdersActivity.kt:71 | Delivery status is shown only by dot color and has no text alternative | list-item-card (pitfall) / 1.1.1, 1.3.1 |
| 16 | Major | item_order.xml:4, 27, 34, 41; activity_orders.xml:27 | `textSize` in `dp` and a fixed 72dp row height: text cannot scale or gets clipped | cheat sheet / 1.4.4 |
| 17 | Major | activity_login.xml:16-40 | `contentDescription` on an `EditText`. Hint used as the label. "Phone number" label not linked | text-field-error / 1.3.1, 3.3.2 |
| 18 | Major | LoginActivity.kt:33-43; activity_login.xml:51-58 | "Error" is generic, `announceForAccessibility` is deprecated, error shown only by red color | text-field-error / 3.3.1, 4.1.3 |
| 19 | Major | activity_login.xml:60-68; LoginActivity.kt:29 | "Forgot password?" is a clickable `TextView`: small target, no button role | icon-button (target) / 2.5.8, 4.1.2 |
| 20 | Minor | ProductListScreen.kt:70; SignUpScreen.kt:53; activity_orders.xml:22; activity_login.xml:9 | Screen titles are not marked as headings | cheat sheet / 1.3.1 |
| 21 | Minor | All demo screens and layouts | User-facing strings and labels are hardcoded instead of coming from resources | SKILL.md (Localize) |
| 22 | Minor | activity_login.xml:21-40; SignUpScreen.kt:56-77 | No `autofillHints` / `KeyboardOptions`. Email uses the default keyboard | text-field-error |

---

### 1. Search icon has no label, no role, and a 24dp target  (Critical)
**File:** `ProductListScreen.kt:76-82`
**TalkBack now:** Roughly "Double-tap to activate", or the icon is skipped or read as "Unlabelled". The user cannot find or identify search.
**Fix:**
```kotlin
IconButton(onClick = { /* open search */ }) {
    Icon(
        painter = painterResource(R.drawable.ic_search),
        contentDescription = stringResource(R.string.action_search) // "Search"
    )
}
```
**TalkBack after:** "Search, button, double-tap to activate"
**Pitfalls:** Do not write "Search button" or "magnifier icon". Drop the `.size(24.dp)` clickable: `IconButton` provides the 48dp target.

### 2. Swipe-to-delete has no accessibility action  (Critical)
**File:** `ProductListScreen.kt:85-117` (background icon at :104)
**TalkBack now:** Deleting a product is impossible. The swipe background is composed with the row, so a stray "delete" may be read as a separate stop that does nothing. As far as the auditor knows, `SwipeToDismissBox` does not add an accessibility action itself. Check this on a device.
**Fix:** Expose delete as a custom action on the row (see #11 for the full row), and hide the decorative background icon.
```kotlin
// :104
Icon(painterResource(R.drawable.ic_delete), contentDescription = null, tint = Color.White)

// :108 pass a delete callback
ProductRow(
    ...,
    onDelete = { products.remove(product) }
)
```
**TalkBack after:** "Coffee beans, Arabica, 1 kg, $24, double-tap to open details, actions available". "Delete" is listed in the TalkBack actions menu.
**Pitfalls:** The custom action must call the same removal logic as the swipe.

### 3. Custom "I agree" checkbox  (Critical)
**File:** `SignUpScreen.kt:83-96`
**Problem:** The 20dp box has no role, no checked state and no name. The terms text is a separate stop. Without this box checked, sign-up does nothing, and TalkBack users get no explanation (`:107`).
**TalkBack now:** Roughly "Double-tap to activate" on the box, then "I agree to the Terms of Service" as plain text. The state is never announced.
**Fix:** Use a standard `Checkbox` and make the whole row the toggle.
```kotlin
Row(
    modifier = Modifier
        .fillMaxWidth()
        .toggleable(value = agreed, role = Role.Checkbox, onValueChange = { agreed = it })
        .padding(vertical = 8.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(checked = agreed, onCheckedChange = null) // row handles the click
    Text(stringResource(R.string.label_agree_terms), Modifier.padding(start = 8.dp))
}
```
**TalkBack after:** "Checkbox, not checked, I agree to the Terms of Service, double-tap to toggle" (word order varies).
**Pitfalls:** Do not leave `onCheckedChange` set on the `Checkbox` as well. That creates a second focusable toggle. Also show a message when terms are not accepted (see #4).

### 4. Sign-up errors: generic, color-only, not announced  (Critical)
**File:** `SignUpScreen.kt:79-81`, `:68-71`, `:104-110`
**Problem:** After tapping "Sign up", a red "Invalid input" may appear, but nothing is announced. It does not say which field is wrong or why. If the user forgot the terms checkbox, nothing happens at all. Setting `passwordError` in `onValueChange` (`:70`) shows the error from the first character typed.
**TalkBack now:** Silence after the double-tap.
**Fix:** Use specific errors per field, put them in `supportingText` with a live region, add `error(...)` semantics, and validate on submit.
```kotlin
var emailError by remember { mutableStateOf<String?>(null) }
val emailErrorText = stringResource(R.string.error_email_invalid) // "Enter an email like name@example.com"

OutlinedTextField(
    ...,
    isError = emailError != null,
    supportingText = {
        emailError?.let {
            Text(it, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
        }
    },
    modifier = Modifier
        .fillMaxWidth()
        .semantics { emailError?.let { error(it) } }
)
// Same for password ("Use at least 8 characters").
// :68-71 remove `passwordError = it.length < 8`; validate in the submit handler only.
// Terms not accepted: show a text message with a polite live region, e.g. "Accept the Terms of Service to continue".
```
**TalkBack after:** On submit: "Enter an email like name@example.com". When the field gets focus again: "Email, edit box, error: Enter an email like name@example.com" (format varies).
**Pitfalls:** If validation stays per keystroke, a live region will interrupt typing. Check that the specific error text, not just a generic "error", is announced on your Compose version.

### 5. Orders back button has no label  (Critical)
**File:** `activity_orders.xml:16-20`, `OrdersActivity.kt:31`
**TalkBack now:** "Unlabelled, double-tap to activate" (no role).
**Fix:**
```xml
<ImageButton
    android:id="@+id/back"
    android:layout_width="48dp"
    android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:contentDescription="@string/action_navigate_up"
    android:src="@drawable/ic_arrow_back" />
```
**TalkBack after:** "Navigate up, button" (or "Back, button").

### 6. "More" in each order row has no label  (Critical)
**File:** `item_order.xml:43-48`, `OrdersActivity.kt:76-78`
**TalkBack now:** "Unlabelled, button" in every row.
**Fix (option A from list-item-card):** Make it a separate 48dp button whose label includes the order.
```xml
<ImageButton
    android:id="@+id/more"
    android:layout_width="48dp"
    android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:src="@drawable/ic_more_vert" />
```
```kotlin
more.contentDescription = context.getString(R.string.action_more_options_for, order.title) // "More options for %1$s"
```
**TalkBack after:** "More options for Order #1042, button"
**Alternative:** Expose it as a custom action on the row (option B) and set `importantForAccessibility="no"` on the button.

### 7. Swipe-to-cancel order has no accessibility action  (Critical)
**File:** `OrdersActivity.kt:37-50`
**TalkBack now:** Users cannot cancel an order. The action does not exist for them.
**Fix:** In `onBindViewHolder`, add a custom action on the row and remove the old one each time, because views are recycled.
```kotlin
// Holder: val actionIds = mutableListOf<Int>()
actionIds.forEach { ViewCompat.removeAccessibilityAction(root, it) }
actionIds.clear()
actionIds += ViewCompat.addAccessibilityAction(
    root, context.getString(R.string.action_cancel_order)
) { _, _ ->
    holder.bindingAdapterPosition.takeIf { it != RecyclerView.NO_POSITION }
        ?.let(onCancel)   // same logic as onSwiped
    true
}
```
**TalkBack after:** "..., actions available". "Cancel order" appears in the actions menu.
**Pitfalls:** If old actions are not removed on rebind, recycled rows keep stale or duplicate actions.

### 8. Password visibility toggle has no label or state  (Critical)
**File:** `activity_login.xml:42-48`, `LoginActivity.kt:19-27`
**TalkBack now:** "Unlabelled". The user cannot tell whether the password is visible.
**Fix (native first):** Use `TextInputLayout`'s built-in toggle and delete the custom `ImageView` and its click listener.
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/passwordLayout"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/label_password"
    app:endIconMode="password_toggle"
    app:errorEnabled="true">
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/password"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:autofillHints="password"
        android:inputType="textPassword" />
</com.google.android.material.textfield.TextInputLayout>
```
**TalkBack after:** Roughly "Show password, button", and its state changes when activated. Material provides the label; check it on a device.
**If you keep the custom view:** Use an `ImageButton` at 48dp with `contentDescription = @string/action_show_password`, plus `ViewCompat.setStateDescription(...)` updated on each toggle.

### 9. Back icons in Compose screens  (Major)
**File:** `ProductListScreen.kt:63-69` ("back arrow icon"), `SignUpScreen.kt:48-52` ("Back button")
**TalkBack now:** "back arrow icon, double-tap to activate" / "Back button, double-tap to activate". Neither has a role, and the target is 24dp.
**Fix (both):**
```kotlin
IconButton(onClick = onBack) {
    Icon(painterResource(R.drawable.ic_arrow_back),
         contentDescription = stringResource(R.string.action_navigate_up)) // "Navigate up"
}
```
**TalkBack after:** "Navigate up, button"

### 10. Favorite toggle has no state  (Major)
**File:** `ProductListScreen.kt:151-158`
**TalkBack now:** "Favorite button, double-tap to activate" in every row. The label repeats the role, the on/off state is missing, and the target is 24dp.
**Fix:** Use `IconToggleButton`, and expose it through the row's custom actions (see #11).
```kotlin
IconToggleButton(
    checked = isFavorite,
    onCheckedChange = { onFavorite() },
    modifier = Modifier.clearAndSetSemantics { } // reached via row custom action
) {
    Icon(
        painterResource(if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border),
        contentDescription = null,
        tint = ...
    )
}
```
**TalkBack after:** The row's actions menu shows "Add to favorites" or "Remove from favorites".
**Alternative (option A):** Keep it as a separate stop with a contextual label (`"Favorite ${product.title}"`), and do not use `clearAndSetSemantics`. The toggle then reads "checked" / "not checked".

### 11. Product row is not grouped  (Major)
**File:** `ProductListScreen.kt:128-149`
**TalkBack now:** "image" → "Coffee beans, Arabica, 1 kg, double-tap to activate" → "$24" → "Favorite button…". That is 4 stops per item, and the price is separate from its product.
**Fix:**
```kotlin
val favLabel = stringResource(if (isFavorite) R.string.action_remove_favorite else R.string.action_add_favorite)
val deleteLabel = stringResource(R.string.action_delete)
Row(
    modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.surface)
        .clickable(onClickLabel = stringResource(R.string.action_open_details), onClick = onOpen)
        .semantics {
            customActions = listOf(
                CustomAccessibilityAction(favLabel) { onFavorite(); true },
                CustomAccessibilityAction(deleteLabel) { onDelete(); true },
            )
        }
        .padding(16.dp),
    ...
) {
    Image(painterResource(R.drawable.ic_bag), contentDescription = null, modifier = Modifier.size(40.dp))
    Column(Modifier.weight(1f)) { /* remove .clickable */ ... }
    ...
}
```
**TalkBack after:** "Coffee beans, Arabica, 1 kg, $24, double-tap to open details, actions available"
**Pitfalls:** `clickable` already merges descendants, so do not add `mergeDescendants` on top. Keep the subtitle color in mind: `#BDBDBD` on white is likely below 4.5:1 contrast. Measure it.

### 12. Sign-up labels are placeholders  (Major)
**File:** `SignUpScreen.kt:55-77`
**TalkBack now:** Roughly "name@example.com, edit box". After the user types, the field has no name. The password field reads "Password" only while empty. The visible "Email" and "Password *" texts are separate, unlinked stops.
**Fix:**
```kotlin
// delete Text("Email") and Text("Password *")
OutlinedTextField(
    ...,
    label = { Text(stringResource(R.string.label_email)) },
    placeholder = { Text(stringResource(R.string.hint_email_example)) },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
)
OutlinedTextField(
    ...,
    label = { Text(stringResource(R.string.label_password_required)) }, // "Password (required)"
    supportingText = { Text(stringResource(R.string.hint_password_rules)) }, // "At least 8 characters"
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
)
```
**TalkBack after:** "Email, edit box" / "Password (required), edit box, At least 8 characters"

### 13. "Sign up" is a custom Box  (Major)
**File:** `SignUpScreen.kt:98-114`
**TalkBack now:** "Sign up, double-tap to activate", with no "button" role. With the fixed `.height(48.dp)`, the text clips at large font scale.
**Fix:**
```kotlin
Button(
    onClick = { /* validate */ },
    modifier = Modifier.padding(top = 16.dp).fillMaxWidth().heightIn(min = 48.dp)
) { Text(stringResource(R.string.action_sign_up)) }
```
**TalkBack after:** "Sign up, button"

### 14. Order row is not grouped, and the click target is the title text  (Major)
**File:** `item_order.xml:1-48`, `OrdersActivity.kt:73-75`
**TalkBack now:** "Order #1042, double-tap to activate" → "12 Nov 2026" → "$59" → "Unlabelled". The touch target is only the height of the title text.
**Fix:**
```xml
<LinearLayout ...
    android:minHeight="72dp"
    android:layout_height="wrap_content"
    android:background="?attr/selectableItemBackground"
    android:clickable="true"
    android:focusable="true">
```
```kotlin
root.setOnClickListener { /* open order */ }   // instead of title.setOnClickListener
ViewCompat.replaceAccessibilityAction(
    root, AccessibilityActionCompat.ACTION_CLICK,
    context.getString(R.string.action_open_details), null
)
```
**TalkBack after:** "Order #1042, Delivered, 12 Nov 2026, $59, double-tap to open details, actions available". The "More options" button stays a separate stop (#6).

### 15. Delivery status is shown only by color  (Major)
**File:** `item_order.xml:10-14`, `OrdersActivity.kt:71`
**Problem:** Green means delivered and orange means pending, with no text. TalkBack users and many color-blind users cannot tell the difference. WCAG 1.4.1 Use of Color, from the WCAG 2.2 spec in `sources.md`, also applies.
**Fix:** Ideally add visible status text. At a minimum, add a description that the grouped row reads:
```kotlin
status.contentDescription = context.getString(
    if (order.delivered) R.string.status_delivered else R.string.status_pending
)
```

### 16. Text sizes in dp and a fixed row height  (Major)
**File:** `item_order.xml:27, 34, 41` (16dp/12dp/16dp), `item_order.xml:4` (`layout_height="72dp"`), `activity_orders.xml:27` (22dp)
**Problem:** `dp` text ignores the user's font size setting. With `sp`, a fixed 72dp height would clip the text.
**Fix:** Use `android:textSize="16sp"`, `"12sp"`, `"16sp"` and `"22sp"` (or `textAppearance`), and `layout_height="wrap_content"` with `android:minHeight="72dp"`.

### 17. Login fields: contentDescription on EditText, hint as label  (Major)
**File:** `activity_login.xml:16-27`, `:34-40`
**TalkBack now:** The phone field reads "phone input". The `contentDescription` takes the place of the typed value and the real label. The "+996…" hint is a format example, not a label, and the "Phone number" `TextView` is not linked. The password label disappears once the user types.
**Fix:**
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/phoneLayout"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/label_phone"
    app:placeholderText="@string/hint_phone_example"
    app:errorEnabled="true">
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/phone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:autofillHints="phone"
        android:inputType="phone" />   <!-- no contentDescription, no hint here -->
</com.google.android.material.textfield.TextInputLayout>
<!-- delete the separate "Phone number" TextView; password: see #8 -->
```
**TalkBack after:** "Phone number, edit box"
**Pitfall:** Put the hint on `TextInputLayout`, not on the inner `EditText`.

### 18. Login error: generic, deprecated announcement, color-only  (Major)
**File:** `LoginActivity.kt:39-43`, `activity_login.xml:51-58`
**TalkBack now:** "Error". The user does not learn which field is wrong or what is required. `announceForAccessibility` is deprecated as of API 36.
**Fix:**
```kotlin
binding.phoneLayout.error = if (phoneOk) null else getString(R.string.error_phone_invalid)
binding.passwordLayout.error = if (passwordOk) null else getString(R.string.error_password_short)
// remove binding.root.announceForAccessibility(...) and the generic error TextView
```
**TalkBack after:** The specific error is announced, and read again on focus: "Phone number, edit box, error: Enter at least 9 digits" (format varies).
**Pitfall:** Do not combine `TextInputLayout.error` with a manual announcement. That causes double announcements.

### 19. "Forgot password?" is a clickable TextView  (Major)
**File:** `activity_login.xml:60-68`, `LoginActivity.kt:29`
**TalkBack now:** "Forgot password?, double-tap to activate", with no role. The touch target is about 16dp tall at 12sp.
**Fix:**
```xml
<com.google.android.material.button.MaterialButton
    style="?attr/borderlessButtonStyle"
    android:id="@+id/forgot"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="end"
    android:minHeight="48dp"
    android:text="@string/action_forgot_password" />
```
Also check contrast: `#9E9E9E` on white is likely below 4.5:1.

### 20. Missing headings  (Minor)
**Files:** `ProductListScreen.kt:70`, `SignUpScreen.kt:53`, `activity_orders.xml:22`, `activity_login.xml:9`
**Fix:** In Compose, add `Modifier.semantics { heading() }`. In XML, add `android:accessibilityHeading="true"` (API 28+), or `ViewCompat.setAccessibilityHeading(view, true)` for older APIs.
**TalkBack after:** "Products, heading"

### 21. Hardcoded strings  (Minor)
Examples: all labels, titles, toasts and errors in `ProductListScreen.kt`, `SignUpScreen.kt`, `LoginActivity.kt`, `OrdersActivity.kt`, `activity_login.xml` and `activity_orders.xml`. Move them to `res/values/strings.xml` so labels can be translated. The fixes above use resource names that do not exist yet.

### 22. Missing input hints  (Minor)
The Compose email field has no `KeyboardType.Email`. Neither form has autofill hints. See the fixes in #12 and #17.

---

### Not checked automatically
Contrast, real traversal order, behavior at 200% font scale, and TalkBack announcements must be verified on a device. Static review does not replace testing with TalkBack and with users.

Points to check on a device:
- **Contrast:** `#BDBDBD` subtitle/date text (ProductListScreen.kt:147, item_order.xml:33), `#9E9E9E` "Forgot password?", `#FF0000` error text, and the status dots against non-text contrast (1.4.11).
- **Swipe-to-dismiss:** whether `SwipeToDismissBox` exposes any action by default.
- **Error announcements:** that the specific `error(...)` text is announced on your Compose version.
- **Material toggle:** what the `password_toggle` end icon announces.
- **Large font scale:** behavior of both list rows and the top bars at 200% font size.
- **Tools:** run Accessibility Scanner on each screen, and Espresso `AccessibilityChecks.enable()` on the Views screens.

**Sources:**
- WCAG 2.2 (https://www.w3.org/TR/WCAG22/), criteria 1.1.1, 1.3.1, 1.4.4, 2.4.6, 2.5.1, 2.5.8, 3.3.1, 3.3.2, 4.1.2, 4.1.3
- Compose semantics: https://developer.android.com/develop/ui/compose/accessibility/semantics
- Compose merging and clearing: https://developer.android.com/develop/ui/compose/accessibility/merging-clearing
- Make apps more accessible (Views): https://developer.android.com/guide/topics/ui/accessibility/apps
- Test accessibility: https://developer.android.com/guide/topics/ui/accessibility/testing

**Files reviewed** (all under `sample-app/app/src/main/`):
- `java/dev/a11yexpert/sample/compose/ProductListScreen.kt`
- `java/dev/a11yexpert/sample/compose/SignUpScreen.kt`
- `java/dev/a11yexpert/sample/views/OrdersActivity.kt`
- `java/dev/a11yexpert/sample/views/LoginActivity.kt`
- `res/layout/activity_orders.xml`
- `res/layout/item_order.xml`
- `res/layout/activity_login.xml`
- `java/dev/a11yexpert/sample/MainActivity.kt` (no issues)
- `java/dev/a11yexpert/sample/compose/ComposeDemoActivity.kt` (no issues)

---

**Which findings should I fix first?** Some possible orders:
- **All 8 Critical findings (#1–8).** These are the blockers: elements with no label, and swipe-only actions that TalkBack users can't reach at all.
- **One screen at a time.** For example, ProductListScreen (#1, 2, 9, 10, 11, 20) or Login (#8, 17, 18, 19), so each change stays small and easy to review.
- **Compose only or Views only.**

Fixes that use string resources need entries in `strings.xml` (#21). I'll add those for whatever I change.
