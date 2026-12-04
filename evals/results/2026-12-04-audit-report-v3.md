## Accessibility audit: `sample-app/app/src/main` (Compose + Views)

The pattern files and `sources.md` were read, so every finding below is based on a curated pattern. All locations are relative to `sample-app/app/src/main/`. Compose files are in `java/dev/a11yexpert/sample/compose/` and Views code is in `java/dev/a11yexpert/sample/views/`. `MainActivity.kt` (the entry menu) has no problems. The TalkBack wording below is approximate. It changes with TalkBack version, language and settings.

**Totals:** 9 Critical, 23 Major, 4 Minor. All the fixes below use new string resources (names like `R.string.action_delete`) that you will need to add.

| # | Severity | Location | Issue | Pattern / WCAG |
|---|---|---|---|---|
| 1 | Critical | ProductListScreen.kt:76-82 | Search icon is clickable but has no label | icon-button / 1.1.1, 4.1.2 |
| 2 | Critical | ProductListScreen.kt:87-114 | Delete works only by swiping | list-item-card / 2.5.1 |
| 3 | Critical | SignUpScreen.kt:82-95 | Terms checkbox has no name, role or state, and is 20dp | custom-toggle / 4.1.2, 2.5.8 |
| 4 | Critical | SignUpScreen.kt:78-80, 103-109 | Errors are generic and silent; submit fails with no message if terms are not accepted | text-field-error / 3.3.1, 4.1.3 |
| 5 | Critical | ShopScreen.kt:147-180 | Bottom navigation: 4 icon-only items with no labels; badge reads as just "3" | tabs-navigation / 1.1.1, 4.1.2 |
| 6 | Critical | res/layout/activity_orders.xml:16-20 | Back `ImageView` has no label and a 24dp target | icon-button / 1.1.1, 2.5.8 |
| 7 | Critical | res/layout/item_order.xml:43-48 | "More" `ImageView` has no label and a 24dp target | icon-button / 1.1.1, 2.5.8 |
| 8 | Critical | OrdersActivity.kt:37-50 | Cancel order works only by swiping (`ItemTouchHelper`) | list-item-card / 2.5.1 |
| 9 | Critical | res/layout/activity_login.xml:42-48 | Show/hide password `ImageView` has no label, no state, 24dp | icon-button / 1.1.1, 4.1.2 |
| 10 | Major | ProductListScreen.kt:151-158 | Favorite: label "Favorite button" repeats the role; no state, no role, 24dp | icon-button / 4.1.2, 2.5.8 |
| 11 | Major | ProductListScreen.kt:128-149, 104 | Product row not grouped; image labeled "image"; swipe background has a "delete" label | list-item-card / 1.3.1, 1.1.1 |
| 12 | Major | ProductListScreen.kt:63-69 | Back: label "back arrow icon", no role, 24dp | icon-button / 2.4.6, 2.5.8 |
| 13 | Major | SignUpScreen.kt:47-51 | Back: label "Back button" repeats the role, no role, 24dp | icon-button / 4.1.2, 2.5.8 |
| 14 | Major | SignUpScreen.kt:54-76 | Placeholder used as label; visible label not linked; "*" for required; validates on every keystroke | text-field-error / 1.3.1, 3.3.2 |
| 15 | Major | SignUpScreen.kt:97-113 | "Sign up" is a clickable `Box` with no Button role and a fixed 48dp height | icon-button, custom-toggle / 4.1.2, 1.4.4 |
| 16 | Major | ShopScreen.kt:87-93 | "Filters" text action: no role, target smaller than 48dp | icon-button / 4.1.2, 2.5.8 |
| 17 | Major | ShopScreen.kt:96-120 | Custom tabs: no Tab role, selection shown only by bold text and underline | tabs-navigation / 4.1.2 |
| 18 | Major | ShopScreen.kt:127-141 | Spinner has no label; "N results" is not announced | loading-status / 4.1.3 |
| 19 | Major | ShopScreen.kt:71-76, 183-192 | "Search saved" banner is not announced and disappears after 2s | loading-status / 4.1.3, 2.2.1 |
| 20 | Major | ShopScreen.kt:194-250 | Custom filter sheet: background still reachable, scrim is unlabeled, no pane title, no back handling | bottom-sheet-dialog / 2.4.3 |
| 21 | Major | ShopScreen.kt:216-219 | "Only in stock" switch has no name; label is a separate focus stop | custom-toggle / 4.1.2 |
| 22 | Major | ShopScreen.kt:222-238 | Sort options: selection shown only by an unlabeled check icon; no group | custom-toggle / 4.1.2, 1.3.1 |
| 23 | Major | item_order.xml:2-41, OrdersActivity.kt:73-75 | Order row not grouped; only the title text is clickable | list-item-card / 1.3.1 |
| 24 | Major | item_order.xml:10-14, OrdersActivity.kt:71 | Delivery status shown only as a colored dot | list-item-card / 1.1.1 |
| 25 | Major | activity_orders.xml:27; item_order.xml:4, 27, 34, 41 | `textSize` in `dp`; row has a fixed 72dp height | headings-structure (no curated pattern for font scaling) / 1.4.4 |
| 26 | Major | activity_login.xml:16-40 | `contentDescription` on `EditText`; label not linked; hints used as labels | text-field-error / 1.3.1, 3.3.2 |
| 27 | Major | LoginActivity.kt:40-42, activity_login.xml:51-58 | Error says only "Error"; uses deprecated `announceForAccessibility` | text-field-error, loading-status / 3.3.1 |
| 28 | Major | activity_login.xml:60-68 | "Forgot password?" `TextView` acts as a button: no role, small target | icon-button / 4.1.2, 2.5.8 |
| 29 | Major | activity_settings.xml:32-95 | Switches have no name; each setting takes 3 focus stops | custom-toggle / 4.1.2, 1.3.1 |
| 30 | Major | item_theme_option.xml, SettingsActivity.kt:28-60 | Theme picker: no role, no selected state (only check icon visibility) | custom-toggle / 4.1.2 |
| 31 | Major | activity_settings.xml:140-191, SettingsActivity.kt:39-46 | Custom confirm dialog: not announced, background still reachable, no back handling | bottom-sheet-dialog / 2.4.3 |
| 32 | Major | activity_settings.xml:118-138, SettingsActivity.kt:47-52 | Progress has no label; "Cache cleared" banner not announced, 2s timeout | loading-status / 4.1.3, 2.2.1 |
| 33 | Minor | multiple (see #33) | Screen and section titles are not headings | headings-structure / 1.3.1, 2.4.6 |
| 34 | Minor | AndroidManifest.xml:19-22, ComposeDemoActivity.kt:20-28 | Every screen is announced as the app name | headings-structure / 2.4.2 |
| 35 | Minor | SettingsActivity.kt:24-26 | "On"/"Off" toast repeats the switch's own state announcement | loading-status (double announcements) |
| 36 | Minor | all screens | User-facing strings hardcoded (Compose, XML, `contentDescription`, toasts) | SKILL principles: Localize |

---

### 1. Search icon has no label  (Critical)
**File:** ProductListScreen.kt:76-82
**TalkBack now:** "Unlabelled, double-tap to activate" (no name, no role). The target is 24dp.
**Fix:**
```kotlin
IconButton(onClick = { /* open search */ }) {
    Icon(painterResource(R.drawable.ic_search), contentDescription = stringResource(R.string.action_search))
}
```
**TalkBack after:** "Search, button, double-tap to activate"

### 2. Delete product works only by swiping  (Critical)
**File:** ProductListScreen.kt:87-114 (the removal happens only in `LaunchedEffect` at 88-92)
**TalkBack now:** No delete option. In TalkBack, swipes move focus, so they cannot reach `SwipeToDismissBox`.
**Fix:** Add `onDelete` to `ProductRow` and expose delete (and favorite) as custom actions on the grouped row. This also fixes #10 and #11.
```kotlin
// call site
ProductRow(..., onDelete = { products.remove(product) })

// ProductRow
val favoriteLabel = stringResource(if (isFavorite) R.string.action_remove_favorite else R.string.action_add_favorite)
val deleteLabel = stringResource(R.string.action_delete)
Row(
    modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.surface)
        .clickable(onClickLabel = stringResource(R.string.action_open_details), onClick = onOpen) // merges children
        .semantics {
            customActions = listOf(
                CustomAccessibilityAction(favoriteLabel) { onFavorite(); true },
                CustomAccessibilityAction(deleteLabel) { onDelete(); true },
            )
        }
        .padding(16.dp),
    ...
) {
    Image(painterResource(R.drawable.ic_bag), contentDescription = null, modifier = Modifier.size(40.dp))
    Column(Modifier.weight(1f)) { /* title, subtitle - clickable removed */ }
    Text(product.price, fontSize = 16.sp)
    IconToggleButton(
        checked = isFavorite,
        onCheckedChange = { onFavorite() },
        modifier = Modifier.clearAndSetSemantics { } // reached through the custom action
    ) { Icon(/* same painter/tint */, contentDescription = null) }
}
```
**TalkBack after:** "Coffee beans, Arabica, 1 kg, $24, double-tap to open details, actions available"
**Pitfall:** The swipe still works for touch users. That is intended. Keep both paths calling the same removal code.

### 3. Custom "I agree" checkbox  (Critical)
**File:** SignUpScreen.kt:82-95
**TalkBack now:** "Double-tap to activate" on a 20dp box, then the text "I agree to the Terms of Service" as a separate stop. The checked state is never announced, and sign-up depends on it.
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
**TalkBack after:** "Not checked, I agree to the Terms of Service, checkbox, double-tap to toggle"

### 4. Sign-up errors are generic, not announced, or missing  (Critical)
**File:** SignUpScreen.kt:78-80 (shows "Invalid input" with no link to a field and no live region), 106 (if `agreed` is false, nothing happens at all)
**TalkBack now:** The user activates "Sign up" and hears nothing. If they find the error, it only says "Invalid input".
**Fix:** Give each field its own error (see #14 for the field code). Add an error for the terms checkbox. Remove the generic `Text`.
```kotlin
var termsError by remember { mutableStateOf(false) }
// in submit:
termsError = !agreed
// below the checkbox row:
if (termsError) {
    Text(
        stringResource(R.string.error_terms_required),
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
    )
}
```
Optional: after a failed submit, move focus to the first invalid field with `FocusRequester.requestFocus()`.
**TalkBack after:** "Enter an email like name@example.com" / "Accept the Terms of Service to continue"

### 5. Bottom navigation has no labels; badge has no meaning  (Critical)
**File:** ShopScreen.kt:153-179 (`contentDescription = null` at 163, badge at 167-177)
**TalkBack now:** "Double-tap to activate" ×4, plus "3". The user can't tell destination, role or which item is selected. Also, the fixed 16dp badge with `10.sp` text will clip at large font sizes.
**Fix:**
```kotlin
NavigationBar {
    navItems.forEachIndexed { index, item ->        // item: iconRes + labelRes
        NavigationBarItem(
            selected = index == selectedNav,
            onClick = { selectedNav = index },
            icon = {
                BadgedBox(badge = {
                    if (item.count > 0) {
                        val badgeText = pluralStringResource(R.plurals.favorites_count, item.count, item.count)
                        Badge(Modifier.semantics { contentDescription = badgeText }) { Text(item.count.toString()) }
                    }
                }) { Icon(painterResource(item.iconRes), contentDescription = null) }
            },
            label = { Text(stringResource(item.labelRes)) }
        )
    }
}
```
The plural should say what the number actually means, for example "3 saved items".
**TalkBack after:** "Selected, Favorites, 3 saved items, tab, 3 of 4" (order varies)

### 6. Orders: back button has no label  (Critical)
**File:** res/layout/activity_orders.xml:16-20
**TalkBack now:** "Unlabelled, button" or similar, on a 24dp target.
**Fix:**
```xml
<ImageButton
    android:id="@+id/back"
    android:layout_width="48dp"
    android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:contentDescription="@string/action_back"
    android:src="@drawable/ic_arrow_back" />
```
**TalkBack after:** "Back, button"

### 7. Orders: "more" button has no label  (Critical)
**File:** res/layout/item_order.xml:43-48, OrdersActivity.kt:76-78
**TalkBack now:** "Unlabelled, button" in every row, 24dp target.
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
more.contentDescription = context.getString(R.string.action_more_options_for, order.title) // "More options for Order #1042"
```
**TalkBack after:** "More options for Order #1042, button"

### 8. Cancel order works only by swiping  (Critical)
**File:** OrdersActivity.kt:37-50
**TalkBack now:** No way to cancel an order.
**Fix:** Pass an `onCancel(position)` lambda into `OrdersAdapter` and use the same lambda in `onSwiped`. In `onBindViewHolder`, add an accessibility action to the row and remove it on rebind:
```kotlin
class Holder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root) {
    val actionIds = mutableListOf<Int>()
}

// onBindViewHolder
holder.actionIds.forEach { ViewCompat.removeAccessibilityAction(root, it) }
holder.actionIds.clear()
holder.actionIds += ViewCompat.addAccessibilityAction(
    root, context.getString(R.string.action_cancel_order)
) { _, _ -> onCancel(holder.bindingAdapterPosition); true }
```
**TalkBack after:** "Order #1042, …, actions available". "Cancel order" appears in the actions menu.
**Pitfall:** Views are recycled. Without the remove step, an old row's actions stay attached.

### 9. Show/hide password icon has no label and no state  (Critical)
**File:** res/layout/activity_login.xml:42-48, LoginActivity.kt:19-27
**TalkBack now:** "Unlabelled" (it may not even be focusable). 24dp target, and the shown/hidden state is never announced.
**Fix:** Replace the `FrameLayout` + `ImageView` with `TextInputLayout`'s built-in toggle (see #26 for the full field), and delete the toggle code at LoginActivity.kt:19-27:
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/passwordLayout"
    android:hint="@string/label_password"
    app:endIconMode="password_toggle"
    app:errorEnabled="true" ...>
```
**TalkBack after:** roughly "Show password, button". Check the exact wording and state on your Material version.

### 10. Favorite: label repeats the role; no state  (Major)
**File:** ProductListScreen.kt:151-158
**TalkBack now:** "Favorite button, double-tap to activate". The on/off state is not announced, there is no role, and the target is 24dp.
**Fix:** Covered by #2 (`IconToggleButton`, reached through the "Add to favorites" / "Remove from favorites" action). If you keep it as its own focus stop instead, drop the `clearAndSetSemantics` and use `contentDescription = stringResource(R.string.action_favorite_item, product.title)` with no "button" in the text.
**TalkBack after:** Actions menu shows "Add to favorites" or "Remove from favorites".

### 11. Product row not grouped; vague image label  (Major)
**File:** ProductListScreen.kt:128-149 (`"image"` at 138), background `"delete"` icon at 104
**TalkBack now:** "image" → "Coffee beans, Arabica, 1 kg, double-tap to activate" → "$24" → "Favorite button". That is 4 stops per row, and the price is separated from its product. The swipe background's "delete" icon may also get focus with no action behind it.
**Fix:** Row fix as in #2 (image `contentDescription = null`, `clickable` on the `Row`). On line 104, set `contentDescription = null`.
**TalkBack after:** One stop per product (see #2).

### 12. Products back icon: describes the picture, too small  (Major)
**File:** ProductListScreen.kt:63-69
**TalkBack now:** "back arrow icon, double-tap to activate"
**Fix:**
```kotlin
IconButton(onClick = onBack) {
    Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.action_back))
}
```
**TalkBack after:** "Back, button"

### 13. Sign-up back icon: label repeats the role  (Major)
**File:** SignUpScreen.kt:47-51
**TalkBack now:** "Back button, double-tap to activate" (the target is about 24dp)
**Fix:** Same `IconButton` as #12.
**TalkBack after:** "Back, button"

### 14. Sign-up fields: placeholder used as label  (Major)
**File:** SignUpScreen.kt:54-76 (separate labels at 54 and 64, placeholders at 58 and 71, validation on every keystroke at 69)
**TalkBack now:** "Edit box, name@example.com". Once the user types, the name is gone. "Password *" is read separately and never says "required". The password error turns on while the user is still typing.
**Fix:** Delete the `Text("Email")` and `Text("Password *")` above the fields.
```kotlin
val emailErrorText = stringResource(R.string.error_email_invalid)
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    label = { Text(stringResource(R.string.label_email)) },
    placeholder = { Text(stringResource(R.string.email_example)) },
    isError = emailError,
    supportingText = {
        if (emailError) Text(emailErrorText, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
    },
    singleLine = true,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
    modifier = Modifier.fillMaxWidth().semantics { if (emailError) error(emailErrorText) }
)
// Password: label = "Password (required)", supportingText = "At least 8 characters" (or the error),
// onValueChange = { password = it }   // validate on submit, not per keystroke
```
**TalkBack after:** "Email, edit box". After a failed submit: "Enter an email like name@example.com". On re-focus, the error is read with the field (format varies).

### 15. "Sign up" is not a button  (Major)
**File:** SignUpScreen.kt:97-113 (fixed `.height(48.dp)` at 101)
**TalkBack now:** "Sign up, double-tap to activate" (no Button role). At 200% font size the label can be clipped.
**Fix:**
```kotlin
Button(onClick = { /* same validation */ }, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
    Text(stringResource(R.string.action_sign_up))
}
```
**TalkBack after:** "Sign up, button"

### 16. "Filters" text action  (Major)
**File:** ShopScreen.kt:87-93
**TalkBack now:** "Filters, double-tap to activate". No role, and the target is the text height plus 16dp, which is likely under 48dp.
**Fix:** `TextButton(onClick = { showFilters = true }) { Text(stringResource(R.string.action_filters)) }`
**TalkBack after:** "Filters, button"

### 17. Custom tabs: no role, selection only visual  (Major)
**File:** ShopScreen.kt:96-120
**TalkBack now:** "Coffee, double-tap to activate". The user doesn't know these are tabs or which one is active.
**Fix:**
```kotlin
PrimaryTabRow(selectedTabIndex = selectedTab) {   // TabRow on older Material3 versions
    tabs.forEachIndexed { index, titleRes ->
        Tab(
            selected = index == selectedTab,
            onClick = { selectedTab = index; reload() },
            text = { Text(stringResource(titleRes)) }
        )
    }
}
```
**TalkBack after:** "Selected, Coffee, tab, 2 of 3"

### 18. Loading and result count not announced  (Major)
**File:** ShopScreen.kt:127-141
**TalkBack now:** Silence while loading and silence when results arrive. The spinner has no name. "6 results" is created again after loading, so it is never announced.
**Fix:** Keep one status text that is always composed (outside the `if (loading)`) and make it a live region:
```kotlin
val status = if (loading) stringResource(R.string.loading_results)
             else pluralStringResource(R.plurals.search_results, results.size, results.size)
Text(status, Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite })
// spinner:
CircularProgressIndicator(Modifier.align(Alignment.Center).semantics { contentDescription = loadingLabel })
```
**TalkBack after:** "Loading results" … "3 results", and focus does not move.

### 19. "Search saved" banner  (Major)
**File:** ShopScreen.kt:71-76, 183-192
**TalkBack now:** Never announced. It disappears after a fixed 2s.
**Fix:** Replace with a snackbar. It is announced and its timing follows the user's accessibility timeout setting.
```kotlin
val snackbarHostState = remember { SnackbarHostState() }
TextButton(onClick = { scope.launch { snackbarHostState.showSnackbar(savedMessage) } }) { ... }
SnackbarHost(snackbarHostState, Modifier.align(Alignment.BottomCenter))
// remove savedBanner, its LaunchedEffect, and the AnimatedVisibility
```
**TalkBack after:** "Search saved"

### 20. Filter sheet is a custom overlay  (Major)
**File:** ShopScreen.kt:194-250 (scrim at 195-200, drag handle at 208-213)
**TalkBack now:** Opening the sheet is silent. Swiping moves into the tabs and results behind it. The full-screen scrim is an unlabeled "double-tap to activate". There is no close button and Back does not close it.
**Fix:**
```kotlin
if (showFilters) {
    ModalBottomSheet(onDismissRequest = { showFilters = false }) {  // may need @OptIn(ExperimentalMaterial3Api::class)
        Text(stringResource(R.string.filters_title), fontSize = 20.sp, modifier = Modifier.semantics { heading() })
        // switch row (#21), sort group (#22), Apply button
    }
}
// delete the scrim Box and the handcrafted handle
```
**TalkBack after:** "Filters" when it opens, focus moves inside the sheet and stays there, and Back closes it.

### 21. "Only in stock" switch has no name  (Major)
**File:** ShopScreen.kt:216-219
**TalkBack now:** "Only in stock" → swipe → "Off, switch" (no name)
**Fix:**
```kotlin
Row(
    Modifier.fillMaxWidth()
        .toggleable(value = inStockOnly, role = Role.Switch, onValueChange = { inStockOnly = it })
        .heightIn(min = 48.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Text(stringResource(R.string.filter_in_stock), Modifier.weight(1f))
    Switch(checked = inStockOnly, onCheckedChange = null)
}
```
**TalkBack after:** "Only in stock, switch, off"

### 22. Sort options: selection not exposed  (Major)
**File:** ShopScreen.kt:222-238 (check icon `null` at 232)
**TalkBack now:** "Popular, double-tap to activate" for every option, with no way to tell which one is selected.
**Fix:**
```kotlin
Column(Modifier.selectableGroup()) {
    sortOptions.forEach { option ->
        Row(
            Modifier.fillMaxWidth()
                .selectable(selected = option == sort, role = Role.RadioButton, onClick = { sort = option })
                .heightIn(min = 48.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(selected = option == sort, onClick = null) // or keep the check visual, null description
            Text(option, Modifier.padding(start = 8.dp))
        }
    }
}
```
**TalkBack after:** "Selected, Popular, radio button, 1 of 3"

### 23. Order row not grouped  (Major)
**File:** item_order.xml:2-41, OrdersActivity.kt:73-75
**TalkBack now:** "Order #1042, double-tap to activate" → "12 Nov 2026" → "$59" → "Unlabelled, button"
**Fix:**
```xml
<LinearLayout ... android:background="?attr/selectableItemBackground"
    android:clickable="true" android:focusable="true">
```
```kotlin
root.setOnClickListener { /* open order */ }        // instead of title.setOnClickListener
ViewCompat.replaceAccessibilityAction(root, AccessibilityActionCompat.ACTION_CLICK,
    context.getString(R.string.action_open_details), null)
```
**TalkBack after:** "Order #1042, Delivered, 12 Nov 2026, $59, double-tap to open details" → "More options for Order #1042, button"

### 24. Delivery status only as a colored dot  (Major)
**File:** item_order.xml:10-14, OrdersActivity.kt:71
**TalkBack now:** Nothing. The status is not available to TalkBack users.
**Fix:**
```kotlin
status.contentDescription = context.getString(
    if (order.delivered) R.string.order_status_delivered else R.string.order_status_in_progress)
```
A visible status text is even better, because it helps every user.
**TalkBack after:** "…, Delivered, …" is read inside the grouped row.

### 25. Text sizes in dp; fixed row height  (Major)
**File:** activity_orders.xml:27; item_order.xml:27, 34, 41 (`textSize="…dp"`); item_order.xml:4 (`layout_height="72dp"`)
**Problem:** Text sized in dp ignores the user's font size setting. Once you switch to sp, the fixed 72dp row will clip the larger text.
**Fix:** `android:textSize="16sp"` / `"12sp"` / `"22sp"`. On the row, use `android:layout_height="wrap_content"` and `android:minHeight="72dp"`.
**Note:** No curated pattern covers font scaling yet. This fix follows the skill's scope and WCAG 1.4.4 Resize Text.

### 26. Login fields: `contentDescription` on `EditText`, labels not linked  (Major)
**File:** activity_login.xml:16-27 (`contentDescription="phone input"` at 25, label `TextView` at 16-19 not linked), 34-40 (hint is the only label)
**TalkBack now:** "phone input, edit box". The `contentDescription` can hide the typed number. The visible "Phone number" text is not linked to the field.
**Fix:** Delete the `TextView` at 16-19, and wrap both fields (password as in #9):
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/phoneLayout"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/label_phone"
    app:placeholderText="@string/phone_example"
    app:errorEnabled="true">
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/phone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:autofillHints="phone"
        android:inputType="phone" />
</com.google.android.material.textfield.TextInputLayout>
```
**TalkBack after:** "Phone number, edit box"

### 27. Login error: "Error" plus a deprecated announcement  (Major)
**File:** LoginActivity.kt:40-42, activity_login.xml:51-58
**TalkBack now:** "Error". The user isn't told which field is wrong or why. `announceForAccessibility` is deprecated as of API 36.
**Fix:** Remove the `error` `TextView` and the `announceForAccessibility` call.
```kotlin
binding.phoneLayout.error = if (phoneOk) null else getString(R.string.error_phone_short)
binding.passwordLayout.error = if (passwordOk) null else getString(R.string.error_password_short)
```
**TalkBack after:** "Enter at least 9 digits". On re-focus: "Phone number, edit box, error: …" (varies).

### 28. "Forgot password?" is a clickable `TextView`  (Major)
**File:** activity_login.xml:60-68
**TalkBack now:** "Forgot password?, double-tap to activate". No role, and the 12sp text with `wrap_content` gives a target well under 48dp.
**Fix:**
```xml
<com.google.android.material.button.MaterialButton
    android:id="@+id/forgot"
    style="@style/Widget.Material3.Button.TextButton"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="end"
    android:text="@string/action_forgot_password" />
```
**TalkBack after:** "Forgot password?, button"

### 29. Settings switches have no name  (Major)
**File:** activity_settings.xml:32-63, 65-95
**TalkBack now:** "Order updates" → "Shipping and delivery status" → "On, switch" (no name). That is three stops per setting.
**Fix:** Following the pattern, make the row the control:
```xml
<LinearLayout android:id="@+id/rowOrders" ... android:background="?attr/selectableItemBackground"
    android:clickable="true" android:focusable="true">
    ...
    <androidx.appcompat.widget.SwitchCompat android:id="@+id/switchOrders"
        android:clickable="false" android:focusable="false" android:importantForAccessibility="no" ... />
```
```kotlin
binding.rowOrders.setOnClickListener { binding.switchOrders.toggle() }
ViewCompat.setAccessibilityDelegate(binding.rowOrders, object : AccessibilityDelegateCompat() {
    override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(host, info)
        info.className = SwitchCompat::class.java.name
        info.isCheckable = true
        info.isChecked = binding.switchOrders.isChecked
    }
})
```
Do the same for `switchPromo`.
**TalkBack after:** "Order updates, Shipping and delivery status, switch, on"

### 30. Theme picker has no role and no state  (Major)
**File:** item_theme_option.xml:9-21, SettingsActivity.kt:28-37, 56-60
**TalkBack now:** "Dark, double-tap to activate". The check is shown only by `INVISIBLE`/`VISIBLE`, so the selected theme is never announced.
**Fix:** Change `themeOptions` (activity_settings.xml:105-109) to a `RadioGroup` and build radio buttons instead of inflating `item_theme_option`:
```kotlin
themes.forEachIndexed { index, name ->
    binding.themeOptions.addView(MaterialRadioButton(this).apply {
        id = View.generateViewId()
        text = name
        minHeight = (48 * resources.displayMetrics.density).toInt()
        isChecked = index == selectedTheme
        setOnClickListener { selectedTheme = index }
    })
}
```
**TalkBack after:** "Selected, System default, radio button, 1 of 3"

### 31. Custom "Clear cache?" dialog  (Major)
**File:** activity_settings.xml:140-191, SettingsActivity.kt:39-46
**TalkBack now:** Silence when the dialog opens. Focus stays on "Clear cache", and the ScrollView behind is still reachable. The clickable scrim is a focus stop. Back does not close it.
**Fix:** Delete `confirmOverlay` and use a real dialog:
```kotlin
MaterialAlertDialogBuilder(this)
    .setTitle(R.string.clear_cache_title)
    .setMessage(R.string.clear_cache_message)
    .setPositiveButton(R.string.action_clear) { _, _ -> clearCache() }
    .setNegativeButton(R.string.action_cancel, null)
    .show()
```
**TalkBack after:** "Clear cache?, Downloaded images will be removed." Focus is inside the dialog, and Back closes it.

### 32. Cache progress and result not announced  (Major)
**File:** activity_settings.xml:118-123 (ProgressBar), 127-138 (banner); SettingsActivity.kt:47-52
**TalkBack now:** Silence. The "Cache cleared" banner disappears after 2s.
**Fix:**
```xml
<ProgressBar android:id="@+id/progress" android:contentDescription="@string/clearing_cache" ... />
```
```kotlin
// replace the banner view
Snackbar.make(binding.root, R.string.cache_cleared, Snackbar.LENGTH_SHORT).show()
```
**TalkBack after:** "Cache cleared"

### 33. Missing headings  (Minor)
**Files:** ProductListScreen.kt:70 "Products"; SignUpScreen.kt:52 "Create account"; ShopScreen.kt:86 "Shop", 214 "Filters", 221 "Sort by"; activity_orders.xml:22-27; activity_login.xml:9-14; activity_settings.xml:18-23, 25-30, 97-103
**Fix:** Compose: `Modifier.semantics { heading() }`. XML: `android:accessibilityHeading="true"` (API 28+) or `ViewCompat.setAccessibilityHeading(view, true)`.
**TalkBack after:** "Notifications, heading". Heading navigation now works.

### 34. Screens are not titled  (Minor)
**File:** AndroidManifest.xml:19-22 (no `android:label`); ComposeDemoActivity.kt:20-28 (one activity hosts three screens)
**TalkBack now:** Every screen opens as "a11y-expert sample".
**Fix:** Add `android:label="@string/title_orders"` (and the same for the other activities). In `ComposeDemoActivity`, call `title = getString(...)` for each `screen`. Avoid also adding a `paneTitle`, or the screen will be announced twice.

### 35. Toast repeats the switch state  (Minor)
**File:** SettingsActivity.kt:24-26
**TalkBack now:** "On, switch" then "On" again from the toast.
**Fix:** Remove the toast.

### 36. Hardcoded user-facing strings  (Minor)
**Files:** all Compose screens (labels, `contentDescription`, toasts, `tabs`/`sortOptions` at ShopScreen.kt:46-47), all three Views layouts (`android:text`, `hint`, `contentDescription`), LoginActivity.kt:30, 38, 40, OrdersActivity.kt:48, 74, 77, SettingsActivity.kt:15, 25.
**Fix:** Move them to `res/values/strings.xml`, and use `plurals` for counts. The fixes above already reference string resources.

---

### Not checked automatically
Real traversal order, behavior at 200% font scale, and TalkBack announcements must be verified on a device. Static review does not replace testing with TalkBack and with users.

On a device, check in particular:
- Whether the M3 `isError` + `semantics { error() }` on the sign-up fields reads the specific message on your Compose version.
- Whether the settings rows with a custom delegate (#29) announce the new state right after a double-tap.
- Whether `SwipeToDismissBox`'s background icon is reachable before the fix.
- The `TextInputLayout` password toggle wording.
- That focus stays inside `ModalBottomSheet` and the dialog, and returns to the trigger when they close.

To catch regressions:
- Run Accessibility Scanner on each screen.
- Enable `AccessibilityChecks.enable()` in the Espresso tests for the Views screens.
- Add Compose semantics tests, e.g. `assertIsSelected()` for tabs and sort options and a `CustomActions` key check on product rows.

**References:**
- Compose semantics: https://developer.android.com/develop/ui/compose/accessibility/semantics
- Merging and clearing: https://developer.android.com/develop/ui/compose/accessibility/merging-clearing
- Views: https://developer.android.com/guide/topics/ui/accessibility/apps
- Testing: https://developer.android.com/guide/topics/ui/accessibility/testing
- WCAG 2.2: https://www.w3.org/TR/WCAG22/

**Files reviewed** (all under `sample-app/app/src/main/`):
- `java/dev/a11yexpert/sample/MainActivity.kt`
- `java/dev/a11yexpert/sample/compose/ProductListScreen.kt`
- `java/dev/a11yexpert/sample/compose/SignUpScreen.kt`
- `java/dev/a11yexpert/sample/compose/ShopScreen.kt`
- `java/dev/a11yexpert/sample/compose/ComposeDemoActivity.kt`
- `java/dev/a11yexpert/sample/views/OrdersActivity.kt`
- `java/dev/a11yexpert/sample/views/LoginActivity.kt`
- `java/dev/a11yexpert/sample/views/SettingsActivity.kt`
- `res/layout/activity_orders.xml`
- `res/layout/item_order.xml`
- `res/layout/activity_login.xml`
- `res/layout/activity_settings.xml`
- `res/layout/item_theme_option.xml`
- `res/values/strings.xml`
- `res/values/themes.xml`
- `AndroidManifest.xml`

---

**Which findings should I fix first?** Here are some ways to group them:
- **All 9 Critical findings (#1–#9).** These include the controls with no label and the actions that only work by swiping.
- **One screen at a time.** For example, Products (#1, #2, #10–#12) or Login (#9, #26–#28).
- **Compose only or Views only.**
- **Particular finding numbers** that you pick.
