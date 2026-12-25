package lesson04

// when is an expression: it gives back a value.
fun soilReaction(ph: Double): String = when {
    ph < 6.5 -> "acidic"
    ph <= 7.5 -> "neutral"
    else -> "alkaline"
}

fun main() {
    println(soilReaction(5.2))
    println(soilReaction(7.5))

    for (i in 1..3) print("$i ")             // includes 3
    for (i in 0..<3) print("$i ")            // stops before 3
    println()

    var n = 6
    var steps = 0
    while (n != 1) {
        n = if (n % 2 == 0) n / 2 else 3 * n + 1
        steps++
    }
    println("6 reaches 1 in $steps steps")
}
