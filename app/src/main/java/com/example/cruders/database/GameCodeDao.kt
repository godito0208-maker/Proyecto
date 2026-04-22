package com.example.cruders.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameCodeDao {
    @Query("SELECT * FROM game_codes")
    fun getAllCodes(): Flow<List<GameCodeEntity>>

    @Insert
    suspend fun insertCode(code: GameCodeEntity)
}