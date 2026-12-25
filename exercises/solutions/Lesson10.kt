package practice

fun topWords(text: String, n: Int): List<Pair<String, Int>> = text
    .lowercase()
    .split(Regex("[^\\p{L}]+"))
    .filter { it.isNotEmpty() }
    .groupBy { it }
    .map { (word, all) -> word to all.size }
    .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })
    .take(n)
