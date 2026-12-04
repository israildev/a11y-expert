---
name: loading-status
description: Android accessibility pattern (TalkBack) for loading indicators, progress, result counts, empty states, toasts, snackbars and live regions: announcing status changes, polite vs assertive, accessible timeouts, in Compose and Views.
---

# Pattern: loading, progress and status messages

Spinners, progress bars, "loading…" placeholders and skeletons, search result counts, empty states, toasts, snackbars, "saved" confirmations, and any message that appears without the user moving focus.

## Problem
Sighted users see a spinner appear and then content replace it. A TalkBack user hears nothing: they don't know the app is working, that loading finished, or that "Saved" briefly flashed. Snackbars with actions ("Undo") disappear before a screen reader user can reach them.

## TalkBack now (roughly)
- Tap "Search": silence. 12 results appear: silence.
- Spinner focused: "Unlabelled" or "Progress bar".
- Custom "Saved ✓" banner fades in and out: never announced.
- Custom snackbar with "Undo": announced late or not at all, and gone after 3 seconds.

## Correct behavior
- **Status changes are announced** without moving focus: a polite live region, or a component that already announces itself.
- **Polite by default**. Assertive only for urgent, time-critical messages (e.g. connection lost during payment).
- **Loading indicators have a name** ("Loading orders"). Determinate progress exposes its value.
- **Results are summarized** in text ("12 results"), not just shown.
- **Timed messages give enough time** with a screen reader. Important actions are not *only* in a disappearing message.

## Fix: Compose

Loading and results:

```kotlin
when (state) {
    Loading -> CircularProgressIndicator(
        modifier = Modifier.semantics { contentDescription = loadingLabel } // "Loading orders"
    )
    is Loaded -> Column {
        Text(
            text = pluralStringResource(R.plurals.search_results, state.items.size, state.items.size),
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite } // "12 results" announced
        )
        ResultsList(state.items)
    }
    is Error -> Text(
        state.message,
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
    )
}
```

Determinate progress: `LinearProgressIndicator(progress = { fraction })` exposes its range, so TalkBack reads a percentage. For custom progress visuals use `Modifier.progressSemantics(value, valueRange)`.

Snackbars: use `SnackbarHost` + `SnackbarHostState`. The Material 3 snackbar is announced as a live region, and its duration is adjusted to the user's accessibility timeout settings:

```kotlin
scope.launch {
    val result = snackbarHostState.showSnackbar(
        message = context.getString(R.string.order_cancelled),
        actionLabel = context.getString(R.string.action_undo),
        duration = SnackbarDuration.Short
    )
    if (result == SnackbarResult.ActionPerformed) undoCancel()
}
```

## Fix: Views

```xml
<!-- Result count / status text: announced when its text changes -->
<TextView
    android:id="@+id/resultCount"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:accessibilityLiveRegion="polite" />

<ProgressBar
    android:id="@+id/loading"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:contentDescription="@string/loading_orders" />
```

```kotlin
binding.resultCount.text = resources.getQuantityString(R.plurals.search_results, count, count)
```

Use Material `Snackbar.make(...)`. It is announced and respects accessibility timeouts. Toasts are announced by TalkBack. They are fine for short, non-actionable confirmations, but never put an action in one.

Avoid `View.announceForAccessibility`: it is deprecated as of API 36. Use a live region, a pane title, or a component that announces itself.

## TalkBack after (roughly)
- Search: "Loading orders" (if focused), then "12 results" when loaded, while focus stays where it was.
- Snackbar: "Order cancelled, Undo" (the action can be reached through TalkBack before the snackbar times out).

## Pitfalls
- **Live region on a large container**: TalkBack reads the whole content on every change. Put it on the small status text.
- **Frequently changing live regions** (timers, download percentages every 100ms): constant interruptions. Announce milestones, or don't make it live.
- **Assertive everywhere**: interrupts whatever the user was listening to. Reserve it for urgent messages.
- **Custom snackbars and banners** built with `AnimatedVisibility` and a timer: no announcement, and fixed short timeouts. Use the standard components, or add a polite live region and use `AccessibilityManager` recommended timeouts (`LocalAccessibilityManager.current?.calculateRecommendedTimeoutMillis(...)` in Compose).
- **Critical action only in a snackbar** (e.g. "Retry" for a failed payment): also put it somewhere persistent.
- **Spinner without a label**: "Unlabelled". Skeleton placeholders read as many empty items. Hide skeletons from accessibility (`Modifier.semantics { hideFromAccessibility() }` in Compose, `importantForAccessibility="noHideDescendants"` in Views), and expose one "Loading" label instead.
- **Double announcements**: live region plus a manual announcement plus a toast for the same event.
- **Empty states shown only as an illustration**: provide text ("No orders yet").

## Verify
- TalkBack: start an action, keep focus where it is, and listen for the loading and result announcements. Trigger a snackbar and reach its action. Turn on a longer "Time to take action" in Accessibility settings and check that it is respected.
- Compose test: `onNodeWithText("12 results").assert(SemanticsMatcher.expectValue(SemanticsProperties.LiveRegion, LiveRegionMode.Polite))`.

## Reference
- WCAG 4.1.3 Status Messages; 2.2.1 Timing Adjustable; 1.1.1 Non-text Content
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
