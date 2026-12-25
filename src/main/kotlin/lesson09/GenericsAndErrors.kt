package lesson09

// T stands for any type whose values can be compared.
fun <T : Comparable<T>> List<T>.isSorted(): Boolean =
    zipWithNext().all { (left, right) -> left <= right }

// Works for any type, as long as the caller says how to turn it into a number.
fun <T> List<T>.weightedMean(value: (T) -> Double, weight: (T) -> Double): Double {
    require(isNotEmpty()) { "the list is empty" }
    val total = sumOf(weight)
    require(total > 0) { "the weights must add up to more than zero" }
    return sumOf { value(it) * weight(it) } / total
}

fun main() {
    println(listOf(1, 2, 2, 5).isSorted())
    println(listOf("pea", "bean").isSorted())

    val marks = listOf("theory" to 80.0, "practical" to 50.0)
    println(marks.weightedMean({ it.second }, { if (it.first == "theory") 2.0 else 1.0 }))

    // try is an expression too.
    val parsed = try {
        "12a".toInt()
    } catch (e: NumberFormatException) {
        -1
    }
    println(parsed)

    // runCatching keeps the success or the failure as a value.
    val result = runCatching { emptyList<Double>().weightedMean({ it }, { 1.0 }) }
    println(result.isSuccess)
    println(result.exceptionOrNull()?.message)
}
