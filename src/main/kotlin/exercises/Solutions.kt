package exercises

import kotlin.math.PI
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import lesson11.X
import lesson11.newton
import lesson11.plus
import lesson11.times

// 1. Minutes as hours and minutes.
fun hoursAndMinutes(minutes: Int): String = "${minutes / 60} h ${minutes % 60} min"

// 2. A whole power by repeated squaring; about log2(exponent) steps.
tailrec fun power(base: Long, exponent: Int = 2, result: Long = 1): Long {
    require(exponent >= 0) { "exponent must not be negative" }
    return when {
        exponent == 0 -> result
        exponent % 2 == 1 -> power(base, exponent - 1, result * base)
        else -> power(base * base, exponent / 2, result)
    }
}

// 3. Leap years in the Gregorian calendar.
fun isLeapYear(year: Int): Boolean = when {
    year % 400 == 0 -> true
    year % 100 == 0 -> false
    else -> year % 4 == 0
}

// 4. The first letter as a capital, or '?' when there is none.
fun initial(name: String?): Char = name?.trim()?.firstOrNull()?.uppercaseChar() ?: '?'

// 5. Complex numbers.
data class Complex(val re: Double, val im: Double) {
    operator fun plus(other: Complex) = Complex(re + other.re, im + other.im)
    operator fun times(other: Complex) =
        Complex(re * other.re - im * other.im, re * other.im + im * other.re)
}

// 6. Areas of shapes.
sealed interface Shape
data class Circle(val radius: Double) : Shape
data class Rectangle(val width: Double, val height: Double) : Shape

fun area(shape: Shape): Double = when (shape) {
    is Circle -> PI * shape.radius * shape.radius
    is Rectangle -> shape.width * shape.height
}

// 7. The most frequent words; equal counts in alphabetical order.
fun topWords(text: String, n: Int): List<Pair<String, Int>> = text
    .lowercase()
    .split(Regex("[^\\p{L}]+"))
    .filter { it.isNotEmpty() }
    .groupingBy { it }
    .eachCount()
    .toList()
    .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })
    .take(n)

// 8. All primes, as an infinite sequence.
val primes: Sequence<Int> = generateSequence(2) { it + 1 }
    .filter { n -> (2..n).takeWhile { it <= n / it }.none { n % it == 0 } }

// 9. The position of the largest element, or null for an empty list.
fun <T : Comparable<T>> List<T>.argMax(): Int? = indices.maxByOrNull { this[it] }

// 10. A map that handles all elements at the same time.
suspend fun <A, B> List<A>.mapTogether(transform: suspend (A) -> B): List<B> = coroutineScope {
    map { async { transform(it) } }.awaitAll()
}

// 11. The cube root of a positive number, as the root of x³ - a.
fun cubeRoot(a: Double): Double? {
    require(a > 0) { "a must be positive" }
    return newton(X * X * X + -a, start = maxOf(1.0, a), maxSteps = 2000)?.last()
}
