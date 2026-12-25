package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson10Check {
    @Test
    fun `counts and sorts`() {
        val words = topWords("The bee and the ant and the fly!", 3)
        assertEquals(listOf("the" to 3, "and" to 2, "ant" to 1), words)
    }

    @Test
    fun `an empty text has no words`() {
        assertEquals(emptyList(), topWords("", 3))
    }
}
