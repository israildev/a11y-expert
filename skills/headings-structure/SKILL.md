---
name: headings-structure
description: Android accessibility pattern (TalkBack) for headings, screen titles, pane changes and reading/traversal order: heading semantics, announcing new screens, isTraversalGroup/traversalIndex and accessibilityTraversalAfter, in Compose and Views.
---

# Pattern: headings, screen titles and reading order

Screen titles, section headers in long screens (settings, product details, profile), new screens or panes appearing, and the order in which TalkBack reads elements.

## Problem
TalkBack users often scan a screen by jumping from heading to heading (TalkBack reading controls → Headings). Without headings they must swipe through every element. When a new screen opens in a single-activity Compose or fragment app, nothing tells them that the screen changed. Layouts built with `Box`/`ConstraintLayout`/absolute positioning can be read in an order that makes no sense ("$24" before the product name, a "Next" button before the form).

## TalkBack now (roughly)
- "Delivery address" (plain text). Heading navigation finds nothing.
- Navigating to Product details: silence. Focus lands somewhere random, or stays on the old position.
- Card read as: "Add to cart, button" → "$24" → "Coffee beans".

## Correct behavior
- **Each screen announces its title** when it appears.
- **Section titles are headings**, and only section titles.
- **Reading order follows the visual and logical order**: title → content → actions, top-to-bottom, start-to-end.
- Related elements that sit apart visually (e.g. label and value in two columns) are read together.

## Fix: Compose

Headings:

```kotlin
Text(
    text = stringResource(R.string.section_delivery),
    style = MaterialTheme.typography.titleMedium,
    modifier = Modifier.semantics { heading() }
)
```

Screen change in single-activity apps: give each destination's root a pane title, so the change is announced:

```kotlin
@Composable
fun ProductDetailsScreen(product: Product) {
    val title = stringResource(R.string.screen_product_details)
    Column(Modifier.semantics { paneTitle = title }) {
        // a TopAppBar title is usually also a good heading
        ...
    }
}
```

Check on a device how your navigation library and TalkBack version handle this. Some setups already announce the window title. Do not announce the screen twice.

Reading order: first fix the layout order (put elements in the composition in the order they should be read). When the visual layout requires a different order, group and reorder:

```kotlin
// Price drawn above the title for design reasons, but read after it
Box(Modifier.semantics { isTraversalGroup = true }) {
    Text(product.price, Modifier.align(Alignment.TopEnd).semantics { traversalIndex = 1f })
    Text(product.title, Modifier.align(Alignment.TopStart).semantics { traversalIndex = 0f })
}
```

`traversalIndex` orders siblings inside the nearest traversal group. Lower values are read first, and the default is `0f`.

## Fix: Views

```xml
<TextView
    android:id="@+id/sectionDelivery"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:accessibilityHeading="true"
    android:text="@string/section_delivery" />  <!-- API 28+ -->
```

For `minSdk` below 28: `ViewCompat.setAccessibilityHeading(binding.sectionDelivery, true)`.

Screen titles:
- Activities: `android:label` or `setTitle(...)` is announced when the window appears. Keep it meaningful, not the app name.
- Fragments: update the title when the fragment becomes visible: `requireActivity().title = getString(R.string.screen_product_details)`. For panes inside a screen, use `ViewCompat.setAccessibilityPaneTitle(view, title)`.

Reading order: order views in XML as they should be read. If a `ConstraintLayout` must differ visually:

```xml
<TextView android:id="@+id/title" ... />
<TextView
    android:id="@+id/price"
    android:accessibilityTraversalAfter="@id/title"
    ... />
```

Group a label and its value into one stop with a focusable container (`android:focusable="true"` or `android:screenReaderFocusable="true"` on API 28+, `ViewCompat.setScreenReaderFocusable` for older versions).

## TalkBack after (roughly)
- Heading: "Delivery address, heading". It can be reached with heading navigation.
- Navigation: "Product details" when the screen appears.
- Card: "Coffee beans" → "$24" → "Add to cart, button".

## Pitfalls
- **Everything bold is a heading**: heading navigation becomes as slow as swiping. Mark section titles only.
- **Heading on a clickable element**: e.g. an expandable section header. That's fine, but it must still expose its role and expanded state (`stateDescription` / `expand()`/`collapse()` semantics in Compose).
- **Patching order with `traversalIndex` everywhere**: fix the composition or XML order first. Indexes are for the cases where design forces a different order.
- **`traversalIndex` without a traversal group**: siblings may not be ordered as you expect.
- **Screen announced twice**: pane title plus window title plus a custom announcement.
- **Title that never changes** in a single-activity app: every screen is announced as "MyApp".

## Verify
- TalkBack: open the reading controls, choose Headings, and swipe down/up to jump between headings. Navigate to each screen and listen for its title. Swipe through a complex card and check the order.
- Compose test: `onNodeWithText("Delivery address").assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))`.

## Reference
- WCAG 1.3.1 Info and Relationships; 2.4.6 Headings and Labels; 2.4.3 Focus Order; 2.4.2 Page Titled
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://developer.android.com/develop/ui/compose/accessibility/traversal
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
