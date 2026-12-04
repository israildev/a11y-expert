## Accessibility audit: sample-app/app/src/main (Compose and Views/XML)

Base path for all locations: `sample-app/app/src/main/`

I read every source and layout file. `MainActivity.kt` (the menu) has no problems. It already uses a heading, `Button`s and string resources. I did not edit any files.

| # | Severity | Location | Issue | Pattern / WCAG |
|---|---|---|---|---|
| 1 | Critical | compose/ShopScreen.kt:194-250 | Filters sheet is a hand-made overlay: the screen behind stays reachable, it is never announced, and it has no close button and no Back handling | bottom-sheet-dialog / 2.4.3, 4.1.2 |
| 2 | Critical | res/layout/activity_settings.xml:140-191, views/SettingsActivity.kt:39-46 | "Clear cache?" confirmation is a hand-made overlay: the screen behind stays reachable and it is never announced | bottom-sheet-dialog / 2.4.3 |
| 3 | Critical | compose/ProductListScreen.kt:85-117 | Delete works only by swiping | list-item-card / 2.5.1 |
| 4 | Critical | views/OrdersActivity.kt:37-50 | Cancel order works only by swiping (`ItemTouchHelper`) | list-item-card / 2.5.1 |
| 5 | Critical | compose/ShopScreen.kt:147-180 | Bottom nav items have no labels, no role and no selected state, and the badge reads as a bare "3" | tabs-navigation / 1.1.1, 4.1.2 |
| 6 | Critical | compose/ProductListScreen.kt:76-82 | Search icon has no label and no role, and its target is 24dp | icon-button / 1.1.1, 2.5.8 |
| 7 | Critical | res/layout/activity_orders.xml:16-20, res/layout/item_order.xml:43-48 | Back and "more" `ImageView`s have no labels and 24dp targets | icon-button / 1.1.1, 2.5.8 |
| 8 | Critical | res/layout/activity_login.xml:42-48, views/LoginActivity.kt:19-27 | Show/hide password `ImageView` has no label, role or state, and a 24dp target | icon-button / 1.1.1, 4.1.2 |
| 9 | Critical | res/layout/activity_settings.xml:32-95 | Both switches have no name ("On, switch"), and their labels are separate focus stops | custom-toggle / 4.1.2, 1.3.1 |
| 10 | Critical | compose/SignUpScreen.kt:82-95 | Terms checkbox is a 20dp box with no role, state or label | custom-toggle / 4.1.2, 2.5.8 |
| 11 | Critical | compose/SignUpScreen.kt:78-80, 97-113 | Errors are generic, never announced and not tied to a field. Submitting without agreeing to the terms gives no feedback at all | text-field-error / 3.3.1, 4.1.3 |
| 12 | Major | compose/ProductListScreen.kt:128-149 | Product row is not merged, only the title column is clickable, and the image is labeled "image" | list-item-card / 1.3.1, 1.1.1 |
| 13 | Major | compose/ProductListScreen.kt:151-158 | Favorite toggle says "button" in its label, has no checked state, and is 24dp | icon-button / 4.1.2, 2.5.8 |
| 14 | Major | compose/ProductListScreen.kt:63-69, compose/SignUpScreen.kt:47-51 | Back icons describe the picture or repeat the role, have no Button role, and are 24dp | icon-button / 2.4.6, 2.5.8 |
| 15 | Major | compose/SignUpScreen.kt:54-76 | Placeholder used as the label, label text not linked to the field, required shown only by "*" | text-field-error / 1.3.1, 3.3.2 |
| 16 | Major | compose/SignUpScreen.kt:97-113 | "Sign up" is a clickable `Box` with no Button role and a fixed 48dp height | icon-button (custom clickable) / 4.1.2, 1.4.4 |
| 17 | Major | compose/ShopScreen.kt:96-120 | Custom tabs have no Tab role, and the selected tab is shown only by bold text and an underline | tabs-navigation / 4.1.2 |
| 18 | Major | compose/ShopScreen.kt:222-238 | Sort options have no radio role, no group and no selected state (only a checkmark) | custom-toggle / 4.1.2, 1.3.1 |
| 19 | Major | compose/ShopScreen.kt:216-219 | "Only in stock" switch is not merged with its label | custom-toggle / 1.3.1 |
| 20 | Major | compose/ShopScreen.kt:87-93 | "Filters" text is clickable but has no Button role, and the target is probably under 48dp tall | icon-button (custom clickable) / 4.1.2, 2.5.8 |
| 21 | Major | compose/ShopScreen.kt:127-141 | Spinner has no label, and the results count is not announced | loading-status / 4.1.3 |
| 22 | Major | compose/ShopScreen.kt:71-76, 183-192, res/layout/activity_settings.xml:118-138, views/SettingsActivity.kt:45-53 | "Search saved" and "Cache cleared" banners are never announced and hide after 2s; the Settings spinner has no label | loading-status / 4.1.3, 2.2.1 |
| 23 | Major | res/layout/item_order.xml:2-49, views/OrdersActivity.kt:73-75 | Order row is not grouped, and only the title text opens the order | list-item-card / 1.3.1 |
| 24 | Major | res/layout/item_order.xml:10-14, views/OrdersActivity.kt:71 | Delivery status is shown only as a colored dot, with no text | list-item-card / 1.1.1, 1.3.1 |
| 25 | Major | res/layout/activity_login.xml:16-40 | `contentDescription` set on an `EditText`, labels not linked, hints used as labels | text-field-error / 1.3.1, 3.3.2 |
| 26 | Major | res/layout/activity_login.xml:51-58, views/LoginActivity.kt:39-43 | Error just says "Error", uses the deprecated `announceForAccessibility`, and is not tied to a field | text-field-error, loading-status / 3.3.1, 4.1.3 |
| 27 | Major | res/layout/activity_login.xml:60-68 | "Forgot password?" `TextView` is clickable but has no Button role and a small target | icon-button (custom clickable) / 4.1.2, 2.5.8 |
| 28 | Major | res/layout/item_theme_option.xml, views/SettingsActivity.kt:28-37, 56-60 | Theme choice has no radio role, no group and no selected state | custom-toggle / 4.1.2 |
| 29 | Major | res/layout/activity_orders.xml:27, res/layout/item_order.xml:4, 27, 34, 41 | `textSize` in `dp`, and fixed row heights clip text at large font sizes | no pattern; cheat sheet / 1.4.4 |
| 30 | Minor | All demo screens | Screen and section titles are not headings | headings-structure / 1.3.1, 2.4.6 |
| 31 | Minor | AndroidManifest.xml:19-22 | Activities have no labels, so every screen is announced as the app name | headings-structure / 2.4.2 |
| 32 | Minor | views/SettingsActivity.kt:24-26 | "On"/"Off" toast repeats the switch's own state announcement | loading-status / double announcement |
| 33 | Minor | All demo screens | User-facing strings are hard-coded, including labels | a11y-doctor principles (Localize) |

