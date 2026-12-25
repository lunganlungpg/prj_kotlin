package lesson02

import kotlin.math.pow
import kotlin.math.round

// A default value makes a parameter optional.
fun compound(start: Double, rate: Double = 0.05, years: Int = 1): Double {
    return start * (1 + rate).pow(years)
}

// A function with a single expression needs no braces and no return.
tailrec fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

// An extension function adds a function to a type that already exists.
fun Double.rounded(digits: Int = 2): Double {
    val scale = 10.0.pow(digits)
    return round(this * scale) / scale
}

// A function can take another function as a parameter.
fun sumOver(range: IntRange, term: (Int) -> Double): Double {
    var total = 0.0
    for (k in range) total += term(k)
    return total
}

fun main() {
    println(compound(100.0).rounded())
    println(compound(100.0, years = 10).rounded())
    println(gcd(84, 36))
    println(sumOver(1..1000) { k -> 1.0 / (k * k) }.rounded(4))
}
