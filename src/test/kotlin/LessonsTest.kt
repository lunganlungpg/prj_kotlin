import exercises.argMax
import exercises.initial
import exercises.isLeapYear
import exercises.mapTogether
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cbrt
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import lesson02.gcd
import lesson05.RunningStats
import lesson05.Vector
import lesson06.ComplexPair
import lesson06.OneReal
import lesson06.TwoReal
import lesson06.solve
import lesson11.X
import lesson11.derivative
import lesson11.invoke
import lesson11.newton
import lesson11.plus
import lesson11.times

class LessonsTest {
    private val random = Random(1)

    @Test
    fun `gcd divides both numbers and leaves coprime quotients`() = repeat(200) {
        val a = random.nextInt(1, 10_000)
        val b = random.nextInt(1, 10_000)
        val g = gcd(a, b)
        assertEquals(0, a % g)
        assertEquals(0, b % g)
        assertEquals(1, gcd(a / g, b / g))
    }

    @Test
    fun `vector addition is commutative and scaling scales the length`() = repeat(50) {
        val u = Vector(random.nextDouble(-9.0, 9.0), random.nextDouble(-9.0, 9.0))
        val v = Vector(random.nextDouble(-9.0, 9.0), random.nextDouble(-9.0, 9.0))
        assertEquals(u + v, v + u)
        assertEquals(3 * u.length, (u * -3.0).length, 1e-12)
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
    fun `solutions one to six`() {
        assertEquals("8 h 20 min", exercises.hoursAndMinutes(500))
        assertEquals(1024L, exercises.power(2, 10))
        assertEquals(49L, exercises.power(7))
        assertEquals(1L, exercises.power(5, 0))
        assertEquals(listOf(2000, 2024), listOf(1900, 2000, 2023, 2024).filter(::isLeapYear))
        assertEquals(listOf('A', '?', '?'), listOf(" ada", "  ", null).map(::initial))
        val i = exercises.Complex(0.0, 1.0)
        assertEquals(exercises.Complex(-1.0, 0.0), i * i)
        assertEquals(4 * PI, exercises.area(exercises.Circle(2.0)), 1e-12)
        assertEquals(6.0, exercises.area(exercises.Rectangle(2.0, 3.0)))
    }

    @Test
    fun `solutions seven to eleven`() {
        with(exercises.topWords("The bee and the ant and the fly", 3)) {
            assertEquals(listOf("the" to 3, "and" to 2, "ant" to 1), this)
        }
        assertEquals(listOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29), exercises.primes.take(10).toList())
        assertEquals(1, listOf(3, 9, 9, 1).argMax())
        assertNull(emptyList<Int>().argMax())
        runBlocking {
            assertEquals(listOf(1, 4, 9), listOf(1, 2, 3).mapTogether { delay(40L - 10 * it); it * it })
        }
        for (a in listOf(1e-3, 0.5, 1.0, 2.0, 27.0, 1e6)) {
            assertEquals(cbrt(a), exercises.cubeRoot(a)!!, 1e-9 * cbrt(a))
        }
    }
}
