package com.educacion.domangame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.educacion.domangame.ui.screens.GameScreen
import com.educacion.domangame.ui.screens.HomeScreen
import com.educacion.domangame.ui.screens.ResultsScreen
import com.educacion.domangame.ui.theme.DomanLearningAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DomanLearningAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }
    var currentChildName by remember { mutableStateOf("") }
    var gameResults by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    when (val screen = currentScreen) {
        is Screen.Home -> {
            HomeScreen(
                onStartGame = { name ->
                    currentChildName = name
                    currentScreen = Screen.Game
                }
            )
        }

        is Screen.Game -> {
            GameScreen(
                childName = currentChildName,
                onGameFinished = { correct, total ->
                    gameResults = Pair(correct, total)
                    currentScreen = Screen.Results
                }
            )
        }

        is Screen.Results -> {
            val (correct, total) = gameResults ?: Pair(0, 0)
            ResultsScreen(
                correctCount = correct,
                totalCount = total,
                onPlayAgain = {
                    currentScreen = Screen.Game
                },
                onExit = {
                    currentScreen = Screen.Home
                }
            )
        }
    }
}

sealed class Screen {
    object Home : Screen()
    object Game : Screen()
    object Results : Screen()
}