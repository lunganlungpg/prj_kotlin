package practice

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class Lesson07Check {
    @Test
    fun `starts empty`() {
        assertNull(Extremes().lowest)
        assertNull(Extremes().highest)
    }

    @Test
    fun `follows the values`() {
        val extremes = Extremes()
        for (value in listOf(-1.0, -5.0, -3.0)) extremes.add(value)
        assertEquals(-5.0, extremes.lowest)
        assertEquals(-1.0, extremes.highest)
    }
}
