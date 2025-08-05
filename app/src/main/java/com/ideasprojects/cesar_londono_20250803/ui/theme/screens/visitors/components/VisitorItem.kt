package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme

@Composable
fun VisitorItem(
    visitor: Visitor,
    buildingName: String,
    onMarkExit: (Long) -> Unit = { _ -> },
    onEditExit: (Long, String?) -> Unit = { _, _ -> }
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${visitor.name} ${visitor.lastName}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "RUT: ${visitor.rut}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Spacer(modifier = Modifier.height(2.dp))
                    
                    Text(
                        text = "Edificio: $buildingName",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Spacer(modifier = Modifier.height(2.dp))
                    
                    Text(
                        text = "Departamento: ${visitor.department}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Status and buttons
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = if (visitor.exitDate != null) "Salió" else "En visita",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (visitor.exitDate != null) 
                            MaterialTheme.colorScheme.outline 
                        else 
                            MaterialTheme.colorScheme.primary
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    if (visitor.exitDate == null) {
                        // Show "Mark Exit" button for active visitors
                        Button(
                            onClick = { onMarkExit(visitor.id) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary
                            ),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text(
                                text = "Marcar Salida",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    } else {
                        // Show "Edit Exit" button for visitors who already left
                        Button(
                            onClick = { onEditExit(visitor.id, visitor.exitDate) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.tertiary
                            ),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text(
                                text = "Editar Salida",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row {
                Text(
                    text = "Entrada: ${visitor.entryDate}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                visitor.exitDate?.let { exitDate ->
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Salida: $exitDate",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VisitorItemPreview() {
    Cesar_londono_20250803Theme {
        Column {
            VisitorItem(
                visitor = Visitor(
                    id = 1,
                    rut = "12.345.678-9",
                    name = "Juan",
                    lastName = "Pérez",
                    buildingId = 1,
                    entryDate = "2025-01-05 10:30",
                    exitDate = null,
                    department = "Departamento 1"
                ),
                buildingName = "Torres del Parque",
                onMarkExit = { _ -> },
                onEditExit = { _, _ -> }
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            VisitorItem(
                visitor = Visitor(
                    id = 2,
                    rut = "98.765.432-1",
                    name = "María",
                    lastName = "González",
                    buildingId = 1,
                    entryDate = "2025-01-05 09:15",
                    exitDate = "2025-01-05 11:45",
                    department = "Departamento 2"
                ),
                buildingName = "Condominio Las Brisas",
                onMarkExit = { _ -> },
                onEditExit = { _, _ -> }
            )
        }
    }
}
