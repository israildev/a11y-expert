package dev.a11yexpert.sample.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.a11yexpert.sample.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val tabs = listOf("All", "Coffee", "Tea")
private val sortOptions = listOf("Popular", "Price: low to high", "Price: high to low")
private val navIcons = listOf(R.drawable.ic_home, R.drawable.ic_search, R.drawable.ic_favorite_border, R.drawable.ic_bag)

@Composable
fun ShopScreen(onBack: () -> Unit) {
    val scope = rememberCoroutineScope()
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedNav by remember { mutableIntStateOf(0) }
    var showFilters by remember { mutableStateOf(false) }
    var inStockOnly by remember { mutableStateOf(false) }
    var sort by remember { mutableStateOf(sortOptions.first()) }
    var loading by remember { mutableStateOf(false) }
    var results by remember { mutableStateOf(fakeResults(0, false)) }
    var savedBanner by remember { mutableStateOf(false) }

    fun reload() {
        scope.launch {
            loading = true
            delay(1500)
            results = fakeResults(selectedTab, inStockOnly)
            loading = false
        }
    }

    LaunchedEffect(savedBanner) {
        if (savedBanner) {
            delay(2000)
            savedBanner = false
        }
    }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Shop", fontSize = 22.sp, modifier = Modifier.weight(1f))
                Text(
                    "Filters",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clickable { showFilters = true }
                        .padding(8.dp)
                )
            }

            Row(Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, title ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                selectedTab = index
                                reload()
                            },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            title,
                            fontWeight = if (index == selectedTab) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.padding(12.dp)
                        )
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(2.dp)
                                .background(if (index == selectedTab) MaterialTheme.colorScheme.primary else Color.Transparent)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (loading) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                } else {
                    Column {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${results.size} results", modifier = Modifier.weight(1f))
                            TextButton(onClick = { savedBanner = true }) { Text("Save search") }
                        }
                        LazyColumn {
                            items(results) { item ->
                                Text(item, modifier = Modifier.padding(16.dp))
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                navIcons.forEachIndexed { index, icon ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { selectedNav = index },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(icon),
                            contentDescription = null,
                            tint = if (index == selectedNav) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (index == 2) {
                            Box(
                                modifier = Modifier
                                    .padding(start = 20.dp, bottom = 20.dp)
                                    .size(16.dp)
                                    .background(MaterialTheme.colorScheme.error, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("3", fontSize = 10.sp, color = MaterialTheme.colorScheme.onError)
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(savedBanner, modifier = Modifier.align(Alignment.TopCenter)) {
            Text(
                "Search saved",
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            )
        }

        if (showFilters) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable { showFilters = false }
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .padding(16.dp)
            ) {
                Box(
                    Modifier
                        .align(Alignment.CenterHorizontally)
                        .size(width = 32.dp, height = 4.dp)
                        .background(MaterialTheme.colorScheme.outline, RoundedCornerShape(2.dp))
                )
                Text("Filters", fontSize = 20.sp, modifier = Modifier.padding(vertical = 12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Only in stock", modifier = Modifier.weight(1f))
                    Switch(checked = inStockOnly, onCheckedChange = { inStockOnly = it })
                }

                Text("Sort by", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
                sortOptions.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { sort = option }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                            if (option == sort) {
                                Icon(painterResource(R.drawable.ic_check), contentDescription = null)
                            }
                        }
                        Spacer(Modifier.size(8.dp))
                        Text(option)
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
                ) { Text("Apply") }
            }
        }
    }
}

private fun fakeResults(tab: Int, inStockOnly: Boolean): List<String> {
    val all = when (tab) {
        1 -> listOf("Arabica beans", "Robusta beans", "Espresso blend", "Decaf beans")
        2 -> listOf("Green tea", "Black tea", "Oolong")
        else -> listOf("Arabica beans", "Green tea", "French press", "Milk frother", "Ceramic mug", "Oolong")
    }
    return if (inStockOnly) all.filterIndexed { i, _ -> i % 2 == 0 } else all
}
