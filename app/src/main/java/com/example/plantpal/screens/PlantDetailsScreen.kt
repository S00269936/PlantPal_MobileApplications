package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.Plant
//display saved photo
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.remember

@Composable
fun PlantDetailsScreen(
    plant: Plant,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCameraClick: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Plant Details",
            style = MaterialTheme.typography.headlineMedium
        )
        //displays the saved photo if one exists
        plant.photoPath?.let { path ->
            val bitmap = remember(path) {
                BitmapFactory.decodeFile(path)
                //https://developer.android.com/reference/android/graphics/BitmapFactory
                //decodes the image from the path or return null
            }
            if (bitmap != null) {
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "Plant Photo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(text = plant.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Species: ${plant.species}")
                Text("Location: ${plant.location}")
                Text("Watering: Every ${plant.wateringInterval} days")
            }
        }
        //navigates to the camera screen
        Button(
            onClick = onCameraClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Take Photo")
        }
        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Edit Plant") }
        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Delete Plant") }
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to My Plants")
        }
    }
}