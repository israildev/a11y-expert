package dev.a11ydoctor.sample

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.a11ydoctor.sample.compose.ComposeDemoActivity
import dev.a11ydoctor.sample.views.LoginActivity
import dev.a11ydoctor.sample.views.OrdersActivity
import dev.a11ydoctor.sample.views.SettingsActivity

/**
 * Entry menu. This screen itself is accessible; the demo screens it opens are not.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .safeDrawingPadding()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.menu_title),
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.semantics { heading() }
                        )
                        Text(stringResource(R.string.menu_subtitle))
                        MenuButton(R.string.menu_products) {
                            startActivity(ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.PRODUCTS))
                        }
                        MenuButton(R.string.menu_signup) {
                            startActivity(ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.SIGN_UP))
                        }
                        MenuButton(R.string.menu_orders) {
                            startActivity(Intent(this@MainActivity, OrdersActivity::class.java))
                        }
                        MenuButton(R.string.menu_login) {
                            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                        }
                        MenuButton(R.string.menu_shop) {
                            startActivity(ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.SHOP))
                        }
                        MenuButton(R.string.menu_settings) {
                            startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
                        }
                    }
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun MenuButton(label: Int, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(label))
    }
}
