package com.example.plantpal

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import data.Plant
import data.PlantPalDB
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlantViewModel(
    application: Application
) : AndroidViewModel(application) {
    // step 1 connect to the db
    private val database = PlantPalDB.getDatabase(application)
    private val plantDao = database.plantDao()

    //step2, create stateflow
    private val _plants = MutableStateFlow<List<Plant>>(emptyList())
    val plants: StateFlow<List<Plant>> = _plants.asStateFlow()

    //step 3, load plants
    init {
        loadPlants()
    }

    //step 4, read the plants from the db
    private fun loadPlants() {
        viewModelScope.launch {
            val savedPlants = plantDao.getAllPlants()
            _plants.value = savedPlants
        }
    }

    //add new plant
    fun addPlant(name: String, species: String, location: String, wateringInterval: Int) {
        if (name.isBlank() || species.isBlank() ||
            location.isBlank() || wateringInterval <= 0) return

        viewModelScope.launch {
            val newPlant = Plant(
                name = name.trim(),
                species = species.trim(),
                location = location.trim(),
                wateringInterval = wateringInterval
            )
            plantDao.insert(newPlant)
            _plants.value = plantDao.getAllPlants()
        }
    }

    //update plant
    fun updatePlant(plant: Plant) {
        viewModelScope.launch {
            plantDao.update(plant)
            _plants.value = plantDao.getAllPlants()
        }
    }

    // delete plant
    fun deletePlant(plant: Plant) {
        viewModelScope.launch {
            plantDao.delete(plant)
            _plants.value = plantDao.getAllPlants()
        }
    }
}