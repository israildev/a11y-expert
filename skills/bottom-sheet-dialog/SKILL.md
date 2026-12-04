---
name: bottom-sheet-dialog
description: Android accessibility pattern (TalkBack) for bottom sheets, dialogs and custom overlays: focus moving into the overlay, hiding background content, pane titles, accessible dismissal and back handling, in Compose and Views.
---

# Pattern: bottom sheets, dialogs and overlays

Modal bottom sheets (filters, pickers, share sheets), alert dialogs, full-screen dialogs, custom overlays and popups drawn on top of a screen.

## Problem
Custom overlays are often a `Box` drawn over the screen, or a view made visible. For TalkBack the screen behind is still there: the user swipes out of the sheet into hidden content, and doesn't notice that something opened. Sheets that close only by dragging down or tapping the scrim can't be closed with TalkBack.

## TalkBack now (roughly)
- Opening: silence. Focus stays on the button that opened the sheet.
- Swiping: "Apply filters, button" → "Coffee beans, $24" (content *behind* the sheet).
- Closing: no close button. The drag handle is "Unlabelled" or not focusable.

## Correct behavior
- When it opens, the overlay **is announced** (title or pane title), and **accessibility focus moves into it**.
- While a modal is open, **content behind it is not reachable**.
- There is an **accessible way to close it**: a labeled close button, an action, and the system back gesture.
- On close, focus **returns** to a sensible place, ideally the element that opened it.
- The title is a heading.

## Fix: Compose

Prefer the Material components. They are separate windows, so focus and hiding the background are handled for you:

```kotlin
// ✅ Modal bottom sheet
if (showFilters) {
    ModalBottomSheet(
        onDismissRequest = { showFilters = false },
        sheetState = rememberModalBottomSheetState()
        // default drag handle exposes expand/collapse/dismiss actions; keep it or replicate them
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(R.string.filters_title),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.weight(1f).semantics { heading() }
            )
            IconButton(onClick = { showFilters = false }) {
                Icon(painterResource(R.drawable.ic_close), contentDescription = stringResource(R.string.action_close))
            }
        }
        FiltersContent()
    }
}

// ✅ Dialog
if (showConfirm) {
    AlertDialog(
        onDismissRequest = { showConfirm = false },
        title = { Text(stringResource(R.string.cancel_order_title)) },
        text = { Text(stringResource(R.string.cancel_order_message)) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(stringResource(R.string.action_cancel_order)) } },
        dismissButton = { TextButton(onClick = { showConfirm = false }) { Text(stringResource(R.string.action_keep_order)) } }
    )
}
```

If you must keep an in-layout overlay (for example an inline expandable panel):

```kotlin
Box {
    ScreenContent(
        modifier = if (overlayVisible) Modifier.clearAndSetSemantics { } else Modifier // hide background from TalkBack
    )
    if (overlayVisible) {
        BackHandler { overlayVisible = false }                    // system back closes it
        Column(Modifier.semantics { paneTitle = filtersTitle }) { // announced when it appears
            ...
        }
    }
}
```

`clearAndSetSemantics { }` on the background removes it, and all its actions, from TalkBack while the overlay is shown. Remove it when the overlay closes. A real `Dialog`/`ModalBottomSheet` is still the more reliable option.

## Fix: Views

Prefer `BottomSheetDialogFragment`, `MaterialAlertDialogBuilder` and `DialogFragment`. They create a separate window that TalkBack focuses:

```kotlin
MaterialAlertDialogBuilder(requireContext())
    .setTitle(R.string.cancel_order_title)
    .setMessage(R.string.cancel_order_message)
    .setPositiveButton(R.string.action_cancel_order) { _, _ -> onConfirm() }
    .setNegativeButton(R.string.action_keep_order, null)
    .show()
```

A persistent or standard `BottomSheetBehavior` lives in the same window. Make its appearance known, and hide the background while it acts as a modal:

```kotlin
ViewCompat.setAccessibilityPaneTitle(binding.filtersSheet, getString(R.string.filters_title))

behavior.addBottomSheetCallback(object : BottomSheetBehavior.BottomSheetCallback() {
    override fun onStateChanged(sheet: View, newState: Int) {
        val expanded = newState == BottomSheetBehavior.STATE_EXPANDED
        binding.content.importantForAccessibility =
            if (expanded) View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
            else View.IMPORTANT_FOR_ACCESSIBILITY_AUTO
    }
    override fun onSlide(sheet: View, slideOffset: Float) = Unit
})
```

Add a labeled close button in the sheet header, and handle back with an `OnBackPressedCallback` while the sheet is expanded.

## TalkBack after (roughly)
- Opening a sheet: "Filters" (pane title), then focus inside the sheet.
- Dialog: "Cancel order?, Your order will not be delivered, Cancel order, button" (TalkBack reads the dialog when it appears; wording varies).
- Swiping past the last element stays inside the overlay.

## Pitfalls
- **Custom overlay with the background still reachable**: the most common bug. Users "fall out" of the sheet.
- **Drag-only or scrim-only dismissal**: no close button, no back handling.
- **Replacing the Material drag handle** with a plain `Box`: you lose its expand/collapse/dismiss actions.
- **Title not marked as a heading**, or no title at all.
- **Using a dialog for non-blocking info**: prefer a snackbar (see the `a11y-expert:loading-status` skill).
- **Focus lost on close**: focus jumps to the top of the screen. Verify where it lands, and keep the trigger element in the layout.
- **Nested scrolling content without a scroll action**: use standard scrollable containers so TalkBack can scroll them.

## Verify
- TalkBack: open the overlay. Focus moves inside and the title is announced. Swipe through all elements and check that you never reach background content. Close with the close button, then reopen and close with the back gesture.
- Compose test: `onNode(isDialog()).assertExists()`. Check that background nodes are not in the merged tree while the overlay shows.

## Reference
- WCAG 2.4.3 Focus Order; 1.3.1 Info and Relationships; 4.1.2 Name, Role, Value; 2.5.1 Pointer Gestures
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
