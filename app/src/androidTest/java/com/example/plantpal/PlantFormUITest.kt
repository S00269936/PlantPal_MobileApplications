package com.example.plantpal

import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import com.example.plantpal.screens.PlantFormScreen
import com.example.plantpal.ui.theme.PlantPalTheme
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled

class PlantFormUITest {
    @get:Rule
    val composeTestRule = createComposeRule()
    //creates testing environment
    //tests valid plant information
    @Test
    fun plantForm_ValidInput() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Plant Name").performTextInput("Rosaline")
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Watering Interval (Days)").performTextInput("7")
        composeTestRule.onNodeWithText("Save Plant").assertIsEnabled()
    }
    //tests a watering interval of zero
    @Test
    fun plantForm_ZeroDays() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Plant Name").performTextInput("Rosaline")
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Watering Interval (Days)").performTextInput("0")
        composeTestRule.onNodeWithText("Save Plant").assertIsNotEnabled()
    }
    //tests a negative watering interval
    @Test
    fun plantForm_NegativeDays() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Plant Name").performTextInput("Rosaline")
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Watering Interval (Days)").performTextInput("-1")
        composeTestRule.onNodeWithText("Save Plant").assertIsNotEnabled()
    }
    //tests an empty plant name
    @Test
    fun plantForm_EmptyName() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Watering Interval (Days)").performTextInput("7")
        composeTestRule.onNodeWithText("Save Plant").assertIsNotEnabled()
    }
    //tests an empty watering interval
    @Test
    fun plantForm_EmptyInterval() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Plant Name").performTextInput("Rosaline")
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Save Plant").assertIsNotEnabled()
    }
    //tests a non-numeric watering interval
    @Test
    fun plantForm_InvalidInterval() {
        composeTestRule.setContent {
            PlantPalTheme {
                PlantFormScreen(
                    onBackClick = {},
                    onSaveClick = { _, _, _, _ -> }
                )
            }
        }
        composeTestRule.onNodeWithText("Plant Name").performTextInput("Rosaline")
        composeTestRule.onNodeWithText("Species").performTextInput("Rose")
        composeTestRule.onNodeWithText("Location").performTextInput("Kitchen")
        composeTestRule.onNodeWithText("Watering Interval (Days)").performTextInput("abc")
        composeTestRule.onNodeWithText("Save Plant").assertIsNotEnabled()
    }
}