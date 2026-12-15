package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
//reminder
import android.content.Context
import androidx.compose.ui.platform.LocalContext
//sensors
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

@Composable
fun EnvironmentScreen(
    onBackClick: () -> Unit
) {
    // Retrieves the saved watering reminder preference.
    val context = LocalContext.current
    //gets access to the devices sensors
    val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    //stores the latest sensor readings
    var movement by remember {
        mutableStateOf("Waiting...")
    }
    var light by remember {
        mutableStateOf("Waiting...")
    }
    //sets up the sensor listeners
    DisposableEffect(Unit) {
        //creates one listener for both sensors
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                //checks which sensor sent the reading
                when (event.sensor.type) {
                    Sensor.TYPE_ACCELEROMETER -> {
                        movement = "${event.values[0]} m/s²"
                    }
                    Sensor.TYPE_LIGHT -> {
                        light = "${event.values[0]} lux"
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        //registers the accelerometer
        manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.let { sensor ->
            manager.registerListener(
                listener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
        //registers the light sensor
        manager.getDefaultSensor(Sensor.TYPE_LIGHT)?.let { sensor ->
            manager.registerListener(
                listener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
        //stops listening when leaving the screen
        onDispose {
            manager.unregisterListener(listener)
        }
    }
    //sets up the sensor listeners
    DisposableEffect(Unit) {
        //creates one listener for both sensors
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                //checks which sensor sent the reading
                when (event.sensor.type) {
                    Sensor.TYPE_ACCELEROMETER -> {
                        movement = "${event.values[0]} m/s²"
                    }
                    Sensor.TYPE_LIGHT -> {
                        light = "${event.values[0]} lux"
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        //registers the accelerometer
        manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.let { sensor ->
            manager.registerListener(
                listener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
        //registers the light sensor
        manager.getDefaultSensor(Sensor.TYPE_LIGHT)?.let { sensor ->
            manager.registerListener(
                listener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
        //stops listening when leaving the screen
        onDispose {
            manager.unregisterListener(listener)
        }
    }
    val preferences = context.getSharedPreferences("plantpal_settings", Context.MODE_PRIVATE)
    var remindersEnabled by remember {
        mutableStateOf(preferences.getBoolean("reminders_enabled", true))
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Environment & Settings",
            style = MaterialTheme.typography.headlineMedium
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Light Sensor",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Light level: $light")
            }
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Motion Sensor",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Accelerometer (X): $movement")
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Watering reminders",
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = remindersEnabled,
                    onCheckedChange = {
                        remindersEnabled = it
                        //saves the reminder preference for future use.
                        preferences.edit()
                            .putBoolean("reminders_enabled", it)
                            .apply()
                    }
                )
            }
        }
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to dashboard")
        }
    }
}