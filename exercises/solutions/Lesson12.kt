package practice

fun <T : Comparable<T>> List<T>.argMax(): Int? = indices.maxByOrNull { this[it] }
