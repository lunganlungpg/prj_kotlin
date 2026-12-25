package practice

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class Lesson15Check {
    @Test
    fun `leaves out missing yields`() {
        val means = meanYields(File("data/plots.csv"))
        assertEquals(setOf("A", "B"), means.keys)
        assertEquals(9.5 / 3, means.getValue("A"), 1e-9)
        assertEquals(2.5, means.getValue("B"), 1e-9)
    }

    @Test
    fun `leaves out a variety with no yield`() {
        val file = File.createTempFile("plots", ".csv")
        try {
            file.writeText("plot,variety,nitrogen,yield\n1,A,0,2.0\n2,C,0,NA\n")
            assertEquals(mapOf("A" to 2.0), meanYields(file))
        } finally {
            file.delete()
        }
    }
}
