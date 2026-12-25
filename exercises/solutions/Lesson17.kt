package practice

import kotlin.random.Random

fun estimatePi(points: Int, random: Random): Double {
    val inside = (1..points).count {
        val x = random.nextDouble()
        val y = random.nextDouble()
        x * x + y * y < 1
    }
    return 4.0 * inside / points
}
