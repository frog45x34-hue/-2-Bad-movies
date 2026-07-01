package com.example.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val gameDao: GameDao) {
    val progressFlow: Flow<GameProgress?> = gameDao.getProgressFlow()
    val saveSlotsFlow: Flow<List<SaveSlot>> = gameDao.getSaveSlotsFlow()

    suspend fun getProgressOnce(): GameProgress? {
        return gameDao.getProgressOnce()
    }

    suspend fun updateProgress(chapter: Int, stepIndex: Int, choicesMadeJson: String, unlockedChaptersJson: String) {
        val existing = gameDao.getProgressOnce()
        val updatedChapters = if (existing != null) {
            // Merge unlocked chapters
            val unlockedSet = mutableSetOf<Int>()
            unlockedSet.addAll(parseUnlockedChapters(existing.unlockedChaptersJson))
            unlockedSet.add(chapter)
            unlockedSet.sorted().toString()
        } else {
            "[1]"
        }
        
        val progress = GameProgress(
            id = 1,
            currentChapter = chapter,
            currentStepIndex = stepIndex,
            choicesMadeJson = choicesMadeJson,
            unlockedChaptersJson = updatedChapters,
            lastUpdated = System.currentTimeMillis()
        )
        gameDao.saveProgress(progress)
    }

    suspend fun saveCurrentToSlot(label: String, chapter: Int, stepIndex: Int, choicesMadeJson: String) {
        val slot = SaveSlot(
            label = label,
            chapter = chapter,
            stepIndex = stepIndex,
            choicesMadeJson = choicesMadeJson
        )
        gameDao.insertSaveSlot(slot)
    }

    suspend fun deleteSlot(id: Int) {
        gameDao.deleteSaveSlot(id)
    }

    suspend fun resetProgress() {
        val progress = GameProgress(
            id = 1,
            currentChapter = 1,
            currentStepIndex = 0,
            choicesMadeJson = "{}",
            unlockedChaptersJson = "[1]"
        )
        gameDao.saveProgress(progress)
    }

    private fun parseUnlockedChapters(json: String): List<Int> {
        return try {
            json.removeSurrounding("[", "]")
                .split(",")
                .map { it.trim().toInt() }
        } catch (e: Exception) {
            listOf(1)
        }
    }
}
