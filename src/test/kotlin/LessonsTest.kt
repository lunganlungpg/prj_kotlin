import java.io.File
import kotlin.math.abs
import kotlin.math.pow
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue
import lesson06.Vector
import lesson07.RunningStats
import lesson08.ComplexPair
import lesson08.OneReal
import lesson08.TwoReal
import lesson08.solve
import lesson15.csv
import lesson15.read
import lesson16.Matrix
import lesson16.leastSquares
import lesson17.binomial
import lesson18.X
import lesson18.derivative
import lesson18.invoke
import lesson18.newton
import lesson18.plus
import lesson18.times

class LessonsTest {
    private val random = Random(1)

    @Test
    fun `vector addition is commutative and obeys the triangle inequality`() = repeat(50) {
        val u = Vector(random.nextDouble(-9.0, 9.0), random.nextDouble(-9.0, 9.0))
        val v = Vector(random.nextDouble(-9.0, 9.0), random.nextDouble(-9.0, 9.0))
        assertEquals(u + v, v + u)
        assertTrue((u + v).length <= u.length + v.length + 1e-12)
    }

    @Test
    fun `running statistics match the textbook formulas even with a large offset`() {
        val values = List(500) { 1e6 + random.nextDouble() }
        val stats = RunningStats().apply { values.forEach(::add) }
        val mean = values.average()
        assertEquals(mean, stats.mean, 1e-8)
        assertEquals(values.sumOf { (it - mean) * (it - mean) } / 499, stats.variance!!, 1e-9)
        assertNull(RunningStats().variance)
        assertFailsWith<IllegalArgumentException> { stats.add(Double.NaN) }
    }

    @Test
    fun `roots satisfy sum and product rules`() = repeat(300) {
        val a = random.nextDouble(0.1, 5.0) * if (random.nextBoolean()) 1 else -1
        val b = random.nextDouble(-5.0, 5.0)
        val c = random.nextDouble(-5.0, 5.0)
        val (sum, product) = when (val r = solve(a, b, c)) {
            is TwoReal -> {
                assertTrue(r.low <= r.high)
                r.low + r.high to r.low * r.high
            }
            is OneReal -> 2 * r.root to r.root * r.root
            is ComplexPair -> {
                assertTrue(r.imaginary > 0)
                2 * r.real to r.real * r.real + r.imaginary * r.imaginary
            }
        }
        assertEquals(-b / a, sum, 1e-9 * (1 + abs(b / a)))
        assertEquals(c / a, product, 1e-9 * (1 + abs(c / a)))
    }

    @Test
    fun `small root keeps its digits`() {
        val roots = solve(1.0, 1e8, 1.0) as TwoReal
        assertEquals(-1e-8, roots.high, 1e-22)
    }

    @Test
    fun `a root at zero is 0 and not minus 0`() {
        assertEquals(TwoReal(-1.0, 0.0), solve(1.0, 1.0, 0.0))
        assertEquals(TwoReal(0.0, 2.0), solve(-1.0, 2.0, 0.0))
        assertEquals(TwoReal(0.0, 3.0), solve(1.0, -3.0, 0.0))
        assertEquals(OneReal(0.0), solve(1.0, 0.0, 0.0))
        assertEquals(ComplexPair(0.0, 1.0), solve(1.0, 0.0, 1.0))
    }

    @Test
    fun `derivative agrees with a central difference`() {
        val f = X * X * X + -2.0 * X + 2.0
        val slope = f.derivative()
        val h = 1e-5
        for (x in listOf(-2.0, -0.3, 0.0, 1.7)) {
            assertEquals((f(x + h) - f(x - h)) / (2 * h), slope(x), 1e-8)
        }
    }

    @Test
    fun `newton gives null on a cycle and on a flat start`() {
        assertNull(newton(X * X * X + -2.0 * X + 2.0, start = 0.0))
        assertNull(newton(X * X + 1.0, start = 0.0))
        assertEquals(listOf(0.0), newton(X * X, start = 0.0))
    }

    @Test
    fun `least squares leaves residuals at right angles to every column`() {
        val x = Matrix(12, 4) { i, j -> if (j == 0) 1.0 else (i / 11.0).pow(j) }
        val y = DoubleArray(12) { random.nextDouble(-1.0, 1.0) }
        val fitted = x * leastSquares(x, y)
        for (j in 0..<4) {
            assertEquals(0.0, y.indices.sumOf { i -> x[i, j] * (y[i] - fitted[i]) }, 1e-12)
        }
    }

    @Test
    fun `least squares recovers exact coefficients and refuses dependent columns`() {
        val b = doubleArrayOf(2.0, -1.0, 0.5)
        val x = Matrix(9, 3) { i, j -> i.toDouble().pow(j) }
        leastSquares(x, x * b).forEachIndexed { j, value -> assertEquals(b[j], value, 1e-10) }
        val twice = Matrix(5, 2) { i, j -> (j + 1) * (i + 1.0) }
        assertFailsWith<IllegalArgumentException> { leastSquares(twice, DoubleArray(5)) }
        val zero = Matrix(5, 1) { _, _ -> 0.0 }
        assertFailsWith<IllegalArgumentException> { leastSquares(zero, DoubleArray(5)) }
    }

    @Test
    fun `binomial probabilities add up to one and have the right mean`() {
        val chances = (0..20).map { binomial(20, it, 0.3) }
        assertEquals(1.0, chances.sum(), 1e-12)
        assertEquals(6.0, chances.withIndex().sumOf { (k, p) -> k * p }, 1e-12)
    }

    @Test
    fun `the csv text in lesson 15 is the data file`() {
        assertEquals(File("data/plots.csv").readText().replace("\r\n", "\n").trim(), csv)
    }

    @Test
    fun `lesson 15 names the line of a mistake, also after blank lines`() {
        fun message(vararg lines: String) = assertFailsWith<IllegalArgumentException> { read(lines.toList()) }.message
        assertEquals("line 2 has 3 fields, not 4", message("header", "7,A,60"))
        assertEquals("line 5 has 3 fields, not 4", message("header", "1,A,0,2.0", "", "  ", "7,A,60"))
        assertEquals("line 3: high is not a number", message("header", "", "1,A,0,high"))
        for (text in listOf("NaN", "Infinity", "n/a", "")) {
            assertEquals("line 2: $text is not a number", message("header", "1,A,0,$text"))
        }
        assertEquals("line 2: much is not a number", message("header", "1,A,much,2.0"))
    }
}
