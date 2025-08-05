package com.sakshis.inflationguard.viewmodel

import com.sakshis.inflationguard.model.GroceryItem


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sakshis.inflationguard.repository.GroceryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GroceryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GroceryRepository(application) // ✅ Pass context here

    private val _groceryItems = MutableStateFlow<List<GroceryItem>>(emptyList())
    val groceryItems: StateFlow<List<GroceryItem>> = _groceryItems

    init {
        fetchGroceryData()
    }

    private fun fetchGroceryData() {
        viewModelScope.launch {
            val items = repository.getMockGroceryItems() // ✅ Now no need to pass context
            _groceryItems.value = items
        }
    }
}
