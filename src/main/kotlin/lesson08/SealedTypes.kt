package lesson08

import kotlin.math.abs
import kotlin.math.sqrt

// Every possible kind of answer is listed here, and nowhere else.
sealed interface Roots
data class TwoReal(val low: Double, val high: Double) : Roots
data class OneReal(val root: Double) : Roots
data class ComplexPair(val real: Double, val imaginary: Double) : Roots

fun solve(a: Double, b: Double, c: Double): Roots {
    require(a != 0.0) { "a must not be zero" }
    // Step 1: the discriminant decides the kind of answer
    val d = b * b - 4 * a * c
    // Step 2: compute the roots of that kind; + 0.0 turns -0.0 into 0.0
    return when {
        d < 0 -> ComplexPair(-b / (2 * a) + 0.0, sqrt(-d) / (2 * abs(a)))
        d == 0.0 -> OneReal(-b / (2 * a) + 0.0)
        else -> {
            // Adding numbers of the same sign avoids losing digits.
            val q = if (b >= 0) -(b + sqrt(d)) / 2 else -(b - sqrt(d)) / 2
            val first = q / a
            val second = c / q + 0.0
            TwoReal(minOf(first, second), maxOf(first, second))
        }
    }
}

// No else branch: the compiler checks that every case is covered.
fun explain(roots: Roots): String = when (roots) {
    is TwoReal -> "two real roots, ${roots.low} and ${roots.high}"
    is OneReal -> "one real root, ${roots.root}"
    is ComplexPair -> "complex roots, ${roots.real} +/- ${roots.imaginary}i"
}

fun main() {
    println(explain(solve(1.0, -3.0, 2.0)))
    println(explain(solve(1.0, 2.0, 1.0)))
    println(explain(solve(1.0, -2.0, 5.0)))
}
