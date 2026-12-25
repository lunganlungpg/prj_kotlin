package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson16Check {
    @Test
    fun `finds the line`() {
        val (a, b) = fitLine(doubleArrayOf(0.0, 1.0, 2.0), doubleArrayOf(1.0, 3.0, 5.0))
        assertEquals(1.0, a, 1e-9)
        assertEquals(2.0, b, 1e-9)
    }

    @Test
    fun `balances the errors`() {
        val (a, b) = fitLine(doubleArrayOf(0.0, 1.0, 2.0, 3.0), doubleArrayOf(1.0, 0.0, 2.0, 3.0))
        assertEquals(0.3, a, 1e-9)
        assertEquals(0.8, b, 1e-9)
    }
}
