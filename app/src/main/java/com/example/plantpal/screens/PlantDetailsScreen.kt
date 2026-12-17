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
//allows scrolling
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun PlantDetailsScreen(
    plant: Plant,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCameraClick: () -> Unit,
    useWideLayout: Boolean = false
) {
    //decodes the image from the path or returns null
    val bitmap = remember(plant.photoPath) {
        plant.photoPath?.let { path ->
            BitmapFactory.decodeFile(path)
            //https://developer.android.com/reference/android/graphics/BitmapFactory
        }
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Plant Details",
            style = MaterialTheme.typography.headlineMedium
        )
        //displays the wider layout
        if (useWideLayout) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                //displays the saved photo if one exists
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Plant Photo",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.weight(1f)
                            .height(250.dp)
                    )
                }
                //displays plant details beside the photo
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = plant.name,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text("Species: ${plant.species}")
                            Text("Location: ${plant.location}")
                            Text("Watering: Every ${plant.wateringInterval} days")
                        }
                    }
                    //displays buttons beside each other
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        //navigates to the camera screen
                        Button(
                            onClick = onCameraClick,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Take Photo")
                        }
                        Button(
                            onClick = onEditClick,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Edit Plant")
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onDeleteClick,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Delete Plant")
                        }
                        Button(
                            onClick = onBackClick,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Back to My Plants")
                        }
                    }
                }
            }
        } else {
            //displays the original compact layout
            //displays the saved photo if one exists
            if (bitmap != null) {
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "Plant Photo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth()
                        .height(250.dp)
                )
            }
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = plant.name,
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
            ) {
                Text("Edit Plant")
            }
            Button(
                onClick = onDeleteClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Delete Plant")
            }
            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to My Plants")
            }
        }
    }
}