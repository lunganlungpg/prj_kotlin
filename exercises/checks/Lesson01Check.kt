package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson01Check {
    @Test
    fun `puts both values into the text`() {
        assertEquals("wheat: 12 plots", label("wheat", 12))
        assertEquals("rice: 3 plots", label("rice", 3))
    }
}
