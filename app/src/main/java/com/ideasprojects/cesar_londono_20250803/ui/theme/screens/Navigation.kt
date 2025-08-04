package com.ideasprojects.cesar_londono_20250803.ui.theme.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.Buildings
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.BuildingsScreen
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.home.Home

@Composable
fun Navigation() {
    val backStack = remember { mutableListOf<Any>(Home) }

    NavDisplay(
        backStack = backStack
    ) { key ->
        when (key) {
            is Home -> NavEntry(key) {
                Home(
                    onBuildingsClick = {
                        backStack.add(Buildings)
                    }
                )
            }
            is Buildings -> NavEntry(key) {
                BuildingsScreen(
                    onBackClick = { backStack.removeLast() },
                    onBuildingClick = { buildingId ->
                        // Handle building selection
                    },
                    onAddBuildingClick = {
                        // Handle add new building
                    }
                )
            }
            else -> NavEntry(Unit) {
                Text(text = "404")
            }
        }

    }
}