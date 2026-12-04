## Accessibility audit: sample-app/app/src/main (Compose and Views)

**Read this first:** I couldn't read the skill's reference files. `../skills/a11y-doctor/references/apis.md`, `sources.md` and `patterns/*.md` are outside this session's allowed directory, so every request to open them was denied. The findings and fixes below come from reading the source code. I only used APIs I'm sure exist, and I cited official Android doc URLs and WCAG 2.2 success criteria directly, not entries from `sources.md`. Please check the citations and fixes against the pattern files before acting on them. I also did not open `evals/expected-findings.md`, so this audit was done without seeing the expected answers.

TalkBack wording below is approximate. It varies by TalkBack version, language and settings.

| # | Severity | Location | Issue | Pattern / WCAG |
|---|---|---|---|---|
| 1 | Critical | compose/ProductListScreen.kt:87-114 | Swipe-to-delete has no accessibility action | list-item-card / 2.5.1, 2.1.1 |
| 2 | Critical | compose/ProductListScreen.kt:76-82 | Search icon is clickable but has no label (`contentDescription = null`), and the target is 24dp | icon-button / 1.1.1, 4.1.2, 2.5.8 |
| 3 | Critical | compose/SignUpScreen.kt:83-96 | Custom terms checkbox has no label, no role and no state, and is 20dp. This blocks sign-up | apis (toggleable) / 4.1.2, 2.5.8 |
| 4 | Critical | views/OrdersActivity.kt:37-50 | `ItemTouchHelper` swipe-to-cancel has no accessibility action | list-item-card / 2.5.1, 2.1.1 |
| 5 | Critical | res/layout/item_order.xml:43-48, OrdersActivity.kt:76 | "More" `ImageView` has no label and is 24dp | icon-button / 1.1.1, 4.1.2, 2.5.8 |
| 6 | Critical | res/layout/activity_orders.xml:16-20 | Back `ImageView` has no label and is 24dp | icon-button / 1.1.1, 2.5.8 |
| 7 | Critical | res/layout/activity_login.xml:42-48, LoginActivity.kt:19-27 | Password visibility toggle has no label and no state, and is 24dp | icon-button, text-field-error / 4.1.2 |
| 8 | Major | compose/ProductListScreen.kt:151-158 | Favorite label repeats the role ("Favorite button"), has no on/off state, and is 24dp | icon-button / 4.1.2, 2.5.8 |
| 9 | Major | compose/ProductListScreen.kt:128-149 | Product row is not grouped (3-4 separate stops); image labeled "image" | list-item-card / 1.3.1, 1.1.1 |
| 10 | Major | ProductListScreen.kt:63-69, SignUpScreen.kt:48-52 | Back icons are labeled by appearance or repeat the role, have no role and are 24dp | icon-button / 2.5.8, 4.1.2 |
| 11 | Major | compose/SignUpScreen.kt:55-77 | Placeholder used as the label; visible label not linked to the field | text-field-error / 1.3.1, 3.3.2 |
| 12 | Major | compose/SignUpScreen.kt:60,73,79-81,104-110 | Errors shown mostly by color, generic text, not announced; unchecked terms fail silently | text-field-error / 1.4.1, 3.3.1, 4.1.3 |
| 13 | Major | res/layout/activity_login.xml:16-40 | `contentDescription` on `EditText`, no `labelFor`, hint used as the only label | text-field-error / 1.3.1, 3.3.2 |
| 14 | Major | LoginActivity.kt:39-42, activity_login.xml:51-58 | Generic "Error", color only, deprecated `announceForAccessibility` | text-field-error / 3.3.1, 4.1.3 |
| 15 | Major | res/layout/activity_login.xml:60-68 | "Forgot password?" is a clickable `TextView` that is shorter than 48dp (12sp, wrap_content) | apis / 2.5.8 |
| 16 | Major | item_order.xml:1-41, OrdersActivity.kt:73 | Order row is not grouped; only the title is clickable | list-item-card / 1.3.1 |
| 17 | Major | item_order.xml:10-14, OrdersActivity.kt:71 | Delivery status shown only by dot color | list-item-card / 1.4.1, 1.1.1 |
| 18 | Major | item_order.xml:4,27,34,41; activity_orders.xml:27 | `textSize` in `dp`; fixed 72dp row height | apis / 1.4.4 |
| 19 | Minor | ProductListScreen.kt:70; SignUpScreen.kt:53; activity_login.xml:9-14; activity_orders.xml:22-27 | Screen titles not marked as headings | apis / 1.3.1, 2.4.6 |
| 20 | Minor | compose/SignUpScreen.kt:98-114 | "Sign up" is a custom `Box`, not a `Button`: no role, fixed 48dp height | apis / 4.1.2, 1.4.4 |
| 21 | Minor | ProductListScreen.kt:104; SignUpScreen.kt:65 | Decorative delete icon has a label; "Password *" asterisk read aloud | icon-button / 1.1.1, 3.3.2 |
| 22 | Minor | All demo screens | Hardcoded user-facing strings and labels (only `MainActivity` uses resources) | AGENTS.md "Localize" |

