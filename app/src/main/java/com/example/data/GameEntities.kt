package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_progress")
data class GameProgress(
    @PrimaryKey val id: Int = 1, // Singleton current progress state
    val currentChapter: Int = 1,
    val currentStepIndex: Int = 0,
    val choicesMadeJson: String = "{}", // e.g., {"chapter3":"verbal"}
    val unlockedChaptersJson: String = "[1]", // Chapters player has unlocked, e.g., [1,2]
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "save_slots")
data class SaveSlot(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val label: String, // e.g. "Глава 3 - Подвал - 12:30"
    val chapter: Int,
    val stepIndex: Int,
    val choicesMadeJson: String,
    val timestamp: Long = System.currentTimeMillis()
)
