package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson03Check {
    @Test
    fun `multiplies the three values`() {
        assertEquals(60.0, interest(200.0, 0.1, 3), 1e-9)
    }

    @Test
    fun `calls with defaults`() {
        assertEquals(5.0, oneYearAtFivePerCent(100.0), 1e-9)
        assertEquals(50.0, tenYearsAtFivePerCent(100.0), 1e-9)
    }
}
