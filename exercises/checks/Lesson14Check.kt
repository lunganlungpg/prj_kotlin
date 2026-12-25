package practice

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.measureTimedValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

class Lesson14Check {
    @Test
    fun `keeps the order and waits only once`() = runBlocking {
        val (squares, time) = measureTimedValue {
            listOf(1, 2, 3, 4, 5).mapTogether { delay(250L - 10 * it); it * it }
        }
        assertEquals(listOf(1, 4, 9, 16, 25), squares)
        assertTrue(time < 900.milliseconds, "took $time; one after another takes about 1.1 s")
    }
}