---

### 1. Swipe-to-delete has no accessibility action  (Critical)
**File:** `sample-app/app/src/main/java/dev/a11ydoctor/sample/compose/ProductListScreen.kt:87-114`
**Problem:** The only way to delete a product is a swipe. TalkBack takes over swipe gestures, and switch or keyboard users can't swipe at all, so deleting can't be done.
**TalkBack now:** roughly "Coffee beans, Arabica, 1 kg, double tap to activate". No delete option is offered.
**Fix:** add a custom action next to the swipe.
```kotlin
// ProductListScreen, inside items { }
ProductRow(
    ...,
    onDelete = { products.remove(product) }
)

// ProductRow
val deleteLabel = stringResource(R.string.action_delete_product)
Row(
    modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.surface)
        .clickable(onClickLabel = stringResource(R.string.action_open_details), onClick = onOpen)
        .semantics {
            customActions = listOf(
                CustomAccessibilityAction(deleteLabel) { onDelete(); true }
            )
        }
        .padding(16.dp),
```
**TalkBack after:** roughly "Coffee beans, Arabica, 1 kg, $24, double tap to open details, actions available". The Actions menu lists "Delete".
**Pitfalls:** Return `true` from the action. Don't put the action on the `backgroundContent` icon. Consider an undo snackbar, and give it a live region (see #12).
**Verify:** With TalkBack on, focus a row, open the Actions menu (three-finger tap or swipe up then right, depending on version), then choose Delete.
**Reference:** https://developer.android.com/develop/ui/compose/accessibility/semantics ; WCAG 2.2 SC 2.5.1 Pointer Gestures, SC 2.1.1 Keyboard.

### 2. Search icon has no label  (Critical)
**File:** ProductListScreen.kt:76-82
**TalkBack now:** roughly "Unlabeled, double tap to activate". The target is 24×24dp.
**Fix:**
```kotlin
IconButton(onClick = { /* search */ }) {
    Icon(painterResource(R.drawable.ic_search), contentDescription = stringResource(R.string.search))
}
```
**TalkBack after:** roughly "Search, button".
**Pitfalls:** `IconButton` provides the Button role and a 48dp target. Don't also write "button" in the label.
**Reference:** https://developer.android.com/develop/ui/compose/accessibility ; https://support.google.com/accessibility/android/answer/7101858 (touch target size) ; WCAG 2.2 SC 1.1.1, SC 4.1.2, SC 2.5.8.

