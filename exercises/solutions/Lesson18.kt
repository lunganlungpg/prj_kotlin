package practice

import lesson18.X
import lesson18.newton
import lesson18.plus
import lesson18.times

fun cubeRoot(a: Double): Double? {
    require(a > 0) { "a must be positive, got $a" }
    return newton(X * X * X + -a, start = maxOf(1.0, a), maxSteps = 2000)?.last()
}
