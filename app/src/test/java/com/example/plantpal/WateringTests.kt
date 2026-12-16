package com.example.plantpal

import org.junit.Test
import org.junit.Assert.assertEquals
import com.example.plantpal.screens.calculateNextWatering

class WateringTests {
    //4/4 tests passed
    @Test
    fun calculateNextWatering_OneDay() {
        val lastWatered = 0L
        val wateringInterval = 1
        val expectedWatering = 86400000L
        val actualWatering = calculateNextWatering(lastWatered, wateringInterval)
        assertEquals(expectedWatering, actualWatering)
        //checks if expected result matches real result
    }
    @Test
    fun calculateNextWatering_SevenDays() {
        val lastWatered = 0L
        val wateringInterval = 7
        val expectedWatering = 604800000L
        val actualWatering = calculateNextWatering(lastWatered, wateringInterval)
        assertEquals(expectedWatering, actualWatering)
    }
    @Test
    fun calculateNextWatering_ExistingTimestamp() {
        val lastWatered = 86400000L
        val wateringInterval = 2
        val expectedWatering = 259200000L
        val actualWatering = calculateNextWatering(lastWatered, wateringInterval)
        assertEquals(expectedWatering, actualWatering)
    }
    //tests a large watering interval
    @Test
    fun calculateNextWatering_365Days() {
        val lastWatered = 0L
        val wateringInterval = 365
        val expectedWatering = 31536000000L
        val actualWatering = calculateNextWatering(lastWatered, wateringInterval)
        assertEquals(expectedWatering, actualWatering)
    }
}