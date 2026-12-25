import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import site.fill
import site.lessonFolder
import site.printedBy
import site.sourceOf
import site.titles

/** Keeps the guide and the practice page honest: they show the real programs and what these print. */
class GuideTest {
    private fun text(path: String) = File(path).readText().replace("\r\n", "\n")
    private val guide = text("docs/guide.md")
    private val block = "```kotlin\\n((?:(?!```)[\\s\\S])*)\\n```"
    private val programs = Regex("$block\\n\\n<details>\\n<summary>[^\\n]*</summary>\\n\\n```text\\n([\\s\\S]*?)\\n```")
        .findAll(guide).map { it.groupValues[1] to it.groupValues[2] }.toList()

    @Test
    fun `every program in the guide is the lesson file`() {
        assertEquals(lessons.size, programs.size)
        programs.forEachIndexed { i, (program, _) -> assertEquals(sourceOf(lessonFolder(i + 1)), program, "lesson ${i + 1}") }
    }

    @Test
    fun `every output in the guide is what the lesson prints`() {
        programs.forEachIndexed { i, (_, output) ->
            assertEquals(printedBy(lessons.getValue(i + 1)), output, "lesson ${i + 1}")
        }
    }

    @Test
    fun `the parts of the app in the guide are in the app`() {
        val app = text("android/app/src/main/kotlin/readings/Entry.kt") + text("android/app/src/main/kotlin/readings/MainActivity.kt")
        val parts = Regex(block).findAll(guide.substringAfter("## 19.")).map { it.groupValues[1] }.toList()
        assertEquals(2, parts.size)
        for (part in parts) assertTrue(part in app, "not in the app:\n$part")
    }

    @Test
    fun `the practice page is up to date`() {
        assertEquals(lessons.size, titles.size)
        val page = text("docs/practice.html")
        assertTrue(fill(page) == page, "run ./gradlew site")
    }
}
