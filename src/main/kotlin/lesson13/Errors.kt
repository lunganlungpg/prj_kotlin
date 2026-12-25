package lesson13

fun yieldPerHectare(kilograms: Double, squareMetres: Double): Double {
    require(squareMetres > 0) { "area must be positive, got $squareMetres" }
    return kilograms / squareMetres * 10
}

fun main() {
    println(yieldPerHectare(4.5, 10.0))      // tonnes per hectare

    // try is an expression: it gives back a value either way.
    val answer = try {
        yieldPerHectare(4.5, 0.0)
    } catch (e: IllegalArgumentException) {
        println("refused: ${e.message}")
        null
    }
    println(answer)

    // runCatching keeps the success or the failure as a value.
    val result = runCatching { yieldPerHectare(4.5, -1.0) }
    println(result.isSuccess)
    println(result.getOrDefault(0.0))
}
