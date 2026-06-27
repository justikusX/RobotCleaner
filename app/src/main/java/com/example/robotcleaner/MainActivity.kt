package com.example.robotcleaner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.robotcleaner.ui.theme.RobotCleanerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RobotCleanerTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    RobotCleanerApp()
                }
            }
        }
    }
}

@Composable
fun RobotCleanerApp() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }

    when (currentScreen) {
        Screen.HOME -> HomeScreen(
            onGoToDetails = { currentScreen = Screen.DETAILS },
            onGoToSettings = { currentScreen = Screen.SETTINGS }
        )
        Screen.DETAILS -> DetailsScreen(
            onGoHome = { currentScreen = Screen.HOME },
            onGoToSettings = { currentScreen = Screen.SETTINGS }
        )
        Screen.SETTINGS -> SettingsScreen(
            onGoHome = { currentScreen = Screen.HOME }
        )
    }
}

enum class Screen { HOME, DETAILS, SETTINGS }