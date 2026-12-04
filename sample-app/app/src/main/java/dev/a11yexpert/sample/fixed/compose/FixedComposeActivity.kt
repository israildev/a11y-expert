package dev.a11yexpert.sample.fixed.compose

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.a11yexpert.sample.R

/** Hosts the fixed Compose screens. Each screen sets its own window title, so TalkBack announces it. */
class FixedComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val screen = intent.getStringExtra(EXTRA_SCREEN)
        title = getString(
            when (screen) {
                SIGN_UP -> R.string.fx_signup_title
                SHOP -> R.string.fx_shop_title
                else -> R.string.fx_products_title
            }
        )
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) {
                    when (screen) {
                        SIGN_UP -> SignUpScreenFixed(onBack = ::finish)
                        SHOP -> ShopScreenFixed(onBack = ::finish)
                        else -> ProductListScreenFixed(onBack = ::finish)
                    }
                }
            }
        }
    }

    companion object {
        const val PRODUCTS = "products"
        const val SIGN_UP = "sign_up"
        const val SHOP = "shop"
        private const val EXTRA_SCREEN = "screen"

        fun intent(context: Context, screen: String) =
            Intent(context, FixedComposeActivity::class.java).putExtra(EXTRA_SCREEN, screen)
    }
}

/** Top bar: labeled 48dp back button and a title marked as a heading. */
@Composable
internal fun FixedTopBar(
    title: String,
    onBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.fx_back))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
                .semantics { heading() }
        )
        actions()
    }
}
