package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme
import com.ideasprojects.cesar_londono_20250803.ui.viewmodel.BuildingViewModel
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.components.BuildingItem
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.components.AddBuildingDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuildingsScreen(
    buildingViewModel: BuildingViewModel = viewModel(),
    onBackClick: () -> Unit = {},
    onBuildingClick: (Building) -> Unit = {}
) {
    val buildings by buildingViewModel.buildings.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Edificios") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Building")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (showDialog) {
                AddBuildingDialog(
                    onDismiss = { showDialog = false },
                    onConfirm = { name, address ->
                        buildingViewModel.addBuilding(name, address)
                        showDialog = false
                    }
                )
            }

            if (buildings.isEmpty()) {
                EmptyBuildingsState()
            } else {
                BuildingsList(buildings = buildings, onBuildingClick = onBuildingClick)
            }
        }
    }
}

@Composable
fun EmptyBuildingsState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("No hay edificios registrados. Agrega uno.")
    }
}

@Composable
fun BuildingsList(buildings: List<Building>, onBuildingClick: (Building) -> Unit) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(buildings) { building ->
            BuildingItem(
                building = building,
                onClick = { onBuildingClick(building) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BuildingsScreenPreview() {
    Cesar_londono_20250803Theme {
        // This preview will be basic as it doesn't have a real ViewModel.
        // It will just show the empty state.
        BuildingsScreen()
    }
}
