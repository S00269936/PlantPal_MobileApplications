package com.example.plantpal

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import data.PlantPalDB

//this class will check plant watering requirements in background
//gets all plants from the db during the check
class WateringBackgroundWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        val database = PlantPalDB.getDatabase(applicationContext)
        val plantDao = database.plantDao()
        val plants = plantDao.getAllPlants()
        Log.d("WateringWorker", "Total plants: ${plants.size}")
        for (plant in plants) {
            Log.d("WateringWorker", "Plant: ${plant.name}")
        }
        return Result.success()
    }
}