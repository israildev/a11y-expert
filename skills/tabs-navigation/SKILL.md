---
name: tabs-navigation
description: Android accessibility pattern (TalkBack) for tabs, bottom navigation, navigation rail and badges: Tab role, selected state, icon/label duplication, badge descriptions, custom tab bars in Compose and Views.
---

# Pattern: tabs and bottom navigation

Top tabs (`TabRow`, `TabLayout`), bottom navigation bars, navigation rails, and custom tab bars or segmented "pills" that switch content.

## Problem
Custom tab bars are often a row of clickable texts or icons. Selection is shown only visually (underline, bold, filled icon). TalkBack users can't tell which tab is active, that these are tabs, or how many there are. Icon-only bottom bars are frequently unlabeled. Badges ("3 new messages") are silent or read as a bare "3".

## TalkBack now (roughly)
- Custom tab: "Orders, double-tap to activate". No role, no selected state.
- Icon-only item: "Unlabelled, button".
- Icon plus visible label, both labeled: "Home, Home".
- Badge: "3" with no context, or nothing at all.
- After switching tab: silence. The user doesn't know the content changed.

## Correct behavior
- Each item has **role Tab** (or is a navigation item), a **name**, and a **selected** state.
- Items form a **group**, so position can be conveyed ("tab 2 of 4", wording varies).
- **Label read once**: if text is visible, the icon is decorative.
- **Badges have meaning**: "3 new messages", not "3".
- Switching tab does not trap or lose focus. Optionally, the new content's title is announced.

## Fix: Compose

Prefer Material components. They already provide role and selected state:

```kotlin
// ✅ Top tabs
TabRow(selectedTabIndex = selected) {
    tabs.forEachIndexed { index, tab ->
        Tab(
            selected = index == selected,
            onClick = { selected = index },
            text = { Text(stringResource(tab.titleRes)) }
        )
    }
}

// ✅ Bottom navigation: icon is decorative because the label is shown
NavigationBar {
    destinations.forEach { dest ->
        NavigationBarItem(
            selected = dest == current,
            onClick = { navigate(dest) },
            icon = {
                BadgedBox(badge = {
                    if (dest.unread > 0) {
                        val badgeText = pluralStringResource(R.plurals.unread_messages, dest.unread, dest.unread)
                        Badge(Modifier.semantics { contentDescription = badgeText }) {
                            Text(dest.unread.toString())
                        }
                    }
                }) {
                    Icon(painterResource(dest.iconRes), contentDescription = null)
                }
            },
            label = { Text(stringResource(dest.labelRes)) }
        )
    }
}
```

If you hide labels (`alwaysShowLabel = false`), check in TalkBack that unselected items still have a name. If they don't, give the icon a `contentDescription`.

Custom tab bar (design system):

```kotlin
Row(Modifier.selectableGroup()) {
    tabs.forEachIndexed { index, tab ->
        Box(
            modifier = Modifier
                .weight(1f)
                .selectable(
                    selected = index == selected,
                    role = Role.Tab,
                    onClick = { selected = index }
                )
                .heightIn(min = 48.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(tab.titleRes))
        }
    }
}
```

## Fix: Views

`TabLayout` (with `TabLayoutMediator` for `ViewPager2`), `BottomNavigationView` and `NavigationRailView` handle role and selection. Make sure every menu item has a title:

```xml
<!-- res/menu/bottom_nav.xml -->
<item
    android:id="@+id/nav_home"
    android:icon="@drawable/ic_home"
    android:title="@string/nav_home" />   <!-- the title is the accessible name, even if labels are hidden -->
```

Badges on `BottomNavigationView`: `BadgeDrawable` builds its own content description. Customize it with a plural:

```kotlin
val badge = bottomNav.getOrCreateBadge(R.id.nav_messages)
badge.number = unread
badge.setContentDescriptionQuantityStringsResource(R.plurals.unread_messages)
```

Custom tab views:

```kotlin
tabs.forEachIndexed { index, view ->
    view.isSelected = index == selectedIndex          // exposes the selected state
    ViewCompat.setAccessibilityDelegate(view, object : AccessibilityDelegateCompat() {
        override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(host, info)
            info.roleDescription = host.context.getString(R.string.role_tab) // "Tab"
        }
    })
}
```

Prefer replacing a custom tab bar with `TabLayout` styled to your design. That is less code and more reliable.

## TalkBack after (roughly)
- "Selected, Orders, tab, 2 of 4"
- Bottom bar: "Messages, 3 new messages, selected, tab" (order varies)

## Pitfalls
- **Selection only visual**: an underline or bold text without `selected` semantics.
- **Double label**: icon `contentDescription` plus visible label → "Home, Home".
- **Hidden labels with no `title`/`contentDescription`**: unselected items become unlabeled.
- **Using a Button role for tabs**: the user doesn't learn which is active.
- **Badge numbers without context**: "3".
- **Focus jumps to the top of the screen after switching**: keep focus on the tab, and let the user explore the new content.
- **Swipe-only paging between tabs** (`ViewPager2` without tabs): provide tabs or other buttons. TalkBack swipes navigate elements, not pages.

## Verify
- TalkBack: swipe through the bar. Each item announces its name, "tab", and whether it is selected. Double-tap switches, and the state updates.
- Compose test: `onNodeWithText("Orders").assertIsSelected()`. Check the role with `SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab)`.

## Reference
- WCAG 4.1.2 Name, Role, Value; 1.3.1 Info and Relationships; 2.5.1 Pointer Gestures
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://m3.material.io/foundations/accessible-design/overview
