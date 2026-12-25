package lesson06

import kotlin.math.sqrt

data class Vector(val x: Double, val y: Double) {
    val length: Double get() = sqrt(x * x + y * y)

    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
}

fun main() {
    val a = Vector(3.0, 4.0)
    println(a)
    println(a.length)
    println(a + Vector(1.0, 0.0))
    println(a == Vector(3.0, 4.0))
    println(a.copy(y = 0.0))
}