### 3. Custom terms checkbox has no label, role or state  (Critical)
**File:** SignUpScreen.kt:83-96
**Problem:** The 20dp `Box` is clickable but has no label, role or checked state. The text next to it is a separate focus stop. A blind user can't tell what the control is or whether it's checked, so they can't complete sign-up.
**TalkBack now:** roughly "Double tap to activate" (no label), then a separate stop: "I agree to the Terms of Service".
**Fix:**
```kotlin
Row(
    modifier = Modifier
        .fillMaxWidth()
        .toggleable(value = agreed, role = Role.Checkbox, onValueChange = { agreed = it })
        .heightIn(min = 48.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(checked = agreed, onCheckedChange = null)
    Text(stringResource(R.string.terms_agree), Modifier.padding(start = 8.dp))
}
```
**TalkBack after:** roughly "Not checked, I agree to the Terms of Service, checkbox, double tap to toggle".
**Pitfalls:** Pass `onCheckedChange = null` so the Checkbox doesn't become a second focus stop. Don't add a `contentDescription` that duplicates the text.
**Reference:** https://developer.android.com/develop/ui/compose/accessibility/semantics ; WCAG 2.2 SC 4.1.2, SC 2.5.8.

### 4. Orders swipe-to-cancel has no accessibility action  (Critical)
**File:** `sample-app/app/src/main/java/dev/a11ydoctor/sample/views/OrdersActivity.kt:37-50`
**TalkBack now:** no way to cancel an order.
**Fix:** route swipe and action through one callback, and clear the old action on rebind.
```kotlin
class Holder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root) {
    var cancelActionId = View.NO_ID
}

// onBindViewHolder
if (holder.cancelActionId != View.NO_ID) {
    ViewCompat.removeAccessibilityAction(holder.itemView, holder.cancelActionId)
}
holder.cancelActionId = ViewCompat.addAccessibilityAction(
    holder.itemView, context.getString(R.string.action_cancel_order)
) { _, _ ->
    val pos = holder.bindingAdapterPosition
    if (pos != RecyclerView.NO_POSITION) onCancel(pos)
    true
}
```
`onCancel` is the same lambda the `onSwiped` callback calls.
**TalkBack after:** row focused, then roughly "actions available", with "Cancel order" in the Actions menu.
**Pitfalls:** If you don't remove the action on rebind, recycled holders pile up duplicate actions or act on stale positions. Cancelling an order deserves a confirm or undo step.
**Reference:** https://developer.android.com/guide/topics/ui/accessibility/apps ; WCAG 2.2 SC 2.5.1, SC 2.1.1.

