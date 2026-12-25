package lesson01

fun main() {
    val crop = "wheat"       // val: set once
    var plots = 12           // var: can change
    plots += 3
    println("$crop: $plots plots")

    val area: Double = 2.5   // the type can be written, or left to the compiler
    println("total area ${plots * area}")
}
