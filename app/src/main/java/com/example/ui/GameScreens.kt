package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.SaveSlot
import com.example.model.ChoiceOption
import com.example.model.DialogueNode
import com.example.model.GameChapter
import com.example.model.ScriptProvider
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun getBackgroundForType(type: String): Int {
    return when (type) {
        "room" -> R.drawable.img_menu_cover_1782934296313
        "glove" -> R.drawable.img_chaos_glove_1782934309866
        "lady" -> R.drawable.img_serbian_lady_1782934322933
        "street" -> R.drawable.img_loop_street_1782934335176
        "vault" -> R.drawable.img_chaos_glove_1782934309866
        else -> R.drawable.img_menu_cover_1782934296313
    }
}

@Composable
fun MainMenuScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DeepSlate)
    ) {
        // Main Background Image
        Image(
            painter = painterResource(id = R.drawable.img_menu_cover_1782934296313),
            contentDescription = "Main Menu Cover",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Dark gradient overlay for typography readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            DeepSlate.copy(alpha = 0.5f),
                            DeepSlate.copy(alpha = 0.95f)
                        ),
                        startY = 100f
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .safeDrawingPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Title
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 40.dp)
            ) {
                Text(
                    text = "ИСТОРИЯ СЕРБСКОЙ ЛЕДИ 2",
                    color = CyberBlue,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.testTag("menu_main_title")
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Box(
                    modifier = Modifier
                        .background(CyberGreen.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                        .border(1.dp, CyberGreen.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "ЧАСЫ ХАОСА",
                        color = CyberGreen,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 4.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            // Menu Buttons
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 400.dp)
                    .padding(bottom = 30.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { viewModel.resumeGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = CyberBlue),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("btn_resume_game")
                ) {
                    Icon(
                        Icons.Default.PlayArrow, 
                        contentDescription = null, 
                        tint = DeepSlate,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "ПРОДОЛЖИТЬ ИГРУ",
                        color = DeepSlate,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }

                Button(
                    onClick = { viewModel.startNewGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkCard),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .border(1.dp, CyberBlue.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                        .testTag("btn_new_game")
                ) {
                    Icon(
                        Icons.Default.Refresh, 
                        contentDescription = null, 
                        tint = CyberBlue,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "НОВАЯ ИГРА",
                        color = BrightText,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = { viewModel.navigateTo(GameViewModel.Screen.ChapterSelect) },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkCard),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .border(1.dp, CyberGreen.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .testTag("btn_chapters")
                    ) {
                        Icon(
                            Icons.Default.List, 
                            contentDescription = null, 
                            tint = CyberGreen,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(
                            text = "ГЛАВЫ",
                            color = BrightText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }

                    Button(
                        onClick = { viewModel.navigateTo(GameViewModel.Screen.SaveLoad) },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkCard),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .border(1.dp, TextMuted.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .testTag("btn_saves")
                    ) {
                        Icon(
                            Icons.Default.Save, 
                            contentDescription = null, 
                            tint = TextMuted,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(
                            text = "ЗАГРУЗИТЬ",
                            color = BrightText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "© 2026 Chaos Game Studio. Leonid is wearing a mask.",
                    color = TextMuted,
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun ChapterSelectScreen(
    viewModel: GameViewModel,
    unlockedChapters: List<Int>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("ВЫБОР ГЛАВ", color = CyberBlue, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CyberBlue)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepSlate)
            )
        },
        containerColor = DeepSlate
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(ScriptProvider.chapters) { chapter ->
                val isUnlocked = unlockedChapters.contains(chapter.id)
                Card(
                    onClick = { if (isUnlocked) viewModel.jumpToChapter(chapter.id) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isUnlocked) DarkCard else DeepSlate.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("chapter_card_${chapter.id}")
                        .border(
                            1.dp,
                            if (isUnlocked) CyberBlue.copy(alpha = 0.5f) else TextMuted.copy(alpha = 0.15f),
                            RoundedCornerShape(12.dp)
                        ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = isUnlocked
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ГЛАВА ${chapter.id}",
                                color = if (isUnlocked) CyberGreen else TextMuted,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = chapter.title.substringAfter(": "),
                                color = if (isUnlocked) BrightText else TextMuted.copy(alpha = 0.5f),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        if (isUnlocked) {
                            Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = CyberBlue)
                        } else {
                            Icon(Icons.Default.Lock, contentDescription = "Locked", tint = TextMuted.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SaveLoadScreen(
    viewModel: GameViewModel,
    saveSlots: List<SaveSlot>,
    currentChapter: Int,
    currentStep: Int,
    choicesJson: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showSaveDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("СОХРАНЕНИЯ", color = CyberBlue, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CyberBlue)
                    }
                },
                actions = {
                    if (viewModel.currentScreen.value == GameViewModel.Screen.SaveLoad) {
                        IconButton(onClick = { showSaveDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = "Save Progress", tint = CyberGreen)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepSlate)
            )
        },
        containerColor = DeepSlate
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            if (saveSlots.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Default.Save,
                        contentDescription = null,
                        tint = TextMuted.copy(alpha = 0.4f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Нет созданных сохранений",
                        color = TextMuted,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Нажмите на '+' вверху, чтобы сохранить текущий прогресс",
                        color = TextMuted.copy(alpha = 0.6f),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(saveSlots) { slot ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkCard),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, CyberBlue.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = slot.label,
                                        color = BrightText,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { viewModel.deleteSaveSlot(slot.id) }
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = NeonRed)
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val date = Date(slot.timestamp)
                                    val sdf = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                                    Text(
                                        text = sdf.format(date),
                                        color = TextMuted,
                                        fontSize = 12.sp
                                    )
                                    
                                    Button(
                                        onClick = { viewModel.loadGameFromSlot(slot) },
                                        colors = ButtonDefaults.buttonColors(containerColor = CyberBlue),
                                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(36.dp)
                                    ) {
                                        Text("ЗАГРУЗИТЬ", color = DeepSlate, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (showSaveDialog) {
                AlertDialog(
                    onDismissRequest = { showSaveDialog = false },
                    title = { Text("Сохранить игру?", color = CyberBlue) },
                    text = { Text("Текущий игровой прогресс будет записан в новый слот сохранения.", color = BrightText) },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                val sdf = SimpleDateFormat("dd.MM HH:mm", Locale.getDefault())
                                val timeLabel = sdf.format(Date())
                                viewModel.saveGameToSlot(timeLabel)
                                showSaveDialog = false
                            }
                        ) {
                            Text("СОХРАНИТЬ", color = CyberGreen, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showSaveDialog = false }) {
                            Text("ОТМЕНА", color = TextMuted)
                        }
                    },
                    containerColor = DarkCard,
                    textContentColor = BrightText,
                    titleContentColor = CyberBlue
                )
            }
        }
    }
}

@Composable
fun GameplayScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val currentChapter = viewModel.getCurrentChapter()
    val currentStep = viewModel.getCurrentStepNode()
    val timerValue by viewModel.timerValue.collectAsState()
    val isTimerActive by viewModel.isTimerActive.collectAsState()

    var showMenuOverlay by remember { mutableStateOf(false) }

    if (currentChapter == null || currentStep == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = CyberBlue)
        }
        return
    }

    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DeepSlate)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = currentStep.choices == null,
                onClick = { viewModel.nextStep() }
            )
    ) {
        // BACKGROUND IMAGE with fade-in animation based on background resource
        val bgRes = getBackgroundForType(currentStep.imageType)
        
        // Render background
        CrossfadeImage(targetImageRes = bgRes)

        // Dark gradient overlay for bottom dialogue box readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.3f),
                            Color.Black.copy(alpha = 0.4f),
                            DeepSlate.copy(alpha = 0.9f)
                        ),
                        startY = 0f
                    )
                )
        )

        // GAMEPLAY SCREEN HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(GameViewModel.Screen.MainMenu) },
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .testTag("btn_back_home")
            ) {
                Icon(Icons.Default.Home, contentDescription = "Home Menu", tint = CyberBlue)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = "${currentChapter.title} - Шаг ${currentStep.stepId + 1}",
                    color = BrightText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            IconButton(
                onClick = { showMenuOverlay = true },
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .testTag("btn_game_menu_trigger")
            ) {
                Icon(Icons.Default.Menu, contentDescription = "Game Actions", tint = CyberGreen)
            }
        }

        // MIDDLE CONTENT: LEONID'S GAZE / EMOTIONS & TIMER
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .safeContentPadding(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Leonid's Gaze Indicator (If emotion text exists)
                if (currentStep.emotion != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(8.dp))
                            .border(1.dp, CyberBlue.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                Icons.Default.Visibility,
                                contentDescription = null,
                                tint = CyberBlue,
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(20.dp)
                            )
                            Column {
                                Text(
                                    text = "ВЗГЛЯД ЛЕОНИДА (ПОД МАСКОЙ)",
                                    color = CyberBlue,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace,
                                    letterSpacing = 1.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = currentStep.emotion,
                                    color = BrightText,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    fontStyle = FontStyle.Italic
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Time-limited glowing circular Timer (For Chapter 11 Bomb)
                if (isTimerActive) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .background(Color.Black.copy(alpha = 0.85f), RoundedCornerShape(16.dp))
                            .border(2.dp, NeonRed, RoundedCornerShape(16.dp))
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "ДО ДЕТОНАЦИИ БОМБЫ",
                            color = NeonRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Box(contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(
                                progress = { timerValue.toFloat() / 15f },
                                modifier = Modifier.size(80.dp),
                                color = NeonRed,
                                strokeWidth = 6.dp,
                                trackColor = Color.Red.copy(alpha = 0.15f)
                            )
                            Text(
                                text = String.format("00:%02d", timerValue),
                                color = BrightText,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }

        // BOTTOM DIALOGUE / CHOICES OVERLAY
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // CHOICES (IF ANY)
                if (currentStep.choices != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        currentStep.choices.forEachIndexed { idx, choice ->
                            Button(
                                onClick = { viewModel.selectChoice(choice) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (choice.id.contains("blue")) CyberGreen else if (choice.id.contains("red")) NeonRed else DarkCard
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .border(
                                        1.dp,
                                        if (choice.id.contains("blue")) CyberGreen else if (choice.id.contains("red")) NeonRed else CyberBlue.copy(alpha = 0.6f),
                                        RoundedCornerShape(10.dp)
                                    )
                                    .testTag("choice_btn_$idx")
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Start,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (choice.id.contains("blue") || choice.id.contains("red")) Icons.Default.FlashOn else Icons.Default.DoubleArrow,
                                        contentDescription = null,
                                        tint = if (choice.id.contains("blue") || choice.id.contains("red")) DeepSlate else CyberBlue,
                                        modifier = Modifier.padding(end = 12.dp)
                                    )
                                    Text(
                                        text = choice.text,
                                        color = if (choice.id.contains("blue") || choice.id.contains("red")) DeepSlate else BrightText,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        textAlign = TextAlign.Start
                                    )
                                }
                            }
                        }
                    }
                }

                // DIALOG BOX (TAP TO ADVANCE)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(DarkCard.copy(alpha = 0.95f))
                        .border(1.dp, CyberBlue.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .clickable(enabled = currentStep.choices == null) { viewModel.nextStep() }
                        .padding(16.dp)
                        .testTag("dialog_click_area")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .minHeightIn(100.dp)
                    ) {
                        // Speaker Label
                        if (currentStep.speaker != null) {
                            val speakerColor = when (currentStep.speaker) {
                                "Леонид" -> CyberBlue
                                "Босс" -> CyberGreen
                                "Пленный" -> NeonRed
                                "Даня" -> CyberBlue
                                else -> CyberGreen
                            }
                            
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(speakerColor, RoundedCornerShape(3.dp))
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = currentStep.speaker,
                                    color = speakerColor,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Black,
                                    fontFamily = FontFamily.Monospace,
                                    letterSpacing = 1.sp
                                )
                            }
                        } else {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(TextMuted, RoundedCornerShape(3.dp))
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "ОПИСАНИЕ",
                                    color = TextMuted,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace,
                                    letterSpacing = 2.sp
                                )
                            }
                        }

                        // Dialogue/Narration Text
                        Text(
                            text = currentStep.text,
                            color = BrightText,
                            fontSize = 15.sp,
                            lineHeight = 22.sp,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.fillMaxWidth().weight(1f, fill = false)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Next step indicator (If choices are null)
                        if (currentStep.choices == null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (currentStep.isEnding) "В МЕНЮ" else "НАЖМИТЕ ДЛЯ ПРОДОЛЖЕНИЯ",
                                    color = CyberBlue.copy(alpha = 0.8f),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace,
                                    letterSpacing = 1.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = CyberBlue,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // GAME OPTIONS OVERLAY DIALOG (QUICK ACTIONS)
        if (showMenuOverlay) {
            AlertDialog(
                onDismissRequest = { showMenuOverlay = false },
                title = { Text("ИГРОВОЕ МЕНЮ", color = CyberBlue, fontFamily = FontFamily.Monospace) },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                showMenuOverlay = false
                                viewModel.restartChapter()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = DarkCard),
                            modifier = Modifier.fillMaxWidth().border(1.dp, CyberBlue.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, tint = CyberBlue, modifier = Modifier.padding(end = 8.dp))
                            Text("ПЕРЕЗАПУСТИТЬ ГЛАВУ", color = BrightText)
                        }

                        Button(
                            onClick = {
                                showMenuOverlay = false
                                viewModel.navigateTo(GameViewModel.Screen.SaveLoad)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = DarkCard),
                            modifier = Modifier.fillMaxWidth().border(1.dp, CyberGreen.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                        ) {
                            Icon(Icons.Default.Save, contentDescription = null, tint = CyberGreen, modifier = Modifier.padding(end = 8.dp))
                            Text("СОХРАНИТЬ / ЗАГРУЗИТЬ", color = BrightText)
                        }

                        Button(
                            onClick = {
                                showMenuOverlay = false
                                viewModel.navigateTo(GameViewModel.Screen.MainMenu)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = NeonRed.copy(alpha = 0.15f)),
                            modifier = Modifier.fillMaxWidth().border(1.dp, NeonRed, RoundedCornerShape(8.dp))
                        ) {
                            Icon(Icons.Default.ExitToApp, contentDescription = null, tint = NeonRed, modifier = Modifier.padding(end = 8.dp))
                            Text("ВЫЙТИ В МЕНЮ", color = BrightText)
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showMenuOverlay = false }) {
                        Text("ЗАКРЫТЬ", color = CyberBlue)
                    }
                },
                containerColor = DeepSlate,
                titleContentColor = CyberBlue
            )
        }
    }
}

@Composable
fun CrossfadeImage(targetImageRes: Int) {
    Crossfade(
        targetState = targetImageRes,
        animationSpec = tween(durationMillis = 350),
        label = "BackgroundCrossfade"
    ) { resId ->
        Image(
            painter = painterResource(id = resId),
            contentDescription = "Visual Novel background scene",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

// Helper to provide a minimum height constraint in Compose easily
private fun Modifier.minHeightIn(minHeight: androidx.compose.ui.unit.Dp) = this.defaultMinSize(minHeight = minHeight)
