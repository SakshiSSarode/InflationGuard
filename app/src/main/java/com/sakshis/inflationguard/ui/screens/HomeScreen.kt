package com.sakshis.inflationguard.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sakshis.inflationguard.model.GroceryItem
import com.sakshis.inflationguard.viewmodel.GroceryViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: GroceryViewModel = viewModel()
) {
    val groceryItems by viewModel.groceryItems.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🧾 InflationGuard") }
            )
        }
    ) { padding ->  // <- This is the scaffold's content padding
        if (groceryItems.isEmpty()) {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding), // ✅ Use the padding here
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding) // ✅ Use the padding here too
            ) {
                items(groceryItems) { item ->
                    GroceryItemCard(item)
                }
            }
        }
    }
}


@Composable
fun GroceryItemCard(item: GroceryItem) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.name, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Local: ₹${item.localPrice}/${item.unit}")
            Text("Zepto: ₹${item.zeptoPrice}/${item.unit}")
            Text("Blinkit: ₹${item.blinkitPrice}/${item.unit}")
            Text("Instamart: ₹${item.instamartPrice}/${item.unit}")
        }
    }
}

//TODO ✅ 1. Design the Full UI Flow (Screen Structure)
//You already have:
//
//HomeScreen.kt (🧾 Dashboard for trending items, comparisons, etc.)
//
//Now plan and create the other major screens:
//
//Screen Name	Purpose
//ItemDetailScreen	View item prices and source breakdown (local vs online)
//AddLocalPriceScreen	Local vendor can submit price
//CompareScreen	Show price comparison by platform
//SearchScreen	Search groceries, brands, categories
//ProfileScreen	For user profile/settings
//SplashScreen & LoginScreen	If you want sign-in or splash