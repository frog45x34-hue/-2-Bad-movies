package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    @Query("SELECT * FROM game_progress WHERE id = 1 LIMIT 1")
    fun getProgressFlow(): Flow<GameProgress?>

    @Query("SELECT * FROM game_progress WHERE id = 1 LIMIT 1")
    suspend fun getProgressOnce(): GameProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: GameProgress)

    @Query("SELECT * FROM save_slots ORDER BY timestamp DESC")
    fun getSaveSlotsFlow(): Flow<List<SaveSlot>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSaveSlot(slot: SaveSlot)

    @Query("DELETE FROM save_slots WHERE id = :id")
    suspend fun deleteSaveSlot(id: Int)
}
