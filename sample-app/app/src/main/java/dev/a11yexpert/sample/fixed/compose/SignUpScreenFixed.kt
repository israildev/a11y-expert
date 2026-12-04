package dev.a11yexpert.sample.fixed.compose

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import dev.a11yexpert.sample.R

@Composable
fun SignUpScreenFixed(onBack: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var agreed by remember { mutableStateOf(false) }
    // Validate on submit, not on every keystroke, so TalkBack does not interrupt typing.
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    var termsError by remember { mutableStateOf(false) }
    val emailFocus = remember { FocusRequester() }
    val passwordFocus = remember { FocusRequester() }

    val emailErrorText = stringResource(R.string.fx_email_error)
    val passwordErrorText = stringResource(R.string.fx_password_error)
    val termsErrorText = stringResource(R.string.fx_terms_error)

    Column(Modifier.verticalScroll(rememberScrollState())) {
        FixedTopBar(title = stringResource(R.string.fx_signup_title), onBack = onBack)

        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // The label stays visible and is read as the field's name; the example is supporting text.
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (emailError) emailError = false
                },
                label = { Text(stringResource(R.string.fx_email)) },
                supportingText = {
                    Text(if (emailError) emailErrorText else stringResource(R.string.fx_email_example))
                },
                isError = emailError,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(emailFocus)
                    .semantics {
                        contentType = ContentType.EmailAddress
                        if (emailError) error(emailErrorText)
                    }
            )

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    if (passwordError) passwordError = false
                },
                label = { Text(stringResource(R.string.fx_password)) },
                supportingText = {
                    Text(if (passwordError) passwordErrorText else stringResource(R.string.fx_password_hint))
                },
                isError = passwordError,
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(passwordFocus)
                    .semantics {
                        contentType = ContentType.NewPassword
                        if (passwordError) error(passwordErrorText)
                    }
            )

            // The whole row is one checkbox: "I agree to the Terms of Service, checkbox, not checked".
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .toggleable(
                        value = agreed,
                        role = Role.Checkbox,
                        onValueChange = {
                            agreed = it
                            if (it) termsError = false
                        }
                    )
                    .semantics { if (termsError) error(termsErrorText) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = agreed, onCheckedChange = null)
                Text(stringResource(R.string.fx_terms), modifier = Modifier.padding(start = 8.dp))
            }
            // Announced when it appears, so the user learns why nothing happened.
            Text(
                text = if (termsError) termsErrorText else "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
            )

            Button(
                onClick = {
                    emailError = !email.contains("@")
                    passwordError = password.length < 8
                    termsError = !agreed
                    when {
                        // Move focus to the first invalid field; TalkBack reads its label and error.
                        emailError -> emailFocus.requestFocus()
                        passwordError -> passwordFocus.requestFocus()
                        termsError -> Unit // the live region above announces it
                        else -> Toast.makeText(context, R.string.fx_account_created, Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(stringResource(R.string.fx_sign_up)) }
        }
    }
}
