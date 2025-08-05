package com.ideasprojects.cesar_londono_20250803.ui.theme.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.BuildingsScreen
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.home.Home

sealed class Screen {
    object Home : Screen()
    object Buildings : Screen()
}

@Composable
fun Navigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (currentScreen) {
        is Screen.Home -> {
            Home(
                onBuildingsClick = {
                    println("DEBUG: Navegando a Buildings")
                    currentScreen = Screen.Buildings
                }
            )
        }
        is Screen.Buildings -> {
            BuildingsScreen(
                onBackClick = {
                    println("DEBUG: Regresando a Home")
                    currentScreen = Screen.Home
                }
            )
        }
    }
}