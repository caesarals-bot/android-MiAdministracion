package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.visitors.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun EditExitTimeDialog(
    currentExitTime: String?,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var exitDate by remember { 
        mutableStateOf(
            currentExitTime ?: SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        ) 
    }
    var exitTime by remember { 
        mutableStateOf(
            if (currentExitTime != null) {
                // Extract time from existing datetime
                try {
                    val parts = currentExitTime.split(" ")
                    if (parts.size >= 2) parts[1] else "00:00"
                } catch (e: Exception) {
                    "00:00"
                }
            } else {
                SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            }
        ) 
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Hora de Salida") },
        text = {
            Column {
                Text(
                    text = "Ingrese la fecha y hora de salida del visitante:",
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = exitDate,
                    onValueChange = { exitDate = it },
                    label = { Text("Fecha (YYYY-MM-DD)") },
                    placeholder = { Text("2025-01-05") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                OutlinedTextField(
                    value = exitTime,
                    onValueChange = { exitTime = it },
                    label = { Text("Hora (HH:MM)") },
                    placeholder = { Text("14:30") },
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Formato: Fecha YYYY-MM-DD, Hora HH:MM (24 horas)",
                    style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                    color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    // Validate and combine date and time
                    val combinedDateTime = "$exitDate $exitTime"
                    if (isValidDateTime(exitDate, exitTime)) {
                        onConfirm(combinedDateTime)
                    }
                },
                enabled = exitDate.isNotBlank() && exitTime.isNotBlank() && isValidDateTime(exitDate, exitTime)
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

private fun isValidDateTime(date: String, time: String): Boolean {
    return try {
        // Validate date format
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        dateFormat.isLenient = false
        dateFormat.parse(date)
        
        // Validate time format
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        timeFormat.isLenient = false
        timeFormat.parse(time)
        
        true
    } catch (e: Exception) {
        false
    }
}

@Preview(showBackground = true)
@Composable
fun EditExitTimeDialogPreview() {
    Cesar_londono_20250803Theme {
        EditExitTimeDialog(
            currentExitTime = "2025-01-05 14:30",
            onDismiss = { },
            onConfirm = { }
        )
    }
}
