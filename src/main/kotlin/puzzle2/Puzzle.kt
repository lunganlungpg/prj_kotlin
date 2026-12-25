package puzzle2

fun firstWord(note: String?): String {
    if (note == null) return "(nothing)"
    return note.substringBefore(' ')
}
// given
fun main() {
    println(firstWord("rain at noon"))
    println(firstWord(null))
}
