package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson05Check {
    @Test
    fun `gives a capital`() {
        assertEquals('A', initial("ada"))
        assertEquals('A', initial("  ada"))
    }

    @Test
    fun `gives a question mark when there is no letter`() {
        assertEquals('?', initial(null))
        assertEquals('?', initial(""))
        assertEquals('?', initial("  "))
    }
}
