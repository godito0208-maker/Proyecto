package com.example.cruders.modelo

import androidx.annotation.DrawableRes

data class Game(
    val id: Int,
    val title: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    val category: String,
    val isOffer: Boolean = false
)