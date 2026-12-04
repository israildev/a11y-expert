package dev.a11ydoctor.sample.fixed.compose

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import dev.a11ydoctor.sample.R
import dev.a11ydoctor.sample.compose.Product
import kotlinx.coroutines.launch

private val fixedProducts = listOf(
    Product(1, "Coffee beans", "Arabica, 1 kg", "$24"),
    Product(2, "Green tea", "Sencha, 200 g", "$12"),
    Product(3, "French press", "Glass, 1 l", "$35"),
    Product(4, "Milk frother", "Electric", "$49"),
    Product(5, "Ceramic mug", "350 ml", "$9"),
)

@Composable
fun ProductListScreenFixed(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val products = remember { mutableStateListOf(*fixedProducts.toTypedArray()) }
    val favorites = remember { mutableStateMapOf<Int, Boolean>() }

    // One delete path for both the swipe and the TalkBack action, with Undo in a snackbar.
    fun delete(product: Product) {
        val index = products.indexOf(product)
        if (index < 0) return
        products.removeAt(index)
        scope.launch {
            val result = snackbarHostState.showSnackbar(
                message = context.getString(R.string.fx_deleted, product.title),
                actionLabel = context.getString(R.string.fx_undo),
                duration = SnackbarDuration.Long
            )
            if (result == SnackbarResult.ActionPerformed) {
                products.add(index.coerceAtMost(products.size), product)
            }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            FixedTopBar(
                title = stringResource(R.string.fx_products_title),
                onBack = onBack
            ) {
                IconButton(onClick = { Toast.makeText(context, R.string.fx_search, Toast.LENGTH_SHORT).show() }) {
                    Icon(painterResource(R.drawable.ic_search), contentDescription = stringResource(R.string.fx_search))
                }
            }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) {
            itemsIndexed(products, key = { _, item -> item.id }) { index, product ->
                val dismissState = rememberSwipeToDismissBoxState()
                LaunchedEffect(dismissState.currentValue) {
                    if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) delete(product)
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
                            // Decorative: the delete action is exposed on the row itself.
                            Icon(painterResource(R.drawable.ic_delete), contentDescription = null, tint = Color.White)
                        }
                    }
                ) {
                    ProductRowFixed(
                        product = product,
                        index = index,
                        isFavorite = favorites[product.id] == true,
                        onOpen = { Toast.makeText(context, product.title, Toast.LENGTH_SHORT).show() },
                        onFavorite = { favorites[product.id] = favorites[product.id] != true },
                        onDelete = { delete(product) }
                    )
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun ProductRowFixed(
    product: Product,
    index: Int,
    isFavorite: Boolean,
    onOpen: () -> Unit,
    onFavorite: () -> Unit,
    onDelete: () -> Unit,
) {
    val favoriteLabel = stringResource(
        if (isFavorite) R.string.fx_remove_favorite else R.string.fx_add_favorite,
        product.title
    )
    val deleteLabel = stringResource(R.string.fx_delete)
    val inFavorites = stringResource(R.string.fx_in_favorites)

    // The whole row is one focus stop: "Coffee beans, Arabica, 1 kg, $24. Double-tap to open details."
    // Favorite and Delete are available from the TalkBack actions menu.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClickLabel = stringResource(R.string.fx_open_details), onClick = onOpen)
            .semantics {
                // LazyColumn reports the list size, but not each item's position: add it,
                // so TalkBack can say "3 of 5" (the exact words depend on TalkBack settings).
                collectionItemInfo = CollectionItemInfo(rowIndex = index, rowSpan = 1, columnIndex = 0, columnSpan = 1)
                if (isFavorite) stateDescription = inFavorites
                customActions = listOf(
                    CustomAccessibilityAction(favoriteLabel) { onFavorite(); true },
                    CustomAccessibilityAction(deleteLabel) { onDelete(); true },
                )
            }
            .padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.ic_bag),
            contentDescription = null, // decorative
            modifier = Modifier.size(40.dp)
        )
        Column(Modifier.weight(1f)) {
            Text(product.title, style = MaterialTheme.typography.bodyLarge)
            Text(
                product.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(product.price, style = MaterialTheme.typography.bodyLarge)
        // 48dp toggle for touch users; hidden from TalkBack because the row exposes it as an action.
        IconToggleButton(
            checked = isFavorite,
            onCheckedChange = { onFavorite() },
            modifier = Modifier.clearAndSetSemantics { }
        ) {
            Icon(
                painter = painterResource(if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border),
                contentDescription = null,
                tint = if (isFavorite) Color(0xFFE53935) else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
