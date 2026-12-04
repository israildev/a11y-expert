---
name: custom-toggle
description: Android accessibility pattern (TalkBack) for checkboxes, switches, radio groups, filter chips, segmented controls and custom toggles: whole-row toggles, roles, checked/selected state, grouping, in Compose and Views.
---

# Pattern: checkbox, switch, radio (incl. custom ones)

Settings rows with a switch, "I agree" checkboxes, filter chips, single-choice lists, segmented controls, and hand-drawn toggles from a design system.

## Problem
A custom toggle is often just a clickable box. TalkBack users don't know what it is (no role), whether it is on (no state), or what it controls (label is a separate text). The box is often smaller than 48dp, and only the box is tappable, not the label.

## TalkBack now (roughly)
- Custom box: "Double-tap to activate". No name, no role, no state.
- Label as a separate stop: "I agree to the Terms of Service" (plain text).
- Settings row: "Wi-Fi" → swipe → "Connect automatically" → swipe → "Switch, off". That is three stops for one setting.
- Radio list without a group: "Not selected, Standard delivery". The user doesn't know how many options exist.

## Correct behavior
- **One focus stop per option**: the label and the control together.
- **Role**: checkbox, switch, or radio button.
- **State**: checked / not checked, on / off, selected / not selected. It updates right after toggling.
- **The whole row is the touch target**, at least 48dp tall.
- Radio options are a **group**, so TalkBack can say "1 of 3" (exact wording varies).

## Fix: Compose

Checkbox with label (the row toggles):

```kotlin
// ❌ Before: 20dp custom box, label is a separate Text
Row {
    Box(Modifier.size(20.dp).border(2.dp, outline).clickable { agreed = !agreed }) { ... }
    Text("I agree to the Terms of Service")
}

// ✅ After
Row(
    modifier = Modifier
        .fillMaxWidth()
        .toggleable(value = agreed, role = Role.Checkbox, onValueChange = { agreed = it })
        .heightIn(min = 48.dp)
        .padding(horizontal = 16.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(checked = agreed, onCheckedChange = null) // null: the row handles clicks and semantics
    Text(stringResource(R.string.terms_agree), Modifier.padding(start = 16.dp))
}
```

Settings switch row: same approach with `role = Role.Switch` and `Switch(checked = ..., onCheckedChange = null)`.

Custom visual (design system toggle that isn't a Material component):

```kotlin
Box(
    modifier = Modifier
        .toggleable(value = isOn, role = Role.Switch, onValueChange = onChange)
        .minimumInteractiveComponentSize()
        .semantics { contentDescription = label } // only if there is no visible text in the merged node
) { MyFancyToggleVisual(isOn) }
```

Radio group:

```kotlin
Column(Modifier.selectableGroup()) {                // groups options for TalkBack
    options.forEach { option ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = option == selected,
                    role = Role.RadioButton,
                    onClick = { onSelect(option) }
                )
                .heightIn(min = 48.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(selected = option == selected, onClick = null)
            Text(option.label, Modifier.padding(start = 16.dp))
        }
    }
}
```

Segmented control or filter chips with single choice: treat as a radio group (`selectableGroup` + `selectable(role = Role.RadioButton)`, or `Role.Tab` if it switches content; see the `a11y-doctor:tabs-navigation` skill). Multi-select chips: `FilterChip` already exposes selected state. For custom chips use `toggleable(role = Role.Checkbox)`.

Custom state wording (when "on/off" is not enough, e.g. "Muted"): `Modifier.semantics { stateDescription = "Muted" }`.

## Fix: Views

Prefer widgets that carry their own text, so label and control are one view:

```xml
<!-- ✅ Label is part of the control; whole width is tappable -->
<com.google.android.material.checkbox.MaterialCheckBox
    android:id="@+id/terms"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="48dp"
    android:text="@string/terms_agree" />

<com.google.android.material.materialswitch.MaterialSwitch
    android:id="@+id/wifiAuto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="48dp"
    android:text="@string/setting_wifi_auto" />

<RadioGroup
    android:id="@+id/delivery"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
    <com.google.android.material.radiobutton.MaterialRadioButton
        android:id="@+id/standard"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:minHeight="48dp"
        android:text="@string/delivery_standard" />
    <!-- ... -->
</RadioGroup>
```

Row with title, subtitle and a switch (classic settings row): make the row the control and hide the inner switch.

```xml
<LinearLayout
    android:id="@+id/settingRow"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="56dp"
    android:background="?attr/selectableItemBackground"
    android:clickable="true"
    android:focusable="true"
    android:orientation="horizontal">
    <LinearLayout android:layout_weight="1" ...>
        <TextView android:text="@string/setting_wifi_auto" ... />
        <TextView android:text="@string/setting_wifi_auto_summary" ... />
    </LinearLayout>
    <com.google.android.material.materialswitch.MaterialSwitch
        android:id="@+id/settingSwitch"
        android:clickable="false"
        android:focusable="false"
        android:importantForAccessibility="no" />
</LinearLayout>
```

```kotlin
binding.settingRow.setOnClickListener {
    binding.settingSwitch.isChecked = !binding.settingSwitch.isChecked
}
ViewCompat.setAccessibilityDelegate(binding.settingRow, object : AccessibilityDelegateCompat() {
    override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(host, info)
        info.className = SwitchCompat::class.java.name // announced as a switch
        info.isCheckable = true
        info.isChecked = binding.settingSwitch.isChecked
    }
})
```

## TalkBack after (roughly)
- Checkbox: "Not checked, I agree to the Terms of Service, checkbox, double-tap to toggle"
- Switch row: "Connect automatically, Join known networks, switch, off"
- Radio: "Selected, Standard delivery, radio button, 1 of 3"
- Order and wording vary by TalkBack version and language.

## Pitfalls
- **Two focus stops**: the row is toggleable *and* the inner `Checkbox`/`Switch` still has its own `onCheckedChange`. Pass `null` in Compose; in Views make the inner widget not focusable or clickable.
- **Changing the label instead of the state**: "Enable notifications" ↔ "Disable notifications" plus a switch state reads as "Disable notifications, on". Keep the label stable and let the state change.
- **State not updated**: a custom delegate that reads a stale value. Read the current state inside `onInitializeAccessibilityNodeInfo`.
- **Role in `contentDescription`**: "Wi-Fi switch" → "Wi-Fi switch, switch".
- **`contentDescription` on a `CheckBox` that has text**: it replaces the visible label. Use `android:text`.
- **Radio options without a group**: no "1 of 3", and TalkBack may not convey that only one can be selected.
- **Only the box is tappable**: tiny target and a frustrating experience for motor-impaired users.

## Verify
- TalkBack: one swipe per option. Double-tap toggles, and the new state is announced right away.
- Compose test: `onNodeWithText("I agree to the Terms of Service").assertIsOff().performClick().assertIsOn()`. For radios: `assertIsSelected()`.
- Espresso: `AccessibilityChecks.enable()` flags small targets and missing labels.

## Reference
- WCAG 4.1.2 Name, Role, Value; 2.5.8 Target Size (Minimum); 1.3.1 Info and Relationships
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
