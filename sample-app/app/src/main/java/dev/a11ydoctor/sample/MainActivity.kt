package dev.a11ydoctor.sample

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.a11ydoctor.sample.compose.ComposeDemoActivity
import dev.a11ydoctor.sample.fixed.compose.FixedComposeActivity
import dev.a11ydoctor.sample.fixed.views.LoginFixedActivity
import dev.a11ydoctor.sample.fixed.views.OrdersFixedActivity
import dev.a11ydoctor.sample.fixed.views.SettingsFixedActivity
import dev.a11ydoctor.sample.views.LoginActivity
import dev.a11ydoctor.sample.views.OrdersActivity
import dev.a11ydoctor.sample.views.SettingsActivity

/**
 * Entry menu. This screen itself is accessible. Every demo screen opens in two versions:
 * with intentional accessibility issues, and fixed (package `fixed`).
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
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.menu_title),
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.semantics { heading() }
                        )
                        Text(stringResource(R.string.menu_subtitle))
                        ScreenEntry(
                            R.string.menu_products,
                            broken = { ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.PRODUCTS) },
                            fixed = { FixedComposeActivity.intent(this@MainActivity, FixedComposeActivity.PRODUCTS) }
                        )
                        ScreenEntry(
                            R.string.menu_signup,
                            broken = { ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.SIGN_UP) },
                            fixed = { FixedComposeActivity.intent(this@MainActivity, FixedComposeActivity.SIGN_UP) }
                        )
                        ScreenEntry(
                            R.string.menu_orders,
                            broken = { Intent(this@MainActivity, OrdersActivity::class.java) },
                            fixed = { Intent(this@MainActivity, OrdersFixedActivity::class.java) }
                        )
                        ScreenEntry(
                            R.string.menu_login,
                            broken = { Intent(this@MainActivity, LoginActivity::class.java) },
                            fixed = { Intent(this@MainActivity, LoginFixedActivity::class.java) }
                        )
                        ScreenEntry(
                            R.string.menu_shop,
                            broken = { ComposeDemoActivity.intent(this@MainActivity, ComposeDemoActivity.SHOP) },
                            fixed = { FixedComposeActivity.intent(this@MainActivity, FixedComposeActivity.SHOP) }
                        )
                        ScreenEntry(
                            R.string.menu_settings,
                            broken = { Intent(this@MainActivity, SettingsActivity::class.java) },
                            fixed = { Intent(this@MainActivity, SettingsFixedActivity::class.java) }
                        )
                    }
                }
            }
        }
    }

    /** Screen name as a heading, then two buttons. Each button's label names the screen, so it is unique. */
    @Composable
    private fun ScreenEntry(title: Int, broken: () -> Intent, fixed: () -> Intent) {
        val name = stringResource(title)
        val brokenLabel = stringResource(R.string.menu_broken_cd, name)
        val fixedLabel = stringResource(R.string.menu_fixed_cd, name)
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .padding(top = 12.dp)
                .semantics { heading() }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = { startActivity(broken()) },
                modifier = Modifier
                    .weight(1f)
                    .semantics { contentDescription = brokenLabel }
            ) { Text(stringResource(R.string.menu_broken)) }
            Button(
                onClick = { startActivity(fixed()) },
                modifier = Modifier
                    .weight(1f)
                    .semantics { contentDescription = fixedLabel }
            ) { Text(stringResource(R.string.menu_fixed)) }
        }
    }
}
