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
//allows scrolling
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun EnvironmentScreen(
    onBackClick: () -> Unit,
    useWideLayout: Boolean = false
) {
    // Retrieves the saved watering reminder preference.
    val context = LocalContext.current
    //gets access to the devices sensors
    val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    //stores the current x acceleration
    var movement by remember {
        mutableStateOf<Float?>(null)
    }
    var light by remember {
        //using float as i don't want 100 decimals
        mutableStateOf<Float?>(null)
    }
    //sets up the sensor listeners
    DisposableEffect(Unit) {
        //creates one listener for both sensors
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                //checks which sensor sent the reading
                when (event.sensor.type) {
                    Sensor.TYPE_ACCELEROMETER -> {
                        //stores movement value
                        movement = event.values[0]
                    }
                    Sensor.TYPE_LIGHT -> {
                        //storing the light value
                        light = event.values[0]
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
    //advice options for light levels
    val lightAdvice = when {
        light == null -> "Waiting for light reading."
        light!! < 100 -> "Low light. Place in a brighter area."
        light!! < 1000 -> "Goldilocks, this should be fine."
        else -> "Bright light. Gizmo doesn't like bright lights!."
    }
    //provides device positioning advice
    val movementAdvice = when {
        movement == null -> "Waiting for movement reading."
        movement!! > 3 || movement!! < -3 -> "Hold your phone level."
        else -> "This is fine."
    }
    val preferences = context.getSharedPreferences("plantpal_settings", Context.MODE_PRIVATE)
    var remindersEnabled by remember {
        mutableStateOf(preferences.getBoolean("reminders_enabled", true))
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Environment & Settings",
            style = MaterialTheme.typography.headlineMedium
        )
        //displays the sensor cards beside each other
        if (useWideLayout) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Light Sensor",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("Light level: ${light?.let { "$it lux" } ?: "Waiting for light reading"}")
                        Spacer(modifier = Modifier.height(8.dp))
                        //calls the advice from above
                        Text(lightAdvice)
                    }
                }
                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Motion Sensor",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("Accelerometer (X): ${movement?.let { "$it m/s²" } ?: "Waiting for movement"}")
                        Spacer(modifier = Modifier.height(8.dp))
                        //calls advice
                        Text(movementAdvice)
                    }
                }
            }
        } else {
            //displays the original compact layout
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Light Sensor",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text("Light level: ${light?.let { "$it lux" } ?: "Waiting for light reading"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    //calls the advice from above
                    Text(lightAdvice)
                }
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Motion Sensor",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text("Accelerometer (X): ${movement?.let { "$it m/s²" } ?: "Waiting for movement"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    //calls advice
                    Text(movementAdvice)
                }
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