package com.example.cruders.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_codes")
data class GameCodeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val gameTitle: String,
    val code: String
)