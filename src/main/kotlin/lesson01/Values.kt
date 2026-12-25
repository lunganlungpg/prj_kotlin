package lesson01

fun main() {
    val crop = "wheat"       // val: set once
    var plots = 12           // var: can change
    plots += 3
    val area: Double = 2.5   // the type can be written, or left to the compiler
    println("$crop: $plots plots, ${plots * area} square metres")

    println(7 / 2)           // two Ints give an Int
    println(7 / 2.0)         // one Double is enough to get a Double
    println(plots.toDouble() / 2)

    val largest = Int.MAX_VALUE
    println(largest + 1)     // Int has 32 bits and wraps around
    println(largest + 1L)    // Long has 64 bits
    println(0.1 + 0.2 == 0.3)
}
