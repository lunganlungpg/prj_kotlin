package lesson03

// when is an expression: it gives back a value.
fun soilReaction(ph: Double): String = when {
    ph !in 0.0..14.0 -> "not a pH"
    ph < 6.5 -> "acidic"
    ph <= 7.5 -> "neutral"
    else -> "alkaline"
}

fun daysIn(month: Int): Int = when (month) {
    4, 6, 9, 11 -> 30
    2 -> 28
    in 1..12 -> 31
    else -> error("no month $month")
}

fun main() {
    for (ph in listOf(5.2, 7.0, 8.4, 15.0)) println("$ph is ${soilReaction(ph)}")

    println((1..12).sumOf { month -> daysIn(month) })

    for (i in 0..<3) print("$i ")            // 0, 1, 2
    for (i in 10 downTo 0 step 5) print("$i ")
    println()

    var n = 6
    var steps = 0
    while (n != 1) {
        n = if (n % 2 == 0) n / 2 else 3 * n + 1
        steps++
    }
    println("6 reaches 1 in $steps steps")
}
