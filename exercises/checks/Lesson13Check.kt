package practice

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Lesson13Check {
    @Test
    fun `computes the percentage`() {
        assertEquals(25.0, percentage(5.0, 20.0), 1e-9)
    }

    @Test
    fun `refuses impossible values`() {
        assertFailsWith<IllegalArgumentException> { percentage(1.0, 0.0) }
        assertFailsWith<IllegalArgumentException> { percentage(3.0, 2.0) }
        assertFailsWith<IllegalArgumentException> { percentage(-1.0, 2.0) }
    }
}
