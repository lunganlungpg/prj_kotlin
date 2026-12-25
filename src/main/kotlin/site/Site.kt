package site

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import lessons

/** What a program prints, without spaces at the ends of lines. */
fun printedBy(program: () -> Unit): String {
    val before = System.out
    val buffer = ByteArrayOutputStream()
    System.setOut(PrintStream(buffer, true, "UTF-8"))
    try {
        program()
    } finally {
        System.setOut(before)
    }
    return buffer.toString("UTF-8").lines().joinToString("\n") { it.trimEnd() }.trim()
}

/** The only file of a folder, without its package line. */
fun sourceOf(folder: String): String =
    File("src/main/kotlin/$folder").listFiles()!!.single().readText().replace("\r\n", "\n").substringAfter("\n").trim()

fun lessonFolder(number: Int): String = "lesson" + number.toString().padStart(2, '0')

val titles: List<String> = listOf(
    "Values and types", "Numbers", "Functions", "Decisions and loops", "Null safety", "Data classes",
    "Classes that remember", "Sealed types", "Lambdas and extensions", "Collections", "Sequences", "Generics",
    "Errors", "Coroutines", "Field data", "Least squares", "Simulation", "Newton's method",
)

private class Puzzle(val goal: String, val wrongLine: String, val why: String, val main: () -> Unit)

private val puzzles = listOf(
    Puzzle("Add the numbers from 1 to 4.", "    val total = 0", "A val cannot be changed, so total += k would not compile.") { puzzle1.main() },
    Puzzle("Give the first word, or (nothing) if there is no note.", "    if (note == null) return note!!", "note!! stops the program when note is null.") { puzzle2.main() },
    Puzzle("Name the soil reaction. The order of the branches matters.", "    ph > 6.5 -> \"acidic\"", "Soil with a pH above 6.5 is not acidic.") { puzzle3.main() },
    Puzzle("Keep the numbers above 2, multiply them by 10, then add them up.", "        .map { it > 2 }", "map would turn the numbers into true and false.") { puzzle4.main() },
    Puzzle("Update a mean without storing the values.", "        mean = value / count", "This forgets all earlier values.") { puzzle5.main() },
    Puzzle("Find a square root with Newton's method.", "    val x = a", "x must change in every step, so it cannot be a val.") { puzzle6.main() },
)

private fun json(text: String): String = buildString {
    append('"')
    for (c in text) when {
        c == '"' || c == '\\' -> append('\\').append(c)
        c == '\n' -> append("\\n")
        c < ' ' || c == '<' -> append("\\u").append(c.code.toString(16).padStart(4, '0'))
        else -> append(c)
    }
    append('"')
}

/** Puts the lessons and puzzles into a page, between its two marks. */
fun fill(page: String): String {
    val start = "/* data: written by ./gradlew site */\n"
    val end = "/* end of data */"
    val lessonData = lessons.map { (number, run) ->
        "{title:${json(titles[number - 1])},code:${json(sourceOf(lessonFolder(number)))},output:${json(printedBy(run))}}"
    }
    val puzzleData = puzzles.mapIndexed { i, puzzle ->
        val (lines, given) = (sourceOf("puzzle${i + 1}") + "\n// given\n").split("\n// given\n")
        "{goal:${json(puzzle.goal)},lines:${json(lines)}.split(\"\\n\"),given:${json(given)}," +
            "wrong:${json(puzzle.wrongLine)},why:${json(puzzle.why)},output:${json(printedBy(puzzle.main))}}"
    }
    val data = "const LESSONS=[\n${lessonData.joinToString(",\n")}\n];\nconst PUZZLES=[\n${puzzleData.joinToString(",\n")}\n];\n"
    return page.substringBefore(start) + start + data + end + page.substringAfter(end)
}

fun main() {
    val file = File("docs/practice.html")
    file.writeText(fill(file.readText().replace("\r\n", "\n")))
}
