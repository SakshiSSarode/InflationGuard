package com.sakshis.inflationguard.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.sakshis.inflationguard.model.GroceryItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GroceryRepository(private val context: Context) {

    suspend fun getMockGroceryItems(): List<GroceryItem> = withContext(Dispatchers.IO) {
        val jsonString = context.assets.open("mock_prices.json")
            .bufferedReader()
            .use { it.readText() }

        val listType = object : TypeToken<List<GroceryItem>>() {}.type
        return@withContext Gson().fromJson(jsonString, listType)
    }
}