---

### 1. Filters sheet is a hand-made overlay  (Critical)
**File:** compose/ShopScreen.kt:194-250
**TalkBack now:** Opening the sheet is silent and focus stays on "Filters". Swiping moves into the tabs and products behind the scrim. The full-screen scrim is an unlabeled clickable ("Double-tap to activate"). The drag handle is not focusable. There is no close button, and Back closes the activity instead of the sheet.
**Fix:** Use `ModalBottomSheet`, which opens in its own window, with a heading and a close button. In some Material 3 versions it needs `@OptIn(ExperimentalMaterial3Api::class)`.
```kotlin
if (showFilters) {
    ModalBottomSheet(onDismissRequest = { showFilters = false }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.filters_title), style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.weight(1f).semantics { heading() })
            IconButton(onClick = { showFilters = false }) {
                Icon(painterResource(R.drawable.ic_close), contentDescription = stringResource(R.string.action_close))
            }
        }
        // in-stock row, sort group, Apply button (see #18, #19)
    }
}
```
Delete the scrim `Box` (195-200) and the hand-made drag handle (208-213).
**TalkBack after:** Roughly "Filters" when it opens, then focus moves into the sheet. Swiping stays inside the sheet. "Close, button" closes it, and so does Back.

### 2. "Clear cache?" overlay  (Critical)
**File:** res/layout/activity_settings.xml:140-191, views/SettingsActivity.kt:39-46
**TalkBack now:** "Clear cache, button" is activated and nothing is announced. Swiping still reaches the switches and theme rows behind the overlay. Back closes the screen.
**Fix:** Delete the `confirmOverlay` FrameLayout and use a real dialog.
```kotlin
binding.clearCache.setOnClickListener {
    MaterialAlertDialogBuilder(this)
        .setTitle(R.string.clear_cache_title)
        .setMessage(R.string.clear_cache_message)
        .setPositiveButton(R.string.action_clear) { _, _ -> clearCache() }
        .setNegativeButton(android.R.string.cancel, null)
        .show()
}
```
**TalkBack after:** Roughly "Clear cache?, Downloaded images will be removed." Focus stays inside the dialog, and Back closes it.

