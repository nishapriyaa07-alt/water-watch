package com.example.waterwatch

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.waterwatch.domain.model.SupplyStatus
import com.example.waterwatch.presentation.components.BottomNavItem
import com.example.waterwatch.presentation.components.ErrorStateView
import com.example.waterwatch.presentation.components.PrimaryWaterButton
import com.example.waterwatch.presentation.components.WaterSupplyStatusBadge
import com.example.waterwatch.presentation.components.WaterTextField
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.navigation.Screen
import com.example.waterwatch.presentation.theme.WATERWATCHTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class WaterWatchUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun primaryWaterButton_displaysTextAndHandlesClick() {
        var clicked = false
        composeTestRule.setContent {
            WATERWATCHTheme {
                PrimaryWaterButton(text = "Submit Report", onClick = { clicked = true })
            }
        }
        composeTestRule.onNodeWithText("Submit Report").assertIsDisplayed().performClick()
        assertTrue(clicked)
    }

    @Test
    fun errorStateView_triggersRetry() {
        var retried = false
        composeTestRule.setContent {
            WATERWATCHTheme {
                ErrorStateView(message = "Network unavailable", onRetry = { retried = true })
            }
        }
        composeTestRule.onNodeWithText("Network unavailable").assertIsDisplayed()
        composeTestRule.onNodeWithText("Retry").performClick()
        assertTrue(retried)
    }

    @Test
    fun waterTextField_showsValidationError() {
        composeTestRule.setContent {
            WATERWATCHTheme {
                WaterTextField(
                    value = "bad-email",
                    onValueChange = {},
                    label = "Email Address",
                    errorText = "Please enter a valid email address"
                )
            }
        }
        composeTestRule.onNodeWithText("Please enter a valid email address").assertIsDisplayed()
    }

    @Test
    fun waterSupplyStatusBadge_rendersActiveLabel() {
        composeTestRule.setContent {
            WATERWATCHTheme {
                WaterSupplyStatusBadge(status = SupplyStatus.ACTIVE)
            }
        }
        composeTestRule.onNodeWithText("ACTIVE SUPPLY").assertIsDisplayed()
    }

    @Test
    fun bottomNavBar_selectsDestination() {
        var selectedRoute: String? = null
        composeTestRule.setContent {
            WATERWATCHTheme {
                WaterWatchBottomNavBar(
                    currentRoute = Screen.Home.route,
                    onItemSelected = { item: BottomNavItem -> selectedRoute = item.route }
                )
            }
        }
        composeTestRule.onNodeWithText("Schedule").performClick()
        assertEquals(Screen.Schedule.route, selectedRoute)
    }
}
