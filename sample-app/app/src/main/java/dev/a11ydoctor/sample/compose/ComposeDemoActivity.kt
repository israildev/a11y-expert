package dev.a11ydoctor.sample.compose

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

class ComposeDemoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val screen = intent.getStringExtra(EXTRA_SCREEN)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) {
                    when (screen) {
                        SIGN_UP -> SignUpScreen(onBack = ::finish)
                        SHOP -> ShopScreen(onBack = ::finish)
                        else -> ProductListScreen(onBack = ::finish)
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
            Intent(context, ComposeDemoActivity::class.java).putExtra(EXTRA_SCREEN, screen)
    }
}
