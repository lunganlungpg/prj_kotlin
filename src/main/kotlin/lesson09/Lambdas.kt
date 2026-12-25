package lesson09

// This function takes another function as its last parameter.
fun sumOver(range: IntRange, term: (Int) -> Double): Double {
    var total = 0.0
    for (k in range) total += term(k)
    return total
}

// An extension function adds a function to a type that already exists.
fun Int.squared(): Int = this * this

fun main() {
    val half = { k: Int -> k / 2.0 }         // a lambda: a function without a name
    println(half(5))
    println(sumOver(1..4, half))
    println(sumOver(1..4) { k -> 1.0 / k.squared() })
    println(7.squared())
}
