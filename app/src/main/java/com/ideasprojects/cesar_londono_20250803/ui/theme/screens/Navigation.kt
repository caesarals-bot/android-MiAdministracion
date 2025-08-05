package com.ideasprojects.cesar_londono_20250803.ui.theme.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.BuildingsScreen
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.BuildingDetailScreen
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.home.Home
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.VisitorsScreen

sealed class Screen {
    object Home : Screen()
    object Buildings : Screen()
    object Visitors : Screen()
    data class BuildingDetail(val building: Building) : Screen()
}

@Composable
fun Navigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (currentScreen) {
        is Screen.Home -> {
            Home(
                onBuildingsClick = {
                    currentScreen = Screen.Buildings
                },
                onVisitorsClick = {
                    currentScreen = Screen.Visitors
                }
            )
        }
        is Screen.Buildings -> {
            BuildingsScreen(
                onBackClick = {
                    currentScreen = Screen.Home
                },
                onBuildingClick = { building ->
                    currentScreen = Screen.BuildingDetail(building)
                }
            )
        }
        is Screen.Visitors -> {
            VisitorsScreen(
                onBackClick = {
                    currentScreen = Screen.Home
                }
            )
        }
        is Screen.BuildingDetail -> {
            BuildingDetailScreen(
                building = (currentScreen as Screen.BuildingDetail).building,
                onBackClick = {
                    currentScreen = Screen.Buildings
                }
            )
        }
    }
}