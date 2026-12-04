package dev.a11ydoctor.sample.compose

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.a11ydoctor.sample.R

data class Product(val id: Int, val title: String, val subtitle: String, val price: String)

private val sampleProducts = listOf(
    Product(1, "Coffee beans", "Arabica, 1 kg", "$24"),
    Product(2, "Green tea", "Sencha, 200 g", "$12"),
    Product(3, "French press", "Glass, 1 l", "$35"),
    Product(4, "Milk frother", "Electric", "$49"),
    Product(5, "Ceramic mug", "350 ml", "$9"),
)

@Composable
fun ProductListScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val products = remember { mutableStateListOf(*sampleProducts.toTypedArray()) }
    val favorites = remember { mutableStateMapOf<Int, Boolean>() }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back),
                contentDescription = "back arrow icon",
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onBack() }
            )
            Text(
                text = "Products",
                fontSize = 22.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
            Spacer(Modifier.weight(1f))
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { Toast.makeText(context, "Search", Toast.LENGTH_SHORT).show() }
            )
        }

        LazyColumn {
            items(products, key = { it.id }) { product ->
                val dismissState = rememberSwipeToDismissBoxState()
                LaunchedEffect(dismissState.currentValue) {
                    if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                        products.remove(product)
                    }
                }
                SwipeToDismissBox(
                    state = dismissState,
                    enableDismissFromStartToEnd = false,
                    backgroundContent = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFD32F2F))
                                .padding(end = 24.dp),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Icon(painterResource(R.drawable.ic_delete), contentDescription = "delete", tint = Color.White)
                        }
                    }
                ) {
                    ProductRow(
                        product = product,
                        isFavorite = favorites[product.id] == true,
                        onOpen = { Toast.makeText(context, product.title, Toast.LENGTH_SHORT).show() },
                        onFavorite = { favorites[product.id] = favorites[product.id] != true }
                    )
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun ProductRow(
    product: Product,
    isFavorite: Boolean,
    onOpen: () -> Unit,
    onFavorite: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.ic_bag),
            contentDescription = "image",
            modifier = Modifier.size(40.dp)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .clickable { onOpen() }
        ) {
            Text(product.title, fontSize = 16.sp)
            Text(product.subtitle, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(product.price, fontSize = 16.sp)
        Spacer(Modifier.width(4.dp))
        Icon(
            painter = painterResource(if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border),
            contentDescription = "Favorite button",
            tint = if (isFavorite) Color(0xFFE53935) else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .size(24.dp)
                .clickable { onFavorite() }
        )
    }
}
