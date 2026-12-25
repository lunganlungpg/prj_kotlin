package readings

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReadingsTest {
    @get:Rule
    val screen = createAndroidComposeRule<MainActivity>()

    private fun add(text: String) {
        screen.onNode(hasSetTextAction()).performTextReplacement(text)
        screen.onNodeWithText("Add").performClick()
    }

    @Test
    fun `shows the statistics and keeps them when the phone is turned`() {
        for (text in listOf("2", "4,0", "6.0")) add(text)
        fun check() {
            screen.onNodeWithText("Count: 3").assertIsDisplayed()
            screen.onNodeWithText("Mean: 4.000").assertIsDisplayed()
            screen.onNodeWithText("Standard deviation: 2.000").assertIsDisplayed()
        }
        check()
        screen.activityRule.scenario.recreate()
        check()
        screen.onNodeWithText("Clear all").performClick()
        screen.onNodeWithText("Count: 0").assertIsDisplayed()
        screen.onNodeWithText("Mean: –").assertIsDisplayed()
    }

    @Test
    fun `explains a mistake and adds nothing`() {
        add("wet")
        screen.onNodeWithText("This is not a number").assertIsDisplayed()
        screen.onNodeWithText("Count: 0").assertIsDisplayed()
    }

    @Test
    fun `reads numbers`() {
        assertEquals(Entry.Reading(-3.5), readEntry(" -3,5 "))
        assertTrue(readEntry("  ") is Entry.Mistake)
        assertTrue(readEntry("NaN") is Entry.Mistake)
    }
}