### 3. Delete works only by swiping (Compose)  (Critical)
**File:** compose/ProductListScreen.kt:93-114
**TalkBack now:** There is no way to delete a product. The delete icon in the background (104) is never reachable.
**Fix:** Add a custom action to the row, next to the click and favorite actions (see #12).
```kotlin
val deleteLabel = stringResource(R.string.action_delete)
// on the row's Modifier:
.semantics {
    customActions = listOf(
        CustomAccessibilityAction(favoriteLabel) { onFavorite(); true },
        CustomAccessibilityAction(deleteLabel) { onDelete(); true },
    )
}
```
Pass `onDelete = { products.remove(product) }` into `ProductRow`. Set the background icon at line 104 to `contentDescription = null`.
**TalkBack after:** Roughly "Coffee beans, Arabica, 1 kg, $24, double-tap to open details, actions available". The actions menu lists "Add to favorites" and "Delete".

### 4. Cancel order works only by swiping (Views)  (Critical)
**File:** views/OrdersActivity.kt:37-50 (adapter: 64-80)
**TalkBack now:** There is no way to cancel an order.
**Fix:** In `onBindViewHolder`, add actions to the row root and remove the old ones first, because views are recycled.
```kotlin
class Holder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root) {
    val actionIds = mutableListOf<Int>()
}
// onBindViewHolder:
holder.actionIds.forEach { ViewCompat.removeAccessibilityAction(root, it) }
holder.actionIds.clear()
holder.actionIds += ViewCompat.addAccessibilityAction(root, context.getString(R.string.action_cancel_order)) { _, _ ->
    onCancel(holder.bindingAdapterPosition); true
}
holder.actionIds += ViewCompat.addAccessibilityAction(root, context.getString(R.string.action_more_options)) { _, _ ->
    onMore(order); true
}
```
**TalkBack after:** Roughly "Order #1042, Delivered, 12 Nov 2026, $59, double-tap to open order, actions available". The actions menu lists "Cancel order" and "More options".

### 5. Bottom navigation  (Critical)
**File:** compose/ShopScreen.kt:147-180
**TalkBack now:** Four times "Double-tap to activate" with no name, no role and no selection. The badge reads "3", or is merged into the unlabeled item.
**Fix:**
```kotlin
NavigationBar {
    navItems.forEachIndexed { index, item ->   // item: iconRes, labelRes, unread
        NavigationBarItem(
            selected = index == selectedNav,
            onClick = { selectedNav = index },
            icon = {
                BadgedBox(badge = {
                    if (item.unread > 0) {
                        val desc = pluralStringResource(R.plurals.favorites_new, item.unread, item.unread)
                        Badge(Modifier.semantics { contentDescription = desc }) { Text("${item.unread}") }
                    }
                }) { Icon(painterResource(item.iconRes), contentDescription = null) }
            },
            label = { Text(stringResource(item.labelRes)) }
        )
    }
}
```
**TalkBack after:** Roughly "Selected, Home, tab, 1 of 4" and "Favorites, 3 new, tab, 3 of 4". Order and wording vary by version.

### 6. Search icon has no label  (Critical)
**File:** compose/ProductListScreen.kt:76-82
**TalkBack now:** "Double-tap to activate" with no name and no role.
**Fix:**
```kotlin
IconButton(onClick = { /* search */ }) {
    Icon(painterResource(R.drawable.ic_search), contentDescription = stringResource(R.string.action_search))
}
```
**TalkBack after:** Roughly "Search, button".

### 7. Back and "more" ImageViews have no labels (Orders)  (Critical)
**File:** res/layout/activity_orders.xml:16-20, res/layout/item_order.xml:43-48
**TalkBack now:** "Unlabelled, button" for back. "More" reads as "Unlabelled, button" in every row.
**Fix:**
```xml
<ImageButton android:id="@+id/back"
    android:layout_width="48dp" android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:contentDescription="@string/action_navigate_up"
    android:src="@drawable/ic_arrow_back" />

<!-- item_order.xml: 48dp touch target; reached through the row's custom action (#4) -->
<ImageButton android:id="@+id/more"
    android:layout_width="48dp" android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:importantForAccessibility="no"
    android:src="@drawable/ic_more_vert" />
```
If you would rather keep "more" as its own focus stop, give it a label with context, for example "More options for Order #1042", and drop `importantForAccessibility="no"`.
**TalkBack after:** Roughly "Navigate up, button". In rows, "More options" appears in the actions menu.

### 8. Show/hide password toggle  (Critical)
**File:** res/layout/activity_login.xml:42-48, views/LoginActivity.kt:19-27
**TalkBack now:** "Unlabelled, button", or not reachable at all. There is no state.
**Fix:** The native option is a `TextInputLayout` with Material's built-in password toggle, which provides a labeled end icon and its state.
```xml
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/passwordLayout"
    android:layout_width="match_parent" android:layout_height="wrap_content"
    android:hint="@string/label_password"
    app:endIconMode="password_toggle">
    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/password"
        android:layout_width="match_parent" android:layout_height="wrap_content"
        android:autofillHints="password"
        android:inputType="textPassword" />
</com.google.android.material.textfield.TextInputLayout>
```
If you must keep a custom view, use a 48dp `ImageButton` with `contentDescription="@string/action_show_password"` and call `ViewCompat.setStateDescription(...)` on each toggle.
**TalkBack after:** Roughly "Show password, button", with the state reflected after toggling. Wording depends on the Material version.

### 9. Settings switches have no name  (Critical)
**File:** res/layout/activity_settings.xml:32-63 and 65-95
**TalkBack now:** "Order updates" → "Shipping and delivery status" → "On, switch". The switch itself has no name.
**Fix:** Make each row the control.
```xml
<LinearLayout android:id="@+id/rowOrders" ...
    android:background="?attr/selectableItemBackground"
    android:clickable="true" android:focusable="true">
    ...
    <androidx.appcompat.widget.SwitchCompat android:id="@+id/switchOrders"
        android:clickable="false" android:focusable="false"
        android:importantForAccessibility="no" ... />
</LinearLayout>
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
Do the same for Promotions.
**TalkBack after:** Roughly "Order updates, Shipping and delivery status, switch, on".

### 10. Terms checkbox  (Critical)
**File:** compose/SignUpScreen.kt:82-95
**TalkBack now:** "Double-tap to activate" (the 20dp box), then "I agree to the Terms of Service" as plain text. No role and no state.
**Fix:**
```kotlin
Row(
    Modifier.fillMaxWidth()
        .toggleable(value = agreed, role = Role.Checkbox, onValueChange = { agreed = it })
        .heightIn(min = 48.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(checked = agreed, onCheckedChange = null)
    Text(stringResource(R.string.terms_agree), Modifier.padding(start = 16.dp))
}
```
**TalkBack after:** Roughly "Not checked, I agree to the Terms of Service, checkbox".

### 11. Sign-up errors are never conveyed  (Critical)
**File:** compose/SignUpScreen.kt:66-80, 103-108
**TalkBack now:** After tapping "Sign up", nothing is announced. The fields expose only a generic error. "Invalid input" does not say which field or what is wrong. If the terms are not accepted, nothing happens at all. The password is also validated on every keystroke (69).
**Fix:** Show a specific error per field, announce it once, and validate on submit.
```kotlin
OutlinedTextField(
    value = email, onValueChange = { email = it },
    label = { Text(stringResource(R.string.label_email)) },
    isError = emailError != null,
    supportingText = { emailError?.let {
        Text(it, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
    } },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
    modifier = Modifier.fillMaxWidth().semantics { emailError?.let { error(it) } }
)
// password: onValueChange = { password = it }  (no validation here)
// supportingText: R.string.password_hint_min_8 ("At least 8 characters, required")
// terms not accepted: show R.string.error_terms_required under the checkbox, as a polite live region
```
Delete the generic "Invalid input" text (78-80). For a long form, also move focus to the first invalid field.
**TalkBack after:** Roughly "Enter an email like name@example.com" after submitting. When the field is focused again: "Email, edit box, error: Enter an email like name@example.com". Check on a device that the specific error text is read.

### 12. Product row is not grouped  (Major)
**File:** compose/ProductListScreen.kt:128-149
**TalkBack now:** "image" → "Coffee beans, Arabica, 1 kg, double-tap to activate" → "$24" → "Favorite button, button". That is four stops per row.
**Fix:**
```kotlin
Row(
    Modifier.fillMaxWidth()
        .clickable(onClickLabel = stringResource(R.string.action_open_details), onClick = onOpen)
        .semantics { customActions = listOf(/* favorite, delete: see #3 */) }
        .background(MaterialTheme.colorScheme.surface)
        .padding(16.dp), ...
) {
    Image(painterResource(R.drawable.ic_bag), contentDescription = null, Modifier.size(40.dp))
    Column(Modifier.weight(1f)) { /* no clickable here */ ... }
```
**TalkBack after:** Roughly "Coffee beans, Arabica, 1 kg, $24, double-tap to open details, actions available".

### 13. Favorite toggle  (Major)
**File:** compose/ProductListScreen.kt:151-158
**TalkBack now:** "Favorite button" (no role and no state). The target is 24dp.
**Fix:** Keep a 48dp touch target, and give TalkBack the custom action from #12.
```kotlin
IconToggleButton(checked = isFavorite, onCheckedChange = { onFavorite() },
    modifier = Modifier.clearAndSetSemantics { }) {
    Icon(painterResource(if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border),
        contentDescription = null, tint = ...)
}
// custom action label: R.string.action_add_favorite / R.string.action_remove_favorite, based on isFavorite
```
**TalkBack after:** The actions menu shows "Add to favorites" or "Remove from favorites".

### 14. Back icons in Compose  (Major)
**File:** compose/ProductListScreen.kt:63-69 ("back arrow icon"), compose/SignUpScreen.kt:47-51 ("Back button")
**TalkBack now:** Roughly "back arrow icon, double-tap to activate" and "Back button, double-tap to activate". There is no role and the target is 24dp.
**Fix:**
```kotlin
IconButton(onClick = onBack) {
    Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.action_navigate_up))
}
```
**TalkBack after:** Roughly "Navigate up, button".

### 15. Sign-up field labels  (Major)
**File:** compose/SignUpScreen.kt:54-76
**TalkBack now:** "Email" (text), then "Edit box, name@example.com". After typing, the field no longer has a name. The required password is marked only by "Password *".
**Fix:** Use `label = { Text(stringResource(R.string.label_email)) }` and `label = { Text(stringResource(R.string.label_password_required)) }` ("Password (required)"). Delete the separate `Text`s at 54 and 64. You can keep `placeholder` only as an example of the format.
**TalkBack after:** Roughly "Email, edit box" and "Password (required), edit box".

### 16. "Sign up" is a clickable Box  (Major)
**File:** compose/SignUpScreen.kt:97-113
**TalkBack now:** Roughly "Sign up, double-tap to activate" with no Button role. `height(48.dp)` clips the text at 200% font size.
**Fix:**
```kotlin
Button(onClick = { /* validate */ }, modifier = Modifier.padding(top = 16.dp).fillMaxWidth()) {
    Text(stringResource(R.string.action_sign_up))
}
```
**TalkBack after:** Roughly "Sign up, button".

### 17. Shop tabs  (Major)
**File:** compose/ShopScreen.kt:96-120
**TalkBack now:** "All, double-tap to activate". There is no tab role, and nothing says which tab is selected.
**Fix:**
```kotlin
TabRow(selectedTabIndex = selectedTab) {
    tabs.forEachIndexed { index, titleRes ->
        Tab(selected = index == selectedTab, onClick = { selectedTab = index; reload() },
            text = { Text(stringResource(titleRes)) })
    }
}
```
**TalkBack after:** Roughly "Selected, All, tab, 1 of 3".

### 18. Sort options  (Major)
**File:** compose/ShopScreen.kt:222-238
**TalkBack now:** "Popular, double-tap to activate". The current choice is shown only by a checkmark with no label.
**Fix:**
```kotlin
Column(Modifier.selectableGroup()) {
    sortOptions.forEach { option ->
        Row(Modifier.fillMaxWidth()
                .selectable(selected = option == sort, role = Role.RadioButton, onClick = { sort = option })
                .heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = option == sort, onClick = null)
            Text(stringResource(option.labelRes), Modifier.padding(start = 16.dp))
        }
    }
}
```
**TalkBack after:** Roughly "Selected, Popular, radio button, 1 of 3".

### 19. "Only in stock" switch  (Major)
**File:** compose/ShopScreen.kt:216-219
**TalkBack now:** "Only in stock" → "Off, switch". That is two stops, and the switch has no name.
**Fix:**
```kotlin
Row(Modifier.fillMaxWidth()
        .toggleable(value = inStockOnly, role = Role.Switch, onValueChange = { inStockOnly = it })
        .heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
    Text(stringResource(R.string.filter_in_stock), Modifier.weight(1f))
    Switch(checked = inStockOnly, onCheckedChange = null)
}
```
**TalkBack after:** Roughly "Only in stock, switch, off".

### 20. "Filters" text as a button  (Major)
**File:** compose/ShopScreen.kt:87-93
**TalkBack now:** Roughly "Filters, double-tap to activate". There is no role, and the target is the text height plus 16dp.
**Fix:** `TextButton(onClick = { showFilters = true }) { Text(stringResource(R.string.action_filters)) }`
**TalkBack after:** Roughly "Filters, button".

### 21. Loading and result count  (Major)
**File:** compose/ShopScreen.kt:127-135
**TalkBack now:** Silence while loading, or "Unlabelled" if the spinner is focused. When results arrive, nothing is announced.
**Fix:**
```kotlin
CircularProgressIndicator(Modifier.align(Alignment.Center).semantics { contentDescription = loadingLabel })
Text(pluralStringResource(R.plurals.search_results, results.size, results.size),
    Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite })
