package lesson05

// String? may be null. String may not.
fun describe(note: String?): String {
    val length = note?.length ?: 0
    return "$length characters"
}

fun firstWord(note: String?): String {
    if (note == null) return "(nothing)"
    // From here on, the compiler knows that note is not null.
    return note.substringBefore(' ')
}

fun main() {
    println(describe("rain at noon"))
    println(describe(null))
    println(firstWord("rain at noon"))
    println(firstWord(null))
    println("4.1".toDoubleOrNull())
    println("missing".toDoubleOrNull())
}
