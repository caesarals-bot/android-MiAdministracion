package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme
import com.ideasprojects.cesar_londono_20250803.ui.viewmodel.VisitorViewModel
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components.VisitorItem
import com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components.AddVisitorDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuildingDetailScreen(
    building: Building,
    visitorViewModel: VisitorViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    val allVisitors by visitorViewModel.visitors.collectAsState()
    var showAddVisitorDialog by remember { mutableStateOf(false) }
    
    // Filter visitors for this specific building
    val buildingVisitors = allVisitors.filter { it.buildingId == building.id }

    // Load visitors when screen is displayed
    LaunchedEffect(Unit) {
        visitorViewModel.loadVisitors()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(building.name) },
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
            FloatingActionButton(onClick = { showAddVisitorDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Visitante")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (showAddVisitorDialog) {
                AddVisitorDialog(
                    buildings = listOf(building), // Only show this building as option
                    preselectedBuildingId = building.id, // Preseleccionar edificio actual
                    onDismiss = { showAddVisitorDialog = false },
                    onConfirm = { visitor ->
                        visitorViewModel.addVisitor(visitor)
                        showAddVisitorDialog = false
                    }
                )
            }

            // Building info card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = building.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = building.address,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Visitantes activos: ${buildingVisitors.count { it.exitDate == null }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Total de visitas: ${buildingVisitors.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Visitors section
            Text(
                text = "Visitantes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (buildingVisitors.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No hay visitantes registrados en este edificio.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.padding(horizontal = 16.dp)) {
                    items(buildingVisitors) { visitor ->
                        VisitorItem(
                            visitor = visitor,
                            buildingName = building.name,
                            onMarkExit = { visitorId ->
                                visitorViewModel.markVisitorExit(visitorId)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BuildingDetailScreenPreview() {
    Cesar_londono_20250803Theme {
        BuildingDetailScreen(
            building = Building(
                id = 1,
                name = "Torres del Parque",
                address = "Av. Principal #123"
            ),
            onBackClick = { }
        )
    }
}
