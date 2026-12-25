package practice

import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson11Check {
    @Test
    fun `starts with the right numbers`() {
        assertEquals(listOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29), primes.take(10).toList())
    }

    @Test
    fun `goes on`() {
        assertEquals(1009, primes.first { it > 1000 })
    }
}
