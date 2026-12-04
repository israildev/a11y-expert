package dev.a11yexpert.sample.fixed.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.a11yexpert.sample.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val tabTitles = listOf(R.string.fx_tab_all, R.string.fx_tab_coffee, R.string.fx_tab_tea)
private val sortTitles = listOf(R.string.fx_sort_popular, R.string.fx_sort_low, R.string.fx_sort_high)

private data class NavDestination(val label: Int, val icon: Int)

private val navDestinations = listOf(
    NavDestination(R.string.fx_nav_home, R.drawable.ic_home),
    NavDestination(R.string.fx_nav_search, R.drawable.ic_search),
    NavDestination(R.string.fx_nav_favorites, R.drawable.ic_favorite_border),
    NavDestination(R.string.fx_nav_cart, R.drawable.ic_bag),
)
private const val NEW_FAVORITES = 3

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreenFixed(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedNav by remember { mutableIntStateOf(0) }
    var showFilters by remember { mutableStateOf(false) }
    var inStockOnly by remember { mutableStateOf(false) }
    var sort by remember { mutableIntStateOf(0) }
    var loading by remember { mutableStateOf(false) }
    var results by remember { mutableStateOf(fixedResults(0, false)) }

    fun reload() {
        scope.launch {
            loading = true
            delay(1500)
            results = fixedResults(selectedTab, inStockOnly)
            loading = false
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            FixedTopBar(title = stringResource(R.string.fx_shop_title), onBack = onBack) {
                TextButton(onClick = { showFilters = true }) { Text(stringResource(R.string.fx_filters)) }
            }
        },
        bottomBar = {
            // Material navigation bar: visible labels, Tab-like selected state, badge with a description.
            NavigationBar(windowInsets = WindowInsets(0, 0, 0, 0)) {
                navDestinations.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = index == selectedNav,
                        onClick = { selectedNav = index },
                        icon = {
                            if (destination.label == R.string.fx_nav_favorites) {
                                val badgeText = pluralStringResource(R.plurals.fx_new_favorites, NEW_FAVORITES, NEW_FAVORITES)
                                BadgedBox(badge = {
                                    Badge(Modifier.semantics { contentDescription = badgeText }) {
                                        Text(NEW_FAVORITES.toString())
                                    }
                                }) {
                                    Icon(painterResource(destination.icon), contentDescription = null)
                                }
                            } else {
                                Icon(painterResource(destination.icon), contentDescription = null)
                            }
                        },
                        label = { Text(stringResource(destination.label)) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Material tabs: "Coffee, tab, 2 of 3, selected".
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                tabTitles.forEachIndexed { index, title ->
                    Tab(
                        selected = index == selectedTab,
                        onClick = {
                            selectedTab = index
                            reload()
                        },
                        text = { Text(stringResource(title)) }
                    )
                }
            }

            Row(
                modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 4.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Stays on screen and is a polite live region: "Loading products", then "3 results".
                Text(
                    text = if (loading) stringResource(R.string.fx_loading_products)
                    else pluralStringResource(R.plurals.fx_results, results.size, results.size),
                    modifier = Modifier
                        .weight(1f)
                        .semantics { liveRegion = LiveRegionMode.Polite }
                )
                TextButton(
                    enabled = !loading,
                    onClick = {
                        scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.fx_search_saved)) }
                    }
                ) { Text(stringResource(R.string.fx_save_search)) }
            }

            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (loading) {
                    val loadingLabel = stringResource(R.string.fx_loading_products)
                    CircularProgressIndicator(
                        Modifier
                            .align(Alignment.Center)
                            .semantics { contentDescription = loadingLabel }
                    )
                } else {
                    LazyColumn {
                        itemsIndexed(results) { index, item ->
                            // Position in the list: "Green tea, 2 of 6" (wording depends on TalkBack settings).
                            Text(
                                item,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .semantics {
                                        collectionItemInfo = CollectionItemInfo(
                                            rowIndex = index, rowSpan = 1, columnIndex = 0, columnSpan = 1
                                        )
                                    }
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showFilters) {
        // A real modal: separate window, background hidden from TalkBack, back gesture and scrim close it.
        ModalBottomSheet(
            onDismissRequest = { showFilters = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        stringResource(R.string.fx_filters),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .weight(1f)
                            .semantics { heading() }
                    )
                    IconButton(onClick = { showFilters = false }) {
                        Icon(painterResource(R.drawable.ic_close), contentDescription = stringResource(R.string.fx_close))
                    }
                }

                // Whole row is the switch: "Only in stock, switch, off".
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .toggleable(value = inStockOnly, role = Role.Switch, onValueChange = { inStockOnly = it }),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.fx_in_stock), modifier = Modifier.weight(1f))
                    Switch(checked = inStockOnly, onCheckedChange = null)
                }

                Text(
                    stringResource(R.string.fx_sort_by),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 4.dp)
                        .semantics { heading() }
                )
                // Radio group: "Popular, radio button, selected, 1 of 3".
                Column(Modifier.selectableGroup()) {
                    sortTitles.forEachIndexed { index, title ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .selectable(selected = index == sort, role = Role.RadioButton, onClick = { sort = index }),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = index == sort, onClick = null)
                            Spacer(Modifier.size(8.dp))
                            Text(stringResource(title))
                        }
                    }
                }

                Button(
                    onClick = {
                        showFilters = false
                        reload()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) { Text(stringResource(R.string.fx_apply)) }
            }
        }
    }
}

private fun fixedResults(tab: Int, inStockOnly: Boolean): List<String> {
    val all = when (tab) {
        1 -> listOf("Arabica beans", "Robusta beans", "Espresso blend", "Decaf beans")
        2 -> listOf("Green tea", "Black tea", "Oolong")
        else -> listOf("Arabica beans", "Green tea", "French press", "Milk frother", "Ceramic mug", "Oolong")
    }
    return if (inStockOnly) all.filterIndexed { i, _ -> i % 2 == 0 } else all
}
