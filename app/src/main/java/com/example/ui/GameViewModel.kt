package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundSynthesizer
import com.example.data.GameDatabase
import com.example.data.GameProgress
import com.example.data.GameRepository
import com.example.data.SaveSlot
import com.example.model.ChoiceOption
import com.example.model.DialogueNode
import com.example.model.GameChapter
import com.example.model.ScriptProvider
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONObject

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: GameRepository
    val saveSlots: StateFlow<List<SaveSlot>>
    
    // UI Navigation States
    enum class Screen {
        MainMenu,
        Gameplay,
        ChapterSelect,
        SaveLoad,
        Journal
    }

    private val _currentScreen = MutableStateFlow(Screen.MainMenu)
    val currentScreen = _currentScreen.asStateFlow()

    // Active Game States
    private val _currentChapterId = MutableStateFlow(1)
    val currentChapterId = _currentChapterId.asStateFlow()

    private val _currentStepIndex = MutableStateFlow(0)
    val currentStepIndex = _currentStepIndex.asStateFlow()

    private val _choicesMade = MutableStateFlow<Map<String, String>>(emptyMap())
    val choicesMade = _choicesMade.asStateFlow()

    private val _unlockedChapters = MutableStateFlow<List<Int>>(listOf(1))
    val unlockedChapters = _unlockedChapters.asStateFlow()

    // Timer state for Chapter 11 bomb diffusal
    private val _timerValue = MutableStateFlow(15)
    val timerValue = _timerValue.asStateFlow()

    private val _isTimerActive = MutableStateFlow(false)
    val isTimerActive = _isTimerActive.asStateFlow()

    private var timerJob: Job? = null

    // Audio synthesizer
    private val soundSynthesizer = SoundSynthesizer()

    private var latestProgress: GameProgress? = null

    init {
        val database = GameDatabase.getDatabase(application)
        repository = GameRepository(database.gameDao())
        saveSlots = repository.saveSlotsFlow.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        // Listen for database progress updates
        viewModelScope.launch {
            repository.progressFlow.collect { progress ->
                latestProgress = progress
                if (progress != null) {
                    _unlockedChapters.value = parseUnlockedChapters(progress.unlockedChaptersJson)
                }
            }
        }
    }

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
        if (screen != Screen.Gameplay) {
            stopTimer()
        }
    }

    fun startNewGame() {
        _choicesMade.value = emptyMap()
        _currentChapterId.value = 1
        _currentStepIndex.value = 0
        _currentScreen.value = Screen.Gameplay
        
        viewModelScope.launch {
            repository.resetProgress()
            triggerStepSound(getCurrentStepNode())
        }
    }

    fun resumeGame() {
        val progress = latestProgress
        if (progress != null) {
            _currentChapterId.value = progress.currentChapter
            _currentStepIndex.value = progress.currentStepIndex
            _choicesMade.value = parseChoicesJson(progress.choicesMadeJson)
            _currentScreen.value = Screen.Gameplay
            triggerStepSound(getCurrentStepNode())
        } else {
            startNewGame()
        }
    }

    fun jumpToChapter(chapterId: Int) {
        _currentChapterId.value = chapterId
        _currentStepIndex.value = 0
        _currentScreen.value = Screen.Gameplay
        saveProgressToDb()
        triggerStepSound(getCurrentStepNode())
    }

    fun nextStep() {
        if (_isTimerActive.value) return // Block manual advancing if timer is ticking and choice is required!
        
        val chapter = getCurrentChapter() ?: return
        val currentStep = getCurrentStepNode() ?: return

        // Check if current step has a forced branch choice (requires user input, cannot tap past)
        if (currentStep.choices != null) return

        if (currentStep.nextStepOverride != null) {
            if (currentStep.nextStepOverride == 999) {
                // Advance to next chapter
                val nextChapterId = _currentChapterId.value + 1
                if (nextChapterId <= ScriptProvider.chapters.size) {
                    _currentChapterId.value = nextChapterId
                    _currentStepIndex.value = 0
                    saveProgressToDb()
                    triggerStepSound(getCurrentStepNode())
                } else {
                    // Game finished! Go back to main menu
                    _currentScreen.value = Screen.MainMenu
                }
            } else {
                // Override jump inside current chapter
                _currentStepIndex.value = currentStep.nextStepOverride
                saveProgressToDb()
                triggerStepSound(getCurrentStepNode())
            }
        } else {
            val nextIndex = _currentStepIndex.value + 1
            if (nextIndex < chapter.steps.size) {
                _currentStepIndex.value = nextIndex
                saveProgressToDb()
                triggerStepSound(getCurrentStepNode())
            } else {
                // Fallback to next chapter
                val nextChapterId = _currentChapterId.value + 1
                if (nextChapterId <= ScriptProvider.chapters.size) {
                    _currentChapterId.value = nextChapterId
                    _currentStepIndex.value = 0
                    saveProgressToDb()
                    triggerStepSound(getCurrentStepNode())
                } else {
                    _currentScreen.value = Screen.MainMenu
                }
            }
        }
    }

    fun selectChoice(choice: ChoiceOption) {
        stopTimer()
        
        // Save the selection
        val updatedChoices = _choicesMade.value.toMutableMap()
        val currentChapterKey = "chapter${_currentChapterId.value}"
        updatedChoices[currentChapterKey] = choice.id
        _choicesMade.value = updatedChoices

        // Advance to selected index
        _currentStepIndex.value = choice.nextStepId
        saveProgressToDb()
        triggerStepSound(getCurrentStepNode())
    }

    fun saveGameToSlot(slotLabel: String) {
        viewModelScope.launch {
            val choicesJson = JSONObject(_choicesMade.value).toString()
            val label = "Глава ${_currentChapterId.value} - ${getCurrentChapter()?.title?.substringAfter(": ") ?: ""} ($slotLabel)"
            repository.saveCurrentToSlot(
                label = label,
                chapter = _currentChapterId.value,
                stepIndex = _currentStepIndex.value,
                choicesMadeJson = choicesJson
            )
        }
    }

    fun loadGameFromSlot(slot: SaveSlot) {
        viewModelScope.launch {
            _currentChapterId.value = slot.chapter
            _currentStepIndex.value = slot.stepIndex
            _choicesMade.value = parseChoicesJson(slot.choicesMadeJson)
            _currentScreen.value = Screen.Gameplay
            saveProgressToDb()
            triggerStepSound(getCurrentStepNode())
        }
    }

    fun deleteSaveSlot(slotId: Int) {
        viewModelScope.launch {
            repository.deleteSlot(slotId)
        }
    }

    fun restartChapter() {
        stopTimer()
        _currentStepIndex.value = 0
        saveProgressToDb()
        triggerStepSound(getCurrentStepNode())
    }

    fun getCurrentChapter(): GameChapter? {
        return ScriptProvider.chapters.find { it.id == _currentChapterId.value }
    }

    fun getCurrentStepNode(): DialogueNode? {
        val chapter = getCurrentChapter() ?: return null
        val index = _currentStepIndex.value
        return if (index in chapter.steps.indices) chapter.steps[index] else null
    }

    private fun triggerStepSound(node: DialogueNode?) {
        val effect = node?.soundEffect ?: return
        when (effect) {
            "gunshot" -> soundSynthesizer.playGunshot()
            "bomb_tick" -> soundSynthesizer.playBombTick()
            "door_slam" -> soundSynthesizer.playDoorSlam()
            "final_chord" -> soundSynthesizer.playFinalChord()
        }
        
        // If timer is required for the new node, start it!
        if (node.isTimerRequired) {
            startBombTimer(node.timerSeconds)
        }
    }

    private fun startBombTimer(seconds: Int) {
        timerJob?.cancel()
        _timerValue.value = seconds
        _isTimerActive.value = true
        timerJob = viewModelScope.launch {
            var left = seconds
            while (left > 0) {
                delay(1000L)
                left--
                _timerValue.value = left
                soundSynthesizer.playBombTick()
            }
            _isTimerActive.value = false
            // Timeout -> transition to explosion death (step index 3 of Chapter 11)
            if (_currentChapterId.value == 11 && _currentStepIndex.value == 2) {
                _currentStepIndex.value = 3 // Explodes
                soundSynthesizer.playDoorSlam()
                saveProgressToDb()
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        _isTimerActive.value = false
    }

    private fun saveProgressToDb() {
        viewModelScope.launch {
            val choicesJson = JSONObject(_choicesMade.value).toString()
            val unlockedSet = _unlockedChapters.value.toMutableSet()
            unlockedSet.add(_currentChapterId.value)
            val unlockedJson = unlockedSet.sorted().toString()
            repository.updateProgress(_currentChapterId.value, _currentStepIndex.value, choicesJson, unlockedJson)
        }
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

    private fun parseChoicesJson(jsonStr: String): Map<String, String> {
        return try {
            val map = mutableMapOf<String, String>()
            val json = JSONObject(jsonStr)
            val keys = json.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                map[key] = json.getString(key)
            }
            map
        } catch (e: Exception) {
            emptyMap()
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}
