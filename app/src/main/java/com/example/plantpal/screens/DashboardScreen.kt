package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant
//allows the screen to scroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun DashboardScreen(
    plants: List<Plant>,
    onMyPlantsClick: () -> Unit,
    onScheduleClick: () -> Unit,
    onEnvironmentClick: () -> Unit,
    useWideLayout: Boolean = false
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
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
        //displays the wider layout
        if (useWideLayout) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f)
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
                //displays navigation buttons beside the plant count
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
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
                    ) {
                        Text("Environment & Settings")
                    }
                }
            }
        } else {
            //displays the original compact layout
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
            ) {
                Text("Environment & Settings")
            }
        }
    }
}