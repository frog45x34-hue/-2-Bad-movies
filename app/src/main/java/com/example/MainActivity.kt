package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val screen by viewModel.currentScreen.collectAsState()
                    val unlockedChapters by viewModel.unlockedChapters.collectAsState()
                    val saveSlots by viewModel.saveSlots.collectAsState()
                    val currentChapterId by viewModel.currentChapterId.collectAsState()
                    val currentStepIndex by viewModel.currentStepIndex.collectAsState()
                    val choicesMade by viewModel.choicesMade.collectAsState()

                    when (screen) {
                        GameViewModel.Screen.MainMenu -> {
                            MainMenuScreen(
                                viewModel = viewModel,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        GameViewModel.Screen.Gameplay -> {
                            GameplayScreen(
                                viewModel = viewModel,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        GameViewModel.Screen.ChapterSelect -> {
                            ChapterSelectScreen(
                                viewModel = viewModel,
                                unlockedChapters = unlockedChapters,
                                onBack = { viewModel.navigateTo(GameViewModel.Screen.MainMenu) },
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        GameViewModel.Screen.SaveLoad -> {
                            SaveLoadScreen(
                                viewModel = viewModel,
                                saveSlots = saveSlots,
                                currentChapter = currentChapterId,
                                currentStep = currentStepIndex,
                                choicesJson = choicesMade.toString(),
                                onBack = {
                                    // Go back to where we came from
                                    viewModel.navigateTo(GameViewModel.Screen.MainMenu)
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        else -> {
                            MainMenuScreen(
                                viewModel = viewModel,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}

