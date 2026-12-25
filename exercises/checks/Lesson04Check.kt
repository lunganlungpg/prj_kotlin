package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson04Check {
    @Test
    fun `follows all three rules`() {
        assertEquals(listOf(2000, 2024), listOf(1900, 2000, 2023, 2024, 2100).filter { isLeapYear(it) })
    }
}
