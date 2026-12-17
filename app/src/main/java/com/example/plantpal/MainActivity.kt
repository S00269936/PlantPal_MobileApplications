package com.example.plantpal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.plantpal.screens.DashboardScreen
import com.example.plantpal.screens.MyPlantsScreen
import com.example.plantpal.ui.theme.PlantPalTheme
import com.example.plantpal.screens.PlantDetailsScreen
import com.example.plantpal.screens.PlantFormScreen
import com.example.plantpal.screens.CareScheduleScreen
import com.example.plantpal.screens.EnvironmentScreen
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
//background worker
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
//notifcations
import android.Manifest
import android.os.Build
import android.content.pm.PackageManager
//camera
import com.example.plantpal.screens.CameraScreen
//nav testing
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
//adaptive layouts
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

class MainActivity : ComponentActivity() {
    private val plantViewModel: PlantViewModel by viewModels()
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        //creates and sets a one time background watering check
        //update it's working :D
        super.onCreate(savedInstanceState)
        //checks if permissions for notifcations have alr been granted
        //allows forreminds to be sent through work manager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1
                )
            }
        }
        val wateringRequest = OneTimeWorkRequestBuilder<WateringBackgroundWorker>().build()
        WorkManager.getInstance(this).enqueue(wateringRequest)
        enableEdgeToEdge()
        setContent {
            PlantPalTheme {
                //calculates the available window size
                val windowSize = calculateWindowSizeClass(this)
                PlantPalApp(
                    plantViewModel = plantViewModel,
                    windowSize = windowSize.widthSizeClass
                )
            }
        }
    }
}

//separates navigation from main activity to allow for nav testing
@Composable
fun PlantPalApp(
    plantViewModel: PlantViewModel,
    navController: NavHostController = rememberNavController(),
    windowSize: WindowWidthSizeClass = WindowWidthSizeClass.Compact
) {
    val plants by plantViewModel.plants.collectAsStateWithLifecycle()
    //determines whether to display the wider layout
    val useWideLayout = when (windowSize) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium -> true
        WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") {
                DashboardScreen(
                    //pass the plants from MyPlantsScreen
                    plants = plants,
                    onMyPlantsClick = {
                        navController.navigate("myplants")
                    },
                    onScheduleClick = {
                        navController.navigate("careschedule")
                    },
                    onEnvironmentClick = {
                        navController.navigate("environment")
                    },
                    useWideLayout = useWideLayout
                )
            }
            composable("myplants") {
                MyPlantsScreen(
                    plants = plants, //passes list from viewmodel
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onPlantClick = { id ->
                        navController.navigate("plantdetails/$id")
                        //passes id to get specific plant deets
                    },
                    onAddPlantClick = {
                        navController.navigate("plantform")
                    },
                    useWideLayout = useWideLayout
                )
            }
            composable("plantdetails/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
                //will be plant id or null
                val plant = plants.find { it.id == id }
                if (plant != null) {
                    PlantDetailsScreen(
                        plant = plant,
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onEditClick = {
                            navController.navigate("editplant/${plant.id}")
                            //navigates to update plant
                        },
                        onDeleteClick = {
                            plantViewModel.deletePlant(plant)
                            navController.popBackStack()
                        },
                        onCameraClick = {
                            navController.navigate("camera/${plant.id}")
                        },
                        useWideLayout = useWideLayout
                    )
                }
            }
            composable("editplant/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
                val plant = plants.find { it.id == id }
                if (plant != null) {
                    PlantFormScreen(
                        plant = plant,
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onSaveClick = { name, species, location, wateringInterval ->
                            val updatedPlant = plant.copy(
                                name = name,
                                species = species,
                                location = location,
                                wateringInterval = wateringInterval
                            )
                            // copies the existing plant with the updated values
                            // while keeping its original ID.
                            plantViewModel.updatePlant(updatedPlant)
                            navController.popBackStack()
                        },
                        useWideLayout = useWideLayout
                    )
                }
            }
            composable("plantform") {
                PlantFormScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onSaveClick = { name, species, location, wateringInterval ->
                        plantViewModel.addPlant(name, species, location, wateringInterval)
                        navController.popBackStack()
                    },
                    useWideLayout = useWideLayout
                )
            }
            composable("careschedule") {
                CareScheduleScreen(
                    plants = plants,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onWateredClick = { plant ->
                        //updates plants last watered date and saves to db
                        val updatedPlant = plant.copy(
                            lastWatered = System.currentTimeMillis()
                        )
                        plantViewModel.updatePlant(updatedPlant)
                    },
                    useWideLayout = useWideLayout
                )
            }
            composable("environment") {
                EnvironmentScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    useWideLayout = useWideLayout
                )
            }
            //camera screen navigation
            composable("camera/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
                val plant = plants.find { it.id == id }
                if (plant != null) {
                    CameraScreen(
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onSavePhoto = { path ->
                            //updates the plant with the saved photo path
                            val updatedPlant = plant.copy(photoPath = path)
                            plantViewModel.updatePlant(updatedPlant)
                            navController.popBackStack()
                        },
                        useWideLayout = useWideLayout
                    )
                }
            }
        }
    }
}