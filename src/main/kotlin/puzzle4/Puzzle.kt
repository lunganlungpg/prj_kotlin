package puzzle4

fun main() {
    val total = listOf(1, 2, 3, 4)
        .filter { it > 2 }
        .map { it * 10 }
        .sum()
    println(total)
}
