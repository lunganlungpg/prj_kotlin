package lesson18

import kotlin.math.abs
import kotlin.math.max

// A formula is a tree: a number, x, a sum or a product.
sealed interface Formula
data object X : Formula
data class Number(val value: Double) : Formula
data class Sum(val left: Formula, val right: Formula) : Formula
data class Product(val left: Formula, val right: Formula) : Formula

operator fun Formula.plus(other: Formula): Formula = Sum(this, other)
operator fun Formula.plus(number: Double): Formula = Sum(this, Number(number))
operator fun Formula.times(other: Formula): Formula = Product(this, other)
operator fun Double.times(formula: Formula): Formula = Product(Number(this), formula)

// Calling a formula like a function: f(2.0)
operator fun Formula.invoke(x: Double): Double = when (this) {
    X -> x
    is Number -> value
    is Sum -> left(x) + right(x)
    is Product -> left(x) * right(x)
}

fun Formula.derivative(): Formula = when (this) {
    X -> Number(1.0)
    is Number -> Number(0.0)
    is Sum -> left.derivative() + right.derivative()
    is Product -> left.derivative() * right + left * right.derivative()
}

// All the points visited, or null if the method does not settle.
fun newton(f: Formula, start: Double, tolerance: Double = 1e-12, maxSteps: Int = 50): List<Double>? {
    val slope = f.derivative()             // found once, used in every step
    val visited = mutableListOf(start)
    repeat(maxSteps) {
        // Step 1: stop at a root
        val x = visited.last()
        if (f(x) == 0.0) return visited
        // Step 2: follow the tangent to where it crosses zero
        val next = x - f(x) / slope(x)
        if (!next.isFinite()) return null
        // Step 3: stop when the steps no longer change x
        visited += next
        if (abs(next - x) <= tolerance * max(1.0, abs(next))) return visited
    }
    return null
}

fun main() {
    val f = X * X + -2.0
    println(f.derivative()(3.0))
    newton(f, start = 1.0)?.forEach { println(it) }

    val g = X * X * X + -2.0 * X + 2.0
    println(newton(g, start = 0.0))          // jumps between 0 and 1 for ever
    println(newton(g, start = -2.0)?.last())
}
