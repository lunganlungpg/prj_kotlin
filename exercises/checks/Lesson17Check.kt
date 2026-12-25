package practice

import kotlin.math.PI
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson17Check {
    @Test
    fun `comes close to pi`() {
        // The standard error is about 0.004, so 0.02 leaves plenty of room.
        assertEquals(PI, estimatePi(200_000, Random(1)), 0.02)
    }

    @Test
    fun `depends only on the random numbers it is given`() {
        assertEquals(estimatePi(1000, Random(5)), estimatePi(1000, Random(5)))
    }
}
