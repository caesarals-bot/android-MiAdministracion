package com.ideasprojects.cesar_londono_20250803.ui.theme.screens.buildings.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.ui.theme.Cesar_londono_20250803Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuildingItem(
    building: Building,
    onClick: () -> Unit = {}
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = building.name, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = building.address, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BuildingItemPreview() {
    Cesar_londono_20250803Theme {
        BuildingItem(
            building = Building(
                id = 1,
                name = "Torres del Parque",
                address = "Av. Principal #123"
            ),
            onClick = { }
        )
    }
}
