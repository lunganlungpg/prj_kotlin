package lesson15

data class Record(val plot: Int, val variety: String, val nitrogen: Double, val yieldTonnes: Double?)

// The same rows as in data/plots.csv. Invented numbers.
val csv = """
    plot,variety,nitrogen,yield
    1,A,0,2.0
    2,B,0,1.5
    3,A,60,3.5
    4,B,60,NA
    5,A,120,4.0
    6,B,120,3.5
""".trimIndent()

// A number to calculate with, or an error that says where to look. "NaN" is not one.
fun decimal(text: String, number: Int): Double =
    requireNotNull(text.toDoubleOrNull()?.takeIf { it.isFinite() }) { "line $number: $text is not a number" }

fun parse(line: String, number: Int): Record {
    // Step 1: split the line and check its shape
    val fields = line.split(",")
    require(fields.size == 4) { "line $number has ${fields.size} fields, not 4" }
    // Step 2: only NA counts as missing; any other text is an error
    val yieldTonnes = if (fields[3] == "NA") null else decimal(fields[3], number)
    return Record(fields[0].toInt(), fields[1], decimal(fields[2], number), yieldTonnes)
}

// Number the lines first and leave out blank ones after that, so that the numbers stay right.
fun read(lines: List<String>): List<Record> =
    lines.withIndex().drop(1).filter { (_, line) -> line.isNotBlank() }.map { (i, line) -> parse(line, i + 1) }

fun main() {
    val records = read(csv.lines())
    println("${records.size} plots, ${records.count { it.yieldTonnes == null }} without a yield")

    for ((variety, group) in records.groupBy { it.variety }) {
        val known = group.mapNotNull { it.yieldTonnes }
        println("$variety: mean of ${known.size} plots = ${known.average()}")
    }

    val wrong = runCatching { read(listOf("plot,variety,nitrogen,yield", "7,A,60")) }
    println(wrong.exceptionOrNull()?.message)
}
