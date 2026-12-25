package lesson04

// String? may be null. String may not.
fun describe(note: String?): String {
    val length = note?.length ?: 0
    return "$length characters"
}

fun firstWord(note: String?): String {
    if (note == null) return "(nothing)"
    // From here on, the compiler knows that note is not null.
    return note.trim().substringBefore(' ')
}

fun main() {
    println(describe("rain at noon"))
    println(describe(null))
    println(firstWord("rain at noon"))
    println(firstWord(null))

    val readings = listOf("4.1", "missing", "3.8")
    println(readings.map { it.toDoubleOrNull() })
    println(readings.mapNotNull { it.toDoubleOrNull() })

    val rainfall = mapOf("June" to 74.5)
    println(rainfall["June"])
    println(rainfall["July"])                // a missing key gives null
    println(rainfall.getOrDefault("July", 0.0))
}
