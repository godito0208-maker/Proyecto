package com.example.cruders.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val gameId: Int,
    val title: String,
    val imageRes: Int,
    val format: String,
    val platform: String,
    val finalPrice: Double
)