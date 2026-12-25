package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson09Check {
    @Test
    fun `multiplies all terms`() {
        assertEquals(120.0, productOver(1..5) { it.toDouble() }, 1e-9)
        assertEquals(0.25, productOver(1..2) { 0.5 }, 1e-9)
    }

    @Test
    fun `an empty product is one`() {
        assertEquals(1.0, productOver(IntRange.EMPTY) { 9.0 })
    }
}
