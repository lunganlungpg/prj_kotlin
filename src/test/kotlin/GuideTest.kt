import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertEquals

/** Keeps docs/guide.md honest: its programs are the lesson files, and its outputs are what they print. */
class GuideTest {
    private val blocks = Regex("```kotlin\\n(.*?)\\n```\\n\\n```text\\n(.*?)\\n```", RegexOption.DOT_MATCHES_ALL)
        .findAll(File("docs/guide.md").readText().replace("\r\n", "\n"))
        .map { it.groupValues[1] to it.groupValues[2] }
        .toList()

    private fun sourceOf(number: Int): String {
        val folder = File("src/main/kotlin/lesson" + number.toString().padStart(2, '0'))
        val text = folder.listFiles()!!.single().readText().replace("\r\n", "\n")
        return text.substringAfter("\n").trim()
    }

    private fun printedBy(lesson: () -> Unit): String {
        val before = System.out
        val buffer = ByteArrayOutputStream()
        System.setOut(PrintStream(buffer, true, "UTF-8"))
        try {
            lesson()
        } finally {
            System.setOut(before)
        }
        return buffer.toString("UTF-8").replace("\r\n", "\n").lines().joinToString("\n") { it.trimEnd() }.trim()
    }

    @Test
    fun `every program in the guide is the lesson file`() {
        assertEquals(lessons.size, blocks.size)
        blocks.forEachIndexed { i, (program, _) -> assertEquals(sourceOf(i + 1), program, "lesson ${i + 1}") }
    }

    @Test
    fun `every output in the guide is what the lesson prints`() {
        blocks.forEachIndexed { i, (_, output) ->
            assertEquals(printedBy(lessons.getValue(i + 1)), output, "lesson ${i + 1}")
        }
    }
}
