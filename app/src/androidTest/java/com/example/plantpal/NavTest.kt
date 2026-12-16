package com.example.plantpal

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.testing.TestNavHostController
import org.junit.Rule
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.ComposeNavigator
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertEquals
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.plantpal.ui.theme.PlantPalTheme

class NavTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()
    private lateinit var navController: TestNavHostController
    //sets up the navigation controller before each test
    @Before
    fun setupNavHost() {
        val plantViewModel = PlantViewModel(composeTestRule.activity.application)
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current)
            navController.navigatorProvider.addNavigator(ComposeNavigator())
            PlantPalTheme {
                PlantPalApp(
                    plantViewModel = plantViewModel,
                    navController = navController
                )
            }
        }
    }
    //checks if the app starts on the dashboard
    @Test
    fun navTest_StartDestination() {
        composeTestRule.runOnIdle {
            assertEquals("dashboard", navController.currentBackStackEntry?.destination?.route)
        }
    }
    //tests navigation from dashboard to my plants
    @Test
    fun navTest_MyPlants() {
        composeTestRule.onNodeWithText("My plants", ignoreCase = true).performClick()
        composeTestRule.runOnIdle {
            assertEquals("myplants", navController.currentBackStackEntry?.destination?.route)
        }
    }
    //tests navigation from dashboard to care schedule
    @Test
    fun navTest_CareSchedule() {
        composeTestRule.onNodeWithText("Care Schedule").performClick()
        composeTestRule.runOnIdle {
            assertEquals("careschedule", navController.currentBackStackEntry?.destination?.route)
        }
    }
    //tests navigation from dashboard to environment
    @Test
    fun navTest_Environment() {
        composeTestRule.onNodeWithText("Environment & Settings").performClick()
        composeTestRule.runOnIdle {
            assertEquals("environment", navController.currentBackStackEntry?.destination?.route)
        }
    }
    //tests navigation from my plants to add plant
    @Test
    fun navTest_AddPlant() {
        composeTestRule.onNodeWithText("My plants", ignoreCase = true).performClick()
        composeTestRule.onNodeWithText("Add New Plant").performClick()
        composeTestRule.runOnIdle {
            assertEquals("plantform", navController.currentBackStackEntry?.destination?.route)
        }
    }
    //tests navigation back to the dashboard
    @Test
    fun navTest_BackToDashboard() {
        composeTestRule.onNodeWithText("My plants", ignoreCase = true).performClick()
        composeTestRule.onNodeWithText("Back to the dashboard", ignoreCase = true).performClick()
        composeTestRule.runOnIdle {
            assertEquals("dashboard", navController.currentBackStackEntry?.destination?.route)
        }
    }
}