package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

//calculating watering date
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//testing
import androidx.annotation.VisibleForTesting

//adaptive layout
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.items

@Composable
fun CareScheduleScreen(
    plants: List<Plant>,
    onBackClick: () -> Unit,
    onWateredClick: (Plant) -> Unit,
    useWideLayout: Boolean = false
) {
    //determines the number of columns
    val columns = if (useWideLayout) 2 else 1
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Care Schedule",
            style = MaterialTheme.typography.headlineMedium
        )
        Text("Upcoming watering tasks")
        //displays watering tasks in one or two columns
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(plants) { plant ->
                //calculates next watering by adding watering interval in miliseconds
                //to last watered time
                //86400000L = 24 hours
                val nextWatering = calculateNextWatering(plant.lastWatered, plant.wateringInterval)
                val currentTime = System.currentTimeMillis()
                val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = plant.name,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("Location: ${plant.location}")
                        Text("Water every ${plant.wateringInterval} days")
                        if (plant.lastWatered == 0L) {
                            Text("Not yet watered")
                        } else {
                            Text("Last watered: ${dateFormat.format(Date(plant.lastWatered))}")
                            Text("Next watering: ${dateFormat.format(Date(nextWatering))}")
                            if (currentTime >= nextWatering) {
                                Text("Watering required")
                            } else {
                                Text("Watering not yet required")
                            }
                        }
                        Button(
                            onClick = {onWateredClick(plant)},
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Mark as Watered")
                        }
                    }
                }
            }
        }
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Dashboard")
        }
    }
}
//calculates the next watering date
@VisibleForTesting
internal fun calculateNextWatering(lastWatered: Long, wateringInterval: Int): Long {
    return lastWatered + (wateringInterval * 86400000L)
}