```
**TalkBack after:** Roughly "4 results" once loading finishes, while focus stays where it was.

### 22. Status banners and the Settings spinner  (Major)
**File:** compose/ShopScreen.kt:71-76, 183-192; res/layout/activity_settings.xml:118-138; views/SettingsActivity.kt:45-53
**TalkBack now:** "Search saved" and "Cache cleared" are never announced and disappear after a fixed 2s. The Settings `ProgressBar` has no label.
**Fix (Compose):** Use `SnackbarHost` with `snackbarHostState.showSnackbar(context.getString(R.string.search_saved))` instead of the `AnimatedVisibility` banner and timer.
**Fix (Views):**
```kotlin
Snackbar.make(binding.root, R.string.cache_cleared, Snackbar.LENGTH_SHORT).show()
```
```xml
<ProgressBar android:id="@+id/progress" android:contentDescription="@string/clearing_cache" ... />
```
Delete the custom `banner` TextView.
**TalkBack after:** Roughly "Search saved" and "Cache cleared". The duration follows the user's accessibility timeout setting.

### 23. Order row is not grouped  (Major)
**File:** res/layout/item_order.xml:2-8, views/OrdersActivity.kt:73-75
**TalkBack now:** "Order #1042, double-tap to activate" → "12 Nov 2026" → "$59" → "Unlabelled, button". Only the title text can be tapped.
**Fix:** Add `android:clickable="true"`, `android:focusable="true"` and `android:background="?attr/selectableItemBackground"` to the root. Move the click listener to `root`, and call `ViewCompat.replaceAccessibilityAction(root, AccessibilityActionCompat.ACTION_CLICK, context.getString(R.string.action_open_order), null)`.
**TalkBack after:** Roughly "Order #1042, Delivered, 12 Nov 2026, $59, double-tap to open order".

### 24. Delivery status shown only as a colored dot  (Major)
**File:** res/layout/item_order.xml:10-14, views/OrdersActivity.kt:71
**TalkBack now:** The status is not conveyed at all.
**Fix:** Mark the dot `android:importantForAccessibility="no"` and add a visible status `TextView` (best for everyone). Set its text from `R.string.status_delivered` or `R.string.status_in_progress` when binding. It is then read as part of the grouped row.
**TalkBack after:** Roughly "Order #1043, In progress, 18 Nov 2026, $24".

### 25. Login field labels  (Major)
**File:** res/layout/activity_login.xml:16-40
**TalkBack now:** The phone field reads "phone input" instead of what was typed. The "Phone number" text is not linked to it. The password field's name ("Password") is only a hint.
**Fix:** Delete `contentDescription` (25). Wrap each field in a `TextInputLayout` with `android:hint="@string/label_phone"` on the layout, not on the inner `EditText`. Add `android:autofillHints="phoneNumber"`. Delete the separate label `TextView`. Password: see #8.
**TalkBack after:** Roughly "Phone number, edit box", and the typed value is read when there is one.

### 26. Login error  (Major)
**File:** res/layout/activity_login.xml:51-58, views/LoginActivity.kt:39-43
**TalkBack now:** "Error". It does not say which field failed or why. `announceForAccessibility` is deprecated as of API 36.
**Fix:**
```kotlin
binding.phoneLayout.error = if (phoneOk) null else getString(R.string.error_phone_invalid)
binding.passwordLayout.error = if (passwordOk) null else getString(R.string.error_password_short)
```
Delete the `error` TextView and the `announceForAccessibility` call.
**TalkBack after:** Roughly "Enter a phone number with at least 9 digits". When the field is focused again, the error is included.

### 27. "Forgot password?" text  (Major)
**File:** res/layout/activity_login.xml:60-68
**TalkBack now:** Roughly "Forgot password?, double-tap to activate". There is no Button role, and the 12sp line is under 48dp tall.
**Fix:** Use `<com.google.android.material.button.MaterialButton style="?attr/borderlessButtonStyle" android:minHeight="48dp" android:text="@string/action_forgot_password" />`. Also: a toast is fine for "Reset link sent" because it has no action.
**TalkBack after:** Roughly "Forgot password?, button".

### 28. Theme choice  (Major)
**File:** res/layout/item_theme_option.xml, views/SettingsActivity.kt:28-37, 56-60
**TalkBack now:** "Light, double-tap to activate". Which theme is selected is shown only by a checkmark. There is no group.
**Fix:** Replace `themeOptions` and the item layout with a `RadioGroup` of `MaterialRadioButton`s (`android:minHeight="48dp"`, `android:text="@string/theme_light"`, and so on). Listen with `setOnCheckedChangeListener`.
**TalkBack after:** Roughly "Selected, System default, radio button, 1 of 3".

### 29. Text in dp and fixed heights  (Major)
**File:** res/layout/activity_orders.xml:27; res/layout/item_order.xml:27, 34, 41 (`textSize` in `dp`); item_order.xml:4 (`layout_height="72dp"`); activity_orders.xml:11 (`56dp`); compose/SignUpScreen.kt:101
**Problem:** Text in dp ignores the user's font size setting. Fixed heights clip text when it is scaled up.
**Fix:** `android:textSize="16sp"`, `"12sp"`, `"22sp"`. Use `android:layout_height="wrap_content"` with `android:minHeight="72dp"` (and `56dp` for the toolbar). In Compose, use `heightIn(min = 48.dp)` instead of `height(48.dp)`.

### 30. Missing headings  (Minor)
**Files:** ShopScreen.kt:86, 214, 221; ProductListScreen.kt:70; SignUpScreen.kt:52; activity_orders.xml:22-27; activity_login.xml:9-14; activity_settings.xml:18-30, 97-103
**TalkBack now:** "Notifications" is read as plain text, and heading navigation finds nothing.
**Fix:** In Compose, `Modifier.semantics { heading() }`. In XML, `android:accessibilityHeading="true"`, or `ViewCompat.setAccessibilityHeading(view, true)` if minSdk is below 28.
**TalkBack after:** Roughly "Notifications, heading".

### 31. Screen titles  (Minor)
**File:** AndroidManifest.xml:19-22
**TalkBack now:** Every screen is announced as "a11y-doctor sample". `ComposeDemoActivity` hosts three different screens under one title.
**Fix:** Add `android:label="@string/title_orders"` (and the same for the other activities). In `ComposeDemoActivity`, call `setTitle(...)` for each screen, or set `Modifier.semantics { paneTitle = ... }` on each screen root. Avoid announcing the title twice.

### 32. Redundant "On"/"Off" toast  (Minor)
**File:** views/SettingsActivity.kt:24-26
**TalkBack now:** "On" is announced by the switch and then again by the toast. Remove the toast.

### 33. Hard-coded strings  (Minor)
Every label, error, tab, sort option, toast and `contentDescription` in the demo screens is a literal. Move them to `res/values/strings.xml`, and use plurals for counts and badges.

---

### Not checked automatically
Real traversal order, behavior at 200% font scale, and TalkBack announcements must be verified on a device. Static review does not replace testing with TalkBack and with users. In particular, check that:
- the specific errors in `OutlinedTextField` and `TextInputLayout` are read on your Compose and Material versions
- focus returns to the trigger after the Filters sheet and the dialog close
- the bottom nav badge wording sounds right
- custom actions show up in the TalkBack actions menu

Useful tools: Accessibility Scanner, and Espresso `AccessibilityChecks.enable()` (ATF).

References: https://developer.android.com/develop/ui/compose/accessibility/semantics, https://developer.android.com/develop/ui/compose/accessibility/merging-clearing, https://developer.android.com/guide/topics/ui/accessibility/apps, https://www.w3.org/TR/WCAG22/

---

Which findings should I fix first? You can name them by number, by screen (Shop, Product list, Sign up, Login, Orders, Settings), or say "all Critical" (#1–#11).
