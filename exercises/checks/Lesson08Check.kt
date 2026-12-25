package practice

import kotlin.math.PI
import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson08Check {
    @Test
    fun `knows both shapes`() {
        assertEquals(4 * PI, area(Circle(2.0)), 1e-9)
        assertEquals(6.0, area(Rectangle(2.0, 3.0)), 1e-9)
    }
}
