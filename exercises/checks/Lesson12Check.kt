package practice

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class Lesson12Check {
    @Test
    fun `finds the first largest element`() {
        assertEquals(1, listOf(3, 9, 9, 1).argMax())
        assertEquals(0, listOf("pea", "bean").argMax())
    }

    @Test
    fun `an empty list has none`() {
        assertNull(emptyList<Int>().argMax())
    }
}
