package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson02Check {
    @Test
    fun `splits minutes into hours and minutes`() {
        assertEquals("8 h 20 min", hoursAndMinutes(500))
        assertEquals("0 h 59 min", hoursAndMinutes(59))
        assertEquals("2 h 0 min", hoursAndMinutes(120))
    }
}
