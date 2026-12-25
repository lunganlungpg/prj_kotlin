package lesson02

fun main() {
    println(7 / 2)           // two Ints give an Int
    println(7 % 2)           // the remainder
    println(7 / 2.0)         // one Double is enough to get a Double

    val largest = Int.MAX_VALUE
    println(largest + 1)     // Int has 32 bits and wraps around
    println(largest + 1L)    // Long has 64 bits

    println(0.1 + 0.2 == 0.3)
}
