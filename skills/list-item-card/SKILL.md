---
name: list-item-card
description: Android accessibility pattern (TalkBack) for list items and cards in LazyColumn or RecyclerView: grouping into one focus stop, click labels, custom accessibility actions for secondary and swipe-to-delete actions, recycled view pitfalls.
---

# Pattern: list item / card

A row or card that shows several pieces of information (title, subtitle, price, date, avatar) and is usually clickable. Often has secondary actions: favorite, delete, more menu, swipe-to-delete.

## Problem
Without grouping, TalkBack stops on every text and icon separately. A list of 20 items becomes 100+ swipes, and the user loses track of which price belongs to which item. Secondary actions are either unlabeled or only reachable by swipe gestures that screen reader users cannot perform.

## TalkBack now (roughly)
"Coffee beans" → swipe → "Arabica, 1 kg" → swipe → "$24" → swipe → "Unlabelled, button" → swipe → next item...
Swipe-to-delete: not available at all.

## Correct behavior
- One focus stop per item, read in a meaningful order: "Coffee beans, Arabica 1 kg, $24".
- Clear click hint: "double-tap to open details".
- Secondary actions are reachable either:
  - **A. as separate focusable buttons** with labels that include context (fine for 1 action), or
  - **B. as custom accessibility actions** on the item (better for 2+ actions and for swipe/long-press actions). TalkBack users open them from the actions menu.
- Decorative images (avatar, thumbnail) are hidden or described only if they carry information.

## Fix: Compose

```kotlin
// ❌ Before: every Text is a separate focus stop; swipe-only delete
Row(Modifier.padding(16.dp)) {
    AsyncImage(model = item.imageUrl, contentDescription = "image")
    Column {
        Text(item.title)
        Text(item.subtitle)
    }
    Text(item.price)
    Icon(Icons.Outlined.FavoriteBorder, null, Modifier.clickable { onFavorite(item) })
}
```

Option B: one focus stop and custom actions (recommended for 2+ actions):

```kotlin
val favoriteLabel = stringResource(
    if (item.isFavorite) R.string.action_remove_favorite else R.string.action_add_favorite
)
val deleteLabel = stringResource(R.string.action_delete)

Row(
    modifier = Modifier
        .clickable(
            onClickLabel = stringResource(R.string.action_open_details), // "open details"
            onClick = { onOpen(item) }
        )                                      // clickable merges children into one node
        .semantics {
            customActions = listOf(
                CustomAccessibilityAction(favoriteLabel) { onFavorite(item); true },
                CustomAccessibilityAction(deleteLabel) { onDelete(item); true },   // swipe alternative
            )
        }
        .padding(16.dp)
) {
    AsyncImage(model = item.imageUrl, contentDescription = null) // decorative
    Column(Modifier.weight(1f)) {
        Text(item.title)
        Text(item.subtitle)
    }
    Text(item.price)
    IconToggleButton(
        checked = item.isFavorite,
        onCheckedChange = { onFavorite(item) },
        modifier = Modifier.clearAndSetSemantics { } // available to TalkBack via the custom action
    ) {
        Icon(
            if (item.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = null
        )
    }
}
```

Option A: keep the secondary button as its own stop. Drop `clearAndSetSemantics` and give it a contextual label: `contentDescription = "Add ${item.title} to favorites"`.

Non-clickable item (just information): `Modifier.semantics(mergeDescendants = true) {}` on the container.

Custom reading text (e.g. price formats "$24" as "24 dollars", or reorder): `Modifier.clearAndSetSemantics { contentDescription = "..." }` on the container. **Then re-add the click and custom actions inside the same block**, because `clearAndSetSemantics` removes them.

## Fix: Views (RecyclerView item)

```xml
<!-- item_product.xml -->
<LinearLayout
    android:id="@+id/itemRoot"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="?attr/selectableItemBackground"
    android:clickable="true"
    android:focusable="true"
    android:orientation="horizontal">
    <!-- focusable container: TalkBack reads its non-focusable children as one stop -->

    <ImageView
        android:id="@+id/thumbnail"
        android:importantForAccessibility="no" />  <!-- decorative -->

    <TextView android:id="@+id/title" />
    <TextView android:id="@+id/subtitle" />
    <TextView android:id="@+id/price" />

    <ImageButton
        android:id="@+id/favoriteButton"
        android:layout_width="48dp"
        android:layout_height="48dp"
        android:importantForAccessibility="no" />  <!-- exposed as a custom action below -->
</LinearLayout>
```

```kotlin
// In onBindViewHolder
with(holder) {
    ViewCompat.replaceAccessibilityAction(
        itemRoot, AccessibilityActionCompat.ACTION_CLICK,
        context.getString(R.string.action_open_details), null
    )

    // Remove actions from a previous bind (views are recycled!)
    actionIds.forEach { ViewCompat.removeAccessibilityAction(itemRoot, it) }
    actionIds.clear()

    val favLabel = context.getString(
        if (item.isFavorite) R.string.action_remove_favorite else R.string.action_add_favorite
    )
    actionIds += ViewCompat.addAccessibilityAction(itemRoot, favLabel) { _, _ ->
        onFavorite(item); true
    }
    actionIds += ViewCompat.addAccessibilityAction(
        itemRoot, context.getString(R.string.action_delete)
    ) { _, _ -> onDelete(item); true }   // alternative to ItemTouchHelper swipe
}
```

## TalkBack after (roughly)
"Coffee beans, Arabica 1 kg, $24, double-tap to open details, actions available, use tap with three fingers to view" (the hint depends on TalkBack version and gesture settings).

## Pitfalls
- **Recycled views keep old actions**: always remove the previous custom actions in `onBindViewHolder`.
- **`clearAndSetSemantics` without re-adding actions**: the item becomes unclickable for TalkBack.
- **Hiding a child that carries unique info** (e.g. "Out of stock" badge drawn as an icon with no text): include it in the item's description.
- **Nested clickables without labels**: the inner button becomes "Unlabelled, button" inside every row.
- **Over-merging**: merging a whole section with several independent buttons makes them unreachable. Merge an item, not a screen.
- **Hiding from TalkBack ≠ hiding from touch**: a hidden button still works for sighted touch users. That is intended, but make sure the custom action provides the same function.
- **Order**: merged text is read in layout order. If the visual order is not the logical one, set an explicit description.
- **Position in the list ("3 of 5") is missing in Compose**: `LazyColumn` reports the list size (`collectionInfo`) but sets no `collectionItemInfo` on its items, so TalkBack cannot say which item you are on. Add it on the item's focusable node: `Modifier.semantics { collectionItemInfo = CollectionItemInfo(rowIndex = index, rowSpan = 1, columnIndex = 0, columnSpan = 1) }` (use `itemsIndexed`). `RecyclerView` provides this by itself. Whether and how TalkBack speaks the position depends on its verbosity settings.

## Verify
- TalkBack: one swipe per item; the actions menu (three-finger tap or the TalkBack menu, depending on device) lists the custom actions; each action works.
- Compose test: `onNodeWithText("Coffee beans", useUnmergedTree = false).assert(SemanticsMatcher.keyIsDefined(SemanticsActions.CustomActions))`.
- Accessibility Scanner on the list screen.

## Reference
- WCAG 1.3.1 Info and Relationships, 2.5.1 Pointer Gestures, 4.1.2 Name, Role, Value
- https://developer.android.com/develop/ui/compose/accessibility/merging-clearing
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
