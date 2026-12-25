package practice

import lesson16.Matrix
import lesson16.leastSquares

fun fitLine(x: DoubleArray, y: DoubleArray): Pair<Double, Double> {
    val design = Matrix(x.size, 2) { i, j -> if (j == 0) 1.0 else x[i] }
    val (a, b) = leastSquares(design, y)
    return a to b
}
