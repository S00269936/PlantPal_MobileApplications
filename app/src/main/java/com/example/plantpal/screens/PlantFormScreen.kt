package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun PlantFormScreen(
    onBackClick: () -> Unit,
    onSaveClick: (String, String, String, Int) -> Unit,
    //name, species, location, watering interval
    plant: Plant? = null, //adding / editing a plant
    useWideLayout: Boolean = false
) {
    var name by rememberSaveable { mutableStateOf(plant?.name ?: "") }
    var species by rememberSaveable { mutableStateOf(plant?.species ?: "") }
    var location by rememberSaveable { mutableStateOf(plant?.location ?: "") }
    var wateringInterval by rememberSaveable { mutableStateOf(plant?.wateringInterval?.toString() ?: "") }
    //auto populates form with plant details, will also save (hopefully) on rotation
    //checks if all fields are valid
    val isValid = name.isNotBlank() &&
            species.isNotBlank() &&
            location.isNotBlank() &&
            (wateringInterval.toIntOrNull() ?: 0) > 0
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = if (plant == null) "Add Plant" else "Edit Plant",
            style = MaterialTheme.typography.headlineMedium
        )
        //displays the wider layout
        if (useWideLayout) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name, onValueChange = { name = it },
                    label = { Text("Plant Name") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = species, onValueChange = { species = it },
                    label = { Text("Species") },
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = location, onValueChange = { location = it },
                    label = { Text("Location") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = wateringInterval, onValueChange = { wateringInterval = it },
                    label = { Text("Watering Interval (Days)") },
                    modifier = Modifier.weight(1f)
                )
            }
            //displays buttons beside each other
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = {
                        onSaveClick(name, species, location, wateringInterval.toInt())
                    },
                    enabled = isValid,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (plant == null) "Save Plant" else "Update Plant")
                }
                Button(
                    onClick = onBackClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
            }
        } else {
            //displays the original compact layout
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Plant Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = species, onValueChange = { species = it },
                label = { Text("Species") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = location, onValueChange = { location = it },
                label = { Text("Location") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = wateringInterval, onValueChange = { wateringInterval = it },
                label = { Text("Watering Interval (Days)") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    onSaveClick(name, species, location, wateringInterval.toInt())
                },
                enabled = isValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (plant == null) "Save Plant" else "Update Plant")
            }
            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancel")
            }
        }
    }
}