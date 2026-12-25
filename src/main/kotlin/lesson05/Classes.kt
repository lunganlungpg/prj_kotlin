package lesson05

import kotlin.math.sqrt

// A data class gets equals, hashCode, toString and copy for free.
data class Vector(val x: Double, val y: Double) {
    val length: Double get() = sqrt(x * x + y * y)

    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
    operator fun times(factor: Double) = Vector(x * factor, y * factor)
}

// An ordinary class can guard a state that changes.
class RunningStats {
    var count = 0
        private set
    var mean = 0.0
        private set
    private var squares = 0.0

    // Sample variance; it needs at least two values.
    val variance: Double? get() = if (count < 2) null else squares / (count - 1)

    fun add(value: Double) {
        require(value.isFinite()) { "value must be finite, got $value" }
        count++
        val before = value - mean
        mean += before / count
        squares += before * (value - mean)
    }
}

fun main() {
    val a = Vector(3.0, 4.0)
    println(a.length)
    println(a + a * 0.5)
    println(a == Vector(3.0, 4.0))
    println(a.copy(y = 0.0))

    val stats = RunningStats()
    println(stats.variance)
    for (value in listOf(2.0, 4.0, 6.0)) stats.add(value)
    println("n = ${stats.count}, mean = ${stats.mean}, variance = ${stats.variance}")
}
