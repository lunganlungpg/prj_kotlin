package lesson16

import kotlin.math.round
import kotlin.math.sqrt

// Values are stored row by row in one array.
class Matrix(val rows: Int, val columns: Int, value: (Int, Int) -> Double) {
    private val cells = DoubleArray(rows * columns) { value(it / columns, it % columns) }

    operator fun get(row: Int, column: Int): Double = cells[row * columns + column]

    operator fun times(vector: DoubleArray): DoubleArray {
        require(vector.size == columns) { "need $columns values, got ${vector.size}" }
        return DoubleArray(rows) { i -> (0..<columns).sumOf { j -> this[i, j] * vector[j] } }
    }
}

fun dot(a: DoubleArray, b: DoubleArray): Double = a.indices.sumOf { a[it] * b[it] }

// The coefficients b that make the sum of squares of y - x b as small as possible.
fun leastSquares(x: Matrix, y: DoubleArray): DoubleArray {
    require(y.size == x.rows) { "need ${x.rows} observations, got ${y.size}" }
    require(x.rows >= x.columns) { "need at least as many rows as columns" }
    val p = x.columns
    val q = List(p) { j -> DoubleArray(x.rows) { i -> x[i, j] } }
    val r = List(p) { DoubleArray(p) }
    val rest = y.copyOf()
    val z = DoubleArray(p)

    for (j in 0..<p) {
        // Step 1: scale column j to length 1, and check that something new is left of it
        val original = sqrt((0..<x.rows).sumOf { i -> x[i, j] * x[i, j] })
        r[j][j] = sqrt(dot(q[j], q[j]))
        require(r[j][j] > 1e-10 * original) { "column $j depends on the columns before it" }
        for (i in 0..<x.rows) q[j][i] /= r[j][j]
        // Step 2: remove the direction of column j from the later columns and from y
        for (k in j + 1..<p) {
            r[j][k] = dot(q[j], q[k])
            for (i in 0..<x.rows) q[k][i] -= r[j][k] * q[j][i]
        }
        z[j] = dot(q[j], rest)
        for (i in 0..<x.rows) rest[i] -= z[j] * q[j][i]
    }

    // Step 3: solve the triangular system r b = z from the last row up
    val b = DoubleArray(p)
    for (j in p - 1 downTo 0) {
        b[j] = (z[j] - (j + 1..<p).sumOf { k -> r[j][k] * b[k] }) / r[j][j]
    }
    return b
}

fun Double.rounded(): Double = round(this * 1000) / 1000

fun main() {
    // Invented trial: nitrogen in units of 100 kg/ha, yield in t/ha.
    val nitrogen = doubleArrayOf(0.0, 0.4, 0.8, 1.2, 1.6, 2.0)
    val yields = doubleArrayOf(2.1, 3.2, 4.1, 4.4, 4.6, 4.3)

    val x = Matrix(nitrogen.size, 3) { i, j ->
        when (j) {
            0 -> 1.0
            1 -> nitrogen[i]
            else -> nitrogen[i] * nitrogen[i]
        }
    }
    val b = leastSquares(x, yields)
    println(b.map { it.rounded() })

    val fitted = x * b
    println(fitted.map { it.rounded() })
    println("highest yield at ${round(-b[1] / (2 * b[2]) * 100).toInt()} kg/ha")
}
