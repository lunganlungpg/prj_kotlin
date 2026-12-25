package practice

import kotlin.math.cbrt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull

class Lesson18Check {
    @Test
    fun `finds cube roots`() {
        for (a in listOf(0.001, 0.5, 1.0, 2.0, 27.0, 1e6)) {
            assertEquals(cbrt(a), assertNotNull(cubeRoot(a)), 1e-9 * cbrt(a))
        }
    }

    @Test
    fun `refuses zero and below`() {
        assertFailsWith<IllegalArgumentException> { cubeRoot(0.0) }
        assertFailsWith<IllegalArgumentException> { cubeRoot(-8.0) }
    }
}
