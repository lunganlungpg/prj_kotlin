package lesson12

// T stands for any type at all.
fun <T> List<T>.second(): T? = if (size < 2) null else this[1]

// T stands for any type whose values can be compared.
fun <T : Comparable<T>> List<T>.isSorted(): Boolean =
    zipWithNext().all { (left, right) -> left <= right }

fun main() {
    println(listOf("pea", "bean").second())
    println(listOf(3.5).second())
    println(listOf(1, 2, 2, 5).isSorted())
    println(listOf("pea", "bean").isSorted())
}
