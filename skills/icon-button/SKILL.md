---
name: icon-button
description: Android accessibility pattern (TalkBack) for icon-only buttons and icon toggles: Compose IconButton/IconToggleButton and View ImageButton labels, roles, toggle state, 48dp touch targets. Use when fixing or reviewing an unlabeled, icon-only or too-small button.
---

# Pattern: icon-only button

Buttons with an icon and no visible text: delete, share, close, back, favorite, overflow menu.

## Problem
The icon is the only hint of what the button does. A screen reader user hears no purpose, and small icons are hard to tap for people with motor impairments.

## TalkBack now (roughly)
- No label: "Unlabelled, button" (newer TalkBack may guess with AI image descriptions; do not rely on it).
- Label describes the picture: "Trash can icon, button".
- Label repeats the role: "Delete button, button".
- Toggle without state: "Favorite, button". The user cannot tell whether it is on.

## Correct behavior
- Name says the **action or purpose**, short, no role word: "Delete", "Share", "Close".
- Role is announced by the platform, not the label.
- Toggles expose their **state**.
- Touch target is at least **48×48dp**, even if the icon is 24dp.

## Fix: Compose

```kotlin
// ❌ Before: 24dp target, no label, no role
Icon(
    imageVector = Icons.Default.Delete,
    contentDescription = null,
    modifier = Modifier.clickable { onDelete() }
)

// ✅ After: IconButton gives role = Button and a 48dp touch target
IconButton(onClick = onDelete) {
    Icon(
        imageVector = Icons.Default.Delete,
        contentDescription = stringResource(R.string.action_delete) // "Delete"
    )
}
```

Toggle (favorite):

```kotlin
// ✅ Toggle with state. IconToggleButton exposes checked/unchecked.
IconToggleButton(checked = isFavorite, onCheckedChange = onFavoriteChange) {
    Icon(
        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
        contentDescription = stringResource(R.string.action_favorite) // "Favorite"
    )
}
```

If you must keep a custom clickable (design system component):

```kotlin
Box(
    modifier = Modifier
        .minimumInteractiveComponentSize()          // 48dp target
        .clickable(
            role = Role.Button,
            onClickLabel = stringResource(R.string.action_delete_hint), // optional: "delete message"
            onClick = onDelete
        ),
    contentAlignment = Alignment.Center
) {
    Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.action_delete))
}
```

## Fix: Views

```xml
<!-- ❌ Before -->
<ImageView
    android:layout_width="24dp"
    android:layout_height="24dp"
    android:src="@drawable/ic_delete"
    android:clickable="true" />

<!-- ✅ After: ImageButton has role Button; 48dp target; label from resources -->
<ImageButton
    android:id="@+id/deleteButton"
    android:layout_width="48dp"
    android:layout_height="48dp"
    android:background="?attr/selectableItemBackgroundBorderless"
    android:contentDescription="@string/action_delete"
    android:src="@drawable/ic_delete" />
```

Toggle state in Views:

```kotlin
// Prefer a MaterialButton with checkable="true" / a CheckBox-based control.
// For a custom view, expose the state explicitly:
favoriteButton.contentDescription = getString(R.string.action_favorite)
ViewCompat.setStateDescription(
    favoriteButton,
    getString(if (isFavorite) R.string.state_on else R.string.state_off)
)
```

## TalkBack after (roughly)
- "Delete, button, double-tap to activate"
- With `onClickLabel`: "Delete, button, double-tap to delete message"
- Toggle: "Favorite, checked" / "Favorite, not checked" (wording depends on component and TalkBack version)

## Pitfalls
- **Role in the label**: "Delete button" → announced as "Delete button, button".
- **Describing the image**: "Red cross icon" instead of "Close".
- **Label on both the button and the icon** in Views (e.g. on a parent and the `ImageView`) → read twice. In Compose the `Icon` label inside `IconButton` is merged once; that is fine.
- **Changing the label instead of the state** for toggles: "Add to favorites" ↔ "Remove from favorites" can work, but do not combine it with a state too ("Remove from favorites, checked" is confusing). Pick one approach.
- **Hardcoded strings**: break localization.
- **Visual-only enlargement**: making the icon bigger without enlarging the clickable area does not help.
- **Same label for different buttons in a list**: "Delete" ×20. Google's guidance is that each description should be unique. Add context: `"Delete ${item.title}"`, or use custom actions on the row (see the `a11y-doctor:list-item-card` skill).

## Verify
- TalkBack: swipe to the button and listen; double-tap triggers the action.
- Accessibility Scanner: no "Item label" or "Touch target" findings.
- Compose test: `composeTestRule.onNodeWithContentDescription("Delete").assertHasClickAction()`; `assertTouchHeightIsEqualTo(48.dp)` / `assertTouchWidthIsEqualTo(48.dp)`.
- Espresso: `AccessibilityChecks.enable()` flags missing labels and small targets.

## Reference
- WCAG 1.1.1 Non-text Content, 2.5.8 Target Size (Minimum), 4.1.2 Name, Role, Value
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
- https://developer.android.com/develop/ui/compose/accessibility/semantics
