package dev.a11yexpert.sample.compose

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.a11yexpert.sample.R

@Composable
fun SignUpScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var agreed by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_arrow_back),
            contentDescription = "Back button",
            modifier = Modifier.clickable { onBack() }
        )
        Text("Create account", fontSize = 28.sp, modifier = Modifier.padding(vertical = 8.dp))

        Text("Email", fontSize = 14.sp)
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("name@example.com") },
            isError = emailError,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Password *", fontSize = 14.sp)
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = it.length < 8
            },
            placeholder = { Text("Password") },
            isError = passwordError,
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (emailError || passwordError) {
            Text("Invalid input", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))
                    .clickable { agreed = !agreed },
                contentAlignment = Alignment.Center
            ) {
                if (agreed) {
                    Icon(painterResource(R.drawable.ic_check), contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
            Text("I agree to the Terms of Service", modifier = Modifier.padding(start = 8.dp))
        }

        Box(
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth()
                .height(48.dp)
                .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(24.dp))
                .clickable {
                    emailError = !email.contains("@")
                    passwordError = password.length < 8
                    if (!emailError && !passwordError && agreed) {
                        Toast.makeText(context, "Account created", Toast.LENGTH_SHORT).show()
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text("Sign up", color = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
