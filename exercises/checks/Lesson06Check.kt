package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson06Check {
    @Test
    fun `adds the parts`() {
        assertEquals(Complex(4.0, 1.0), Complex(1.0, 2.0) + Complex(3.0, -1.0))
    }

    @Test
    fun `i times i is minus one`() {
        val i = Complex(0.0, 1.0)
        assertEquals(Complex(-1.0, 0.0), i * i)
        assertEquals(Complex(5.0, 5.0), Complex(1.0, 2.0) * Complex(3.0, -1.0))
    }
}
