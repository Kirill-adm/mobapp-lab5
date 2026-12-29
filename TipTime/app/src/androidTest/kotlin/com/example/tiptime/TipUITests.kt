package com.example.tiptime

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.platform.app.InstrumentationRegistry
import com.example.tiptime.ui.theme.TipTimeTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class TipUITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculate_20_percent_tip() {
        composeTestRule.setContent {
            TipTimeTheme {
                TipTimeLayout()
            }
        }

        // Теги заданы в TipTimeLayout: по ним поиск не зависит от текста подписи
        composeTestRule.onNodeWithTag("bill_amount").performTextInput("10")
        composeTestRule.onNodeWithTag("tip_percentage").performTextInput("20")

        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        val label = InstrumentationRegistry.getInstrumentation()
            .targetContext
            .getString(R.string.tip_amount, expectedTip)
        composeTestRule.onNodeWithText(label).assertIsDisplayed()
    }
}
