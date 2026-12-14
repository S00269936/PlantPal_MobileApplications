package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant

@Composable
fun DashboardScreen(
    plants: List<Plant>,
    onMyPlantsClick: () -> Unit,
    onScheduleClick: () -> Unit,
    onEnvironmentClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Welcome to PlantPal",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Manage your plants and watering schedules."
        )
        Card( //subject to change
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Total Plants",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "${plants.size}", //will get amount of plants saved in db
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
        Button(
            onClick = onMyPlantsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("My plants")
        }
        Button(
            onClick = onScheduleClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Care Schedule")
        }
        Button(
            onClick = onEnvironmentClick,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Environment & Settings") }
    }
}