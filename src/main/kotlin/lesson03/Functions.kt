package lesson03

fun area(length: Double, width: Double): Double {
    return length * width
}

// One expression needs no braces and no return. The width is now optional.
fun fence(length: Double, width: Double = length) = 2 * (length + width)

fun main() {
    println(area(5.0, 2.0))
    println(fence(5.0, 2.0))
    println(fence(5.0))
    println(fence(width = 1.0, length = 4.0))
}