### 5. "More" icon in order rows has no label  (Critical)
**File:** item_order.xml:43-48, OrdersActivity.kt:76
**TalkBack now:** roughly "Unlabeled, double tap to activate", repeated on every row. The target is 24dp.
**Fix:**
```xml
<ImageButton
    android:id="@+id/more"
    android:layout_width="48dp"
    android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:src="@drawable/ic_more_vert" />
```
```kotlin
more.contentDescription = context.getString(R.string.more_options_for, order.title)
```
**TalkBack after:** roughly "More options for Order #1042, button".
**Pitfalls:** Use a per-row label so lots of identical "More options" stops can be told apart. You could also expose these options as row accessibility actions (#4).
**Reference:** https://support.google.com/accessibility/android/answer/7158690 (content labels) ; WCAG 2.2 SC 1.1.1, SC 2.5.8.

### 6. Orders back button has no label  (Critical)
**File:** activity_orders.xml:16-20
**TalkBack now:** roughly "Unlabeled, double tap to activate".
**Fix:** `ImageButton`, 48dp, `android:contentDescription="@string/navigate_up"`, `android:background="?attr/selectableItemBackgroundBorderless"`. Better still, use a `MaterialToolbar` with navigation-icon support.
**TalkBack after:** roughly "Navigate up, button".
**Reference:** WCAG 2.2 SC 1.1.1, SC 2.5.8.

### 7. Password visibility toggle has no label or state  (Critical)
**File:** activity_login.xml:42-48, LoginActivity.kt:19-27
**TalkBack now:** roughly "Unlabeled, double tap to activate". Nothing is announced when visibility changes.
**Fix (native first):** replace the FrameLayout, EditText and ImageView with Material's built-in toggle. The `material` dependency is already present.
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/passwordLayout"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/password_label"
    app:endIconMode="password_toggle">
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/password"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="textPassword" />
</com.google.android.material.textfield.TextInputLayout>
```
Delete the manual toggle code in LoginActivity.kt:19-27.
**TalkBack after:** roughly "Show password, button". The label and state are provided by Material, so check the exact wording on a device.
**Reference:** https://developer.android.com/guide/topics/ui/accessibility/apps ; WCAG 2.2 SC 4.1.2.

### 8. Favorite toggle: label repeats role, no state, small target  (Major)
**File:** ProductListScreen.kt:151-158
**TalkBack now:** roughly "Favorite button, double tap to activate". It sounds the same whether favorited or not. Target is 24dp.
**Fix:**
```kotlin
IconToggleButton(checked = isFavorite, onCheckedChange = { onFavorite() }) {
    Icon(
        painterResource(if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border),
        contentDescription = stringResource(R.string.favorite),
        tint = ...
    )
}
```
**TalkBack after:** roughly "Favorite, checked" or "Favorite, not checked". The state comes from the toggle.
**Pitfalls:** Don't swap the label between "Favorite" and "Unfavorite" and also expose the toggle state. That announces the state twice.
**Reference:** WCAG 2.2 SC 4.1.2, SC 2.5.8.

### 9. Product row not grouped; vague image label  (Major)
**File:** ProductListScreen.kt:128-149
**TalkBack now:** roughly "image", then "Coffee beans, Arabica, 1 kg, double tap to activate", then "$24", then the favorite toggle. That is four stops per product.
**Fix:** the whole-row `clickable` from #1 merges the title, subtitle and price. Then:
```kotlin
Image(painterResource(R.drawable.ic_bag), contentDescription = null, modifier = Modifier.size(40.dp))
Column(Modifier.weight(1f)) { /* remove .clickable */ ... }
```
**TalkBack after:** roughly "Coffee beans, Arabica, 1 kg, $24, double tap to open details", then "Favorite, not checked".
**Also:** the subtitle color `#BDBDBD` (line 147) on a light surface is likely to fail the contrast requirement. Check it with a tool.
**Reference:** https://developer.android.com/develop/ui/compose/accessibility/merging-clearing ; WCAG 2.2 SC 1.3.1, SC 1.1.1, SC 1.4.3.

### 10. Back icons: appearance or role in label, no role, 24dp  (Major)
**Files:** ProductListScreen.kt:63-69 ("back arrow icon"), SignUpScreen.kt:48-52 ("Back button")
**TalkBack now:** roughly "back arrow icon, double tap to activate" and "Back button, double tap to activate".
**Fix:**
```kotlin
IconButton(onClick = onBack) {
    Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.navigate_up))
}
```
**TalkBack after:** roughly "Navigate up, button".
**Reference:** WCAG 2.2 SC 2.5.8, SC 4.1.2.

### 11. Sign-up fields use the placeholder as the label  (Major)
**File:** SignUpScreen.kt:55-77
**TalkBack now:** roughly "Email", then a separate stop "Edit box". The placeholder may or may not be read. Once the user types, nothing names the field.
**Fix:** remove the standalone `Text("Email")` and `Text("Password *")` and use `label`.
```kotlin
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    label = { Text(stringResource(R.string.email_label)) },
    placeholder = { Text(stringResource(R.string.email_placeholder)) },
    ...
)
```
**TalkBack after:** roughly "Edit box, Email".
**Reference:** WCAG 2.2 SC 1.3.1, SC 3.3.2.

### 12. Sign-up errors: color only, generic, not announced; silent failure  (Major)
**File:** SignUpScreen.kt:60, 73, 79-81, 104-110
**Problems:**
- `isError` mostly turns the field red. Material 3 may attach a generic default error ("Invalid input"), but that doesn't say what is wrong. I didn't verify the default wording.
- The shared "Invalid input" text is red, generic, and not tied to a field or announced.
- If the terms box isn't checked, tapping "Sign up" does nothing, with no message.
- The password is validated on every keystroke (line 70), so the error flashes from the first character.

**TalkBack now:** after tapping "Sign up", nothing is announced.
**Fix:**
```kotlin
val emailErrorMsg = stringResource(R.string.error_email_invalid)
OutlinedTextField(
    ...,
    isError = emailError,
    supportingText = { if (emailError) Text(emailErrorMsg) },
    modifier = Modifier.fillMaxWidth().semantics { if (emailError) error(emailErrorMsg) }
)
// Same for the password ("Use at least 8 characters"). Validate on submit, not per keystroke.

// Form-level message (e.g. terms not accepted):
if (formMessage != null) {
    Text(formMessage, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
}
```
On submit, you can also move focus to the first invalid field with a `FocusRequester`.
**TalkBack after:** roughly "Edit box, Email, error: Enter a valid email address". After submit, "You must accept the Terms of Service" is announced.
**Pitfalls:** A live region on text that is re-validated on every keystroke will announce constantly.
**Reference:** https://developer.android.com/develop/ui/compose/accessibility/semantics ; WCAG 2.2 SC 1.4.1, SC 3.3.1, SC 4.1.3.

### 13. Login: `contentDescription` on `EditText`, unlinked label, hint as the only label  (Major)
**File:** activity_login.xml:16-40
**TalkBack now:** the phone field reads roughly "phone input, edit box". The description overrides the field's own semantics, and "Phone number" is a separate, unlinked stop. The password field relies on its hint, which disappears once the user types.
**Fix:** remove `android:contentDescription` and use a `TextInputLayout` with the hint on the layout, not on the inner field.
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/phoneLayout"
    android:hint="@string/phone_label"
    app:placeholderText="@string/phone_placeholder" ...>
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/phone" android:inputType="phone" ... />
</com.google.android.material.textfield.TextInputLayout>
```
Delete the standalone "Phone number" TextView. If you keep it instead, add `android:labelFor="@id/phone"`. Use the same layout for the password (#7).
**TalkBack after:** roughly "Edit box, Phone number".
**Reference:** https://developer.android.com/guide/topics/ui/accessibility/apps ; WCAG 2.2 SC 1.3.1, SC 3.3.2.

### 14. Login error: generic, color only, deprecated announcement  (Major)
**File:** LoginActivity.kt:39-42, activity_login.xml:51-58
**TalkBack now:** roughly "Error". It doesn't say which field or why. `announceForAccessibility` is deprecated in API 36.
**Fix:**
```kotlin
binding.phoneLayout.error = if (phoneOk) null else getString(R.string.error_phone_short)
binding.passwordLayout.error = if (passwordOk) null else getString(R.string.error_password_short)
// remove announceForAccessibility(...)
```
If you keep a standalone summary `TextView`, add `android:accessibilityLiveRegion="polite"` to it.
**TalkBack after:** roughly "Phone number, error: Enter at least 9 digits". TextInputLayout exposes the error to accessibility services. Check the exact timing on a device.
**Reference:** https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence) ; WCAG 2.2 SC 3.3.1, SC 4.1.3.

### 15. "Forgot password?" target is too small  (Major)
**File:** activity_login.xml:60-68
**Fix:** use a `Button` with `style="?attr/borderlessButtonStyle"` (or Material's TextButton style), or add `android:minHeight="48dp"` with `android:gravity="center_vertical"`. Also check the contrast of `#9E9E9E` at 12sp.
**TalkBack after:** roughly "Forgot password?, button".
**Reference:** https://support.google.com/accessibility/android/answer/7101858 ; WCAG 2.2 SC 2.5.8, SC 1.4.3.

### 16. Order row not grouped; only the title is clickable  (Major)
**File:** item_order.xml, OrdersActivity.kt:73
**TalkBack now:** roughly "Order #1042, double tap to activate", then "12 Nov 2026", then "$59", then the "more" button.
**Fix:** move the click listener to `holder.itemView` and remove it from `title`.
```kotlin
holder.itemView.setOnClickListener { /* open order */ }
```
A clickable parent becomes one focus stop that reads its non-focusable children. "More" stays a separate stop.
**TalkBack after:** roughly "Order #1042, 12 Nov 2026, $59, Delivered, double tap to activate".
**Reference:** https://developer.android.com/guide/topics/ui/accessibility/principles ; WCAG 2.2 SC 1.3.1.

### 17. Delivery status shown only by dot color  (Major)
**File:** item_order.xml:10-14, OrdersActivity.kt:71
**TalkBack now:** status isn't announced at all.
**Fix:** add a visible status `TextView` set from `R.string.status_delivered` or `R.string.status_in_transit`. This also helps color-blind sighted users. Mark the dot `android:importantForAccessibility="no"`.
**TalkBack after:** "Delivered" is read as part of the grouped row (#16).
**Reference:** WCAG 2.2 SC 1.4.1, SC 1.1.1.

### 18. Text sizes in dp; fixed row height  (Major)
**Files:** item_order.xml:27, 34, 41 and activity_orders.xml:27 (`textSize="..dp"`), item_order.xml:4 (`layout_height="72dp"`)
**Problem:** dp text ignores the user's font-size setting, and the fixed height will clip text once it does scale.
**Fix:** change `16dp` to `16sp` (and the others the same way). Replace `android:layout_height="72dp"` with `wrap_content` plus `android:minHeight="72dp"`.
**Reference:** WCAG 2.2 SC 1.4.4 Resize Text.

### 19. Screen titles not marked as headings  (Minor)
**Fix:** in Compose, `Modifier.semantics { heading() }` on "Products" and "Create account". In Views (minSdk 24), `ViewCompat.setAccessibilityHeading(view, true)` on "Welcome back" and "My orders". `android:accessibilityHeading` needs API 28.
**TalkBack after:** roughly "Products, heading".
**Reference:** WCAG 2.2 SC 1.3.1, SC 2.4.6.

### 20. "Sign up" is a custom Box  (Minor)
**File:** SignUpScreen.kt:98-114
**TalkBack now:** roughly "Sign up, double tap to activate", without the Button role. The fixed `height(48.dp)` clips text at large font scale.
**Fix:** `Button(onClick = { ... }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.sign_up)) }`.
**TalkBack after:** roughly "Sign up, button".

### 21. Decorative delete icon labeled; asterisk read aloud  (Minor)
- ProductListScreen.kt:104: the swipe background icon is decorative. Set `contentDescription = null`. The action label comes from #1.
- SignUpScreen.kt:65: "Password *" is read as roughly "Password star". Say "required" in the label or supporting text instead.

### 22. Hardcoded strings  (Minor)
Every label, title, error and toast in the four demo screens is hardcoded: "back arrow icon", "Favorite button", "Error", "Invalid input", "phone input", "Products", and so on. Move them to `res/values/strings.xml` so they can be translated. Only `MainActivity` uses resources today.

---

### Not checked automatically
- **Contrast:** `#BDBDBD` subtitles and dates, `#9E9E9E` "Forgot password?", red error text.
- **Real traversal order:** for example, whether the favorite toggle lands right after its row.
- **200% font scale:** fixed heights and the sp/dp fixes.
- **Actual announcements:** TalkBack wording, live-region and error timing, and Toast announcements ("Account created", "Order cancelled").

All of these need checking on a device with TalkBack and Accessibility Scanner. Static review does not replace testing with TalkBack and, ideally, with people with disabilities.

Files reviewed (all under `sample-app/app/src/main/`):
- `java/dev/a11ydoctor/sample/compose/ProductListScreen.kt`
- `java/dev/a11ydoctor/sample/compose/SignUpScreen.kt`
- `java/dev/a11ydoctor/sample/views/OrdersActivity.kt`
- `java/dev/a11ydoctor/sample/views/LoginActivity.kt`
- `res/layout/activity_login.xml`
- `res/layout/activity_orders.xml`
- `res/layout/item_order.xml`
- `java/dev/a11ydoctor/sample/MainActivity.kt` (no issues)

---

The auditor couldn't open the skill's reference files (`apis.md`, `sources.md`, `patterns/*.md`), so it worked from the source code alone. I can check its fixes against those files before applying them.

**Which findings should I fix first?** I'd start with the 7 Critical ones (#1–7), since they block deleting, cancelling, signing up and logging in. Or you can pick by screen: Products, Sign-up, Login or Orders.
