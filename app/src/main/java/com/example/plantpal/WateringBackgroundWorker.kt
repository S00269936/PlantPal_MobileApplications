package com.example.plantpal

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import data.PlantPalDB

//notifs
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat

//this class will check plant watering requirements in background
//gets all plants from the db during the check
class WateringBackgroundWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        //get the preferences for reminders
        val preferences = applicationContext.getSharedPreferences(
            "plantpal_settings",
            Context.MODE_PRIVATE
        )
        val remindersEnabled = preferences.getBoolean("reminders_enabled", true)
        if (!remindersEnabled) {
            Log.d("WateringWorker", "Watering reminders disabled")
            return Result.success()
        }
        val database = PlantPalDB.getDatabase(applicationContext)
        val plantDao = database.plantDao()
        val plants = plantDao.getAllPlants()
        //gets date and time in miliseconds
        val currentTime = System.currentTimeMillis()
        Log.d("WateringWorker", "Total plants: ${plants.size}")
        for (plant in plants) {
            val nextWatering = plant.lastWatered + (plant.wateringInterval * 86400000L)
            //checks if plant is watered
            if (plant.lastWatered == 0L || currentTime >= nextWatering) {
                Log.d("WateringWorker", "${plant.name} requires watering")
                //send notif
                sendNotification(plant.name, plant.id)
            } else {
                Log.d("WateringWorker", "${plant.name} does not require watering")
            }
        }
        return Result.success()
    }
    //this function creates and sends notofications for watering reminders
    //based on same notif approach from unit 7 code labs
    //https://developer.android.com/codelabs/basic-android-kotlin-compose-workmanager#7
    //https://developer.android.com/develop/ui/compose/notifications/create-notification
    private fun sendNotification(plantName: String, plantId: Int) {
        val channelId = "watering_reminders"
        val notificationManager = applicationContext.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager
        //android 8 and above require notfis to use a channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            //creates a channel just for watering reminder
            val channel = NotificationChannel(
                channelId,
                "Watering Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }
        //creates the notif using the plants name
        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("PlantPal Watering Reminder")
            .setContentText("$plantName requires watering")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        //uses plant id to ensure that the specific plant gets it's notif
        notificationManager.notify(plantId, notification)
    }
}