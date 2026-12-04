---
name: text-field-error
description: Android accessibility pattern (TalkBack) for text fields and forms: persistent labels, TextInputLayout, placeholder-as-label pitfalls, error semantics and how validation errors are announced, in Compose and Views.
---

# Pattern: text field with label and validation error

Login, registration, payment, any form.

## Problem
- The label is only a placeholder. It disappears after typing, so the user no longer knows what the field is.
- The label is a separate text above the field and not linked to it. TalkBack reads "Edit box" with no name.
- The error is shown only by a red border, or the error text appears somewhere TalkBack does not announce it. The user taps "Submit", nothing seems to happen.

## TalkBack now (roughly)
- "Edit box" / "Edit box, Enter text" (no name).
- After a failed submit: silence. Or "Invalid input" without saying what is wrong.

## Correct behavior
- Every field has a **persistent label** that is part of the field's accessible name: "Email, edit box".
- Errors are **specific** ("Enter an email like name@example.com"), **in text**, not only color.
- Errors are **announced** when they appear, and are read again when the user focuses the field.
- Keyboard type and autofill hints match the content (helps everyone, especially motor and cognitive impairments).

## Fix: Compose

```kotlin
// ❌ Before: placeholder as label, error only as color, separate Text not linked
Text("Email")
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    placeholder = { Text("Email") },
    isError = emailError != null,
)
if (emailError != null) Text(emailError, color = Color.Red)
```

```kotlin
// ✅ After
OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    label = { Text(stringResource(R.string.label_email)) },   // persistent, part of the field's name
    isError = emailError != null,
    supportingText = {
        if (emailError != null) {
            Text(
                text = emailError,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite } // announce when shown
            )
        }
    },
    singleLine = true,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
    modifier = Modifier.semantics {
        if (emailError != null) error(emailError)  // read the specific error on focus
    }
)
```

Notes:
- Material 3 `TextField(isError = true)` already marks the field with a **generic** error. Provide the specific message with `semantics { error(...) }` and **check in TalkBack** that the specific text is announced on your Compose version.
- For long forms, also consider moving focus to the first invalid field after submit (`FocusRequester.requestFocus()`) or showing an error summary at the top.

## Fix: Views

```xml
<!-- ❌ Before -->
<TextView android:text="Email" />
<EditText
    android:id="@+id/email"
    android:hint="Email" />
```

```xml
<!-- ✅ After: TextInputLayout gives a persistent floating label and accessible error -->
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/emailLayout"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/label_email"
    app:errorEnabled="true">

    <com.google.android.material.textfield.TextInputEditText
        android:id="@+id/email"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:autofillHints="emailAddress"
        android:inputType="textEmailAddress" />
</com.google.android.material.textfield.TextInputLayout>
```

```kotlin
// Show / clear the error
binding.emailLayout.error = if (isValid) null else getString(R.string.error_email_invalid)
```

- Put the hint on `TextInputLayout`, not on the inner `EditText`.
- `TextInputLayout` exposes the error to accessibility services. Do not add `announceForAccessibility` on top of it (deprecated in API 36 and causes double announcements).

Plain `EditText` without Material: link the visible label with `android:labelFor="@id/email"` on the `TextView`, and give the error view `android:accessibilityLiveRegion="polite"`.

## TalkBack after (roughly)
- Focus: "Email, edit box".
- After failed submit: "Enter an email like name@example.com".
- Re-focus: "Email, edit box, error: Enter an email like name@example.com" (format varies by version).

## Pitfalls
- **`contentDescription` on an `EditText`**: it replaces the typed value for TalkBack. Use a label/hint instead.
- **Hint on the inner `EditText` inside `TextInputLayout`**: label handling breaks.
- **Generic errors**: "Invalid input" does not help to fix the mistake.
- **Validating on every keystroke with a live region**: TalkBack announces errors while the user is still typing. Validate on focus loss or on submit.
- **Error only by color**: fails for color-blind users and for screen readers.
- **Live region and a manual announcement together**: double announcements.
- **Required fields shown only with "*"**: include "required" in the label or the supporting text.

## Verify
- TalkBack: focus each field and check its name. Submit an invalid form and listen for the error. Re-focus the field.
- Accessibility Scanner: no "Item label" findings for fields.
- Compose test: `onNodeWithText("Email").assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Error))`.

## Reference
- WCAG 1.3.1 Info and Relationships, 3.3.1 Error Identification, 3.3.2 Labels or Instructions, 4.1.3 Status Messages
- https://developer.android.com/develop/ui/compose/accessibility/semantics
- https://developer.android.com/guide/topics/ui/accessibility/apps
- https://developer.android.com/guide/topics/ui/accessibility/views/apps-views
