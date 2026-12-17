package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant
//adaptive layout
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.items

@Composable
fun MyPlantsScreen(
    plants: List<Plant>,
    onBackClick: () -> Unit,
    onPlantClick: (Int) -> Unit,
    onAddPlantClick: () -> Unit,
    useWideLayout: Boolean = false
){
    //determines the number of columns
    val columns = if (useWideLayout) 2 else 1
    Column(modifier = Modifier.fillMaxSize()
        .padding(16.dp)) {
        Text(text = "My Plants",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onAddPlantClick,
            modifier = Modifier.fillMaxWidth()
        ) {Text("Add New Plant") }
        Spacer(modifier = Modifier.height(16.dp))
        //displays plants in one or two columns
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(plants) { plant ->
                Card(
                    //uses the id to get plant details for a specific plant in db
                    onClick = { onPlantClick(plant.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = plant.name,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("Species: ${plant.species}")
                        Text("Location: ${plant.location}")
                        Text("Water every ${plant.wateringInterval} days")
                    }
                }
            }
        }
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to the dashboard")
        }
    }
}