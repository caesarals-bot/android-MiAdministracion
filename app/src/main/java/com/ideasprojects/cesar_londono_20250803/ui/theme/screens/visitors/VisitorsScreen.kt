package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors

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
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme
import com.ideasprojects.cesar_londono_20250803.ui.viewmodel.VisitorViewModel
import com.ideasprojects.cesar_londono_20250803.ui.viewmodel.BuildingViewModel
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components.VisitorItem
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components.AddVisitorDialog
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components.EditExitTimeDialog
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisitorsScreen(
    visitorViewModel: VisitorViewModel = viewModel(),
    buildingViewModel: BuildingViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    val visitors by visitorViewModel.visitors.collectAsState()
    val buildings by buildingViewModel.buildings.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var showEditExitDialog by remember { mutableStateOf(false) }
    var selectedVisitorForEdit by remember { mutableStateOf<Pair<Long, String?>?>(null) }
    
    // Snackbar state for confirmation messages
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Load visitors when screen is displayed
    LaunchedEffect(Unit) {
        visitorViewModel.loadVisitors()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Visitantes") },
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
                Icon(Icons.Default.Add, contentDescription = "Añadir Visitante")
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (showDialog) {
                AddVisitorDialog(
                    buildings = buildings,
                    onDismiss = { showDialog = false },
                    onConfirm = { visitor ->
                        visitorViewModel.addVisitor(visitor)
                        showDialog = false
                        // Show confirmation message
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "✅ Visitante ${visitor.name} ${visitor.lastName} registrado exitosamente",
                                withDismissAction = true
                            )
                        }
                    }
                )
            }

            if (showEditExitDialog) {
                EditExitTimeDialog(
                    currentExitTime = selectedVisitorForEdit?.second,
                    onDismiss = { 
                        showEditExitDialog = false
                        selectedVisitorForEdit = null
                    },
                    onConfirm = { exitTime ->
                        selectedVisitorForEdit?.let { (visitorId, _) ->
                            visitorViewModel.updateVisitorExitTimeManual(visitorId, exitTime)
                            showEditExitDialog = false
                            selectedVisitorForEdit = null
                            // Show confirmation message
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "✅ Hora de salida actualizada exitosamente",
                                    withDismissAction = true
                                )
                            }
                        }
                    }
                )
            }

            if (visitors.isEmpty()) {
                EmptyVisitorsState()
            } else {
                VisitorsList(
                    visitors = visitors, 
                    buildings = buildings,
                    onMarkExit = { visitorId ->
                        visitorViewModel.markVisitorExit(visitorId)
                        // Show exit confirmation
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "✅ Salida registrada exitosamente",
                                withDismissAction = true
                            )
                        }
                    },
                    onEditExit = { visitorId, exitTime ->
                        selectedVisitorForEdit = Pair(visitorId, exitTime)
                        showEditExitDialog = true
                    }
                )
            }
        }
    }
}

@Composable
fun EmptyVisitorsState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("No hay visitantes registrados. Agrega uno.")
    }
}

@Composable
fun VisitorsList(visitors: List<Visitor>, buildings: List<Building>, onMarkExit: (Long) -> Unit, onEditExit: (Long, String?) -> Unit) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(visitors) { visitor ->
            VisitorItem(
                visitor = visitor,
                buildingName = buildings.find { it.id == visitor.buildingId }?.name ?: "Edificio desconocido",
                onMarkExit = onMarkExit,
                onEditExit = onEditExit
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VisitorsScreenPreview() {
    Cesar_londono_20250803Theme {
        VisitorsScreen()
    }
}
