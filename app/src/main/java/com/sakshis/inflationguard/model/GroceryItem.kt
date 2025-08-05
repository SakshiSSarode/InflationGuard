package com.sakshis.inflationguard.model


data class GroceryItem(
    val name: String,
    val localPrice: Double,
    val zeptoPrice: Double,
    val blinkitPrice: Double,
    val instamartPrice: Double,
    val unit: String
)
