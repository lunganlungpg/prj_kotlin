# A guide to Kotlin

1. [Values and types](#1-values-and-types)
2. [Functions](#2-functions)
3. [Control flow](#3-control-flow)
4. [Null safety](#4-null-safety)
5. [Classes](#5-classes)
6. [Sealed types and `when`](#6-sealed-types-and-when)
7. [Collections](#7-collections)
8. [Sequences](#8-sequences)
9. [Generics and errors](#9-generics-and-errors)
10. [Coroutines](#10-coroutines)
11. [Putting it together: Newton's method](#11-putting-it-together-newtons-method)
12. [Coming from Python or R](#12-coming-from-python-or-r)
13. [Where to go next](#13-where-to-go-next)

Every Kotlin block in lessons 1 to 11 is a complete program. To run one without installing anything, paste it into the [Kotlin Playground](https://play.kotlinlang.org/). The output follows each program. Each lesson ends with an exercise; answers are in [`Solutions.kt`](../src/main/kotlin/exercises/Solutions.kt).

**What Kotlin is.** Kotlin is a programming language from JetBrains with static types: the compiler knows the type of every value before the program runs, and refuses programs in which the types do not fit. It works out most types by itself, so programs stay short. Its best-known use is Android apps. It also runs on servers and desktops through the Java virtual machine, and can be compiled for iOS and the web.

## 1. Values and types

A program starts at `fun main()`. Names are declared with `val` or `var`.

```kotlin
fun main() {
    val crop = "wheat"       // val: set once
    var plots = 12           // var: can change
    plots += 3
    val area: Double = 2.5   // the type can be written, or left to the compiler
    println("$crop: $plots plots, ${plots * area} square metres")

    println(7 / 2)           // two Ints give an Int
    println(7 / 2.0)         // one Double is enough to get a Double
    println(plots.toDouble() / 2)

    val largest = Int.MAX_VALUE
    println(largest + 1)     // Int has 32 bits and wraps around
    println(largest + 1L)    // Long has 64 bits
    println(0.1 + 0.2 == 0.3)
}
```

```text
wheat: 15 plots, 37.5 square metres
3
3.5
7.5
-2147483648
2147483648
false
```

- Use `val` unless the value really has to change. The compiler reports an error if a `val` is set twice.
- `$name` puts a value into a text; `${...}` does the same for any expression.
- Dividing two `Int` values drops the remainder. Write `7 / 2.0` or `x.toDouble() / 2` for a decimal answer.
- `Int` covers $`-2^{31}`$ to $`2^{31}-1`$. Beyond that it wraps around **without a warning**. Use `Long` for large counts.
- `0.1` has no exact binary form, so compare `Double` values with a tolerance: `abs(a - b) < 1e-9`.

**Exercise.** Write `hoursAndMinutes(500)`, which gives `8 h 20 min`.

## 2. Functions

The type of each parameter is written after its name, and the type of the result after the brackets.

```kotlin
import kotlin.math.pow
import kotlin.math.round

// A default value makes a parameter optional.
fun compound(start: Double, rate: Double = 0.05, years: Int = 1): Double {
    return start * (1 + rate).pow(years)
}

// A function with a single expression needs no braces and no return.
tailrec fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

// An extension function adds a function to a type that already exists.
fun Double.rounded(digits: Int = 2): Double {
    val scale = 10.0.pow(digits)
    return round(this * scale) / scale
}

// A function can take another function as a parameter.
fun sumOver(range: IntRange, term: (Int) -> Double): Double {
    var total = 0.0
    for (k in range) total += term(k)
    return total
}

fun main() {
    println(compound(100.0).rounded())
    println(compound(100.0, years = 10).rounded())
    println(gcd(84, 36))
    println(sumOver(1..1000) { k -> 1.0 / (k * k) }.rounded(4))
}
```

```text
105.0
162.89
12
1.6439
```

- `compound(100.0, years = 10)` names one argument and leaves `rate` at its default.
- `gcd` uses Euclid's rule $`\gcd(a, b) = \gcd(b, a \bmod b)`$. With `tailrec` the compiler turns the recursion into a loop, so it cannot run out of stack.
- `k -> 1.0 / (k * k)` is a **lambda**, a function without a name. When a lambda is the last argument, it goes outside the brackets.
- The last line adds the first 1000 terms of $`\sum 1/k^2 = \pi^2/6 \approx 1.6449`$. The part left out is about $`1/1000`$.

**Exercise.** Write `power(base, exponent = 2)` for whole numbers. Can it need only about $`\log_2`$(exponent) steps?

## 3. Control flow

In Kotlin, `if` and `when` give back a value, so they can stand on the right of `=`.

```kotlin
// when is an expression: it gives back a value.
fun soilReaction(ph: Double): String = when {
    ph !in 0.0..14.0 -> "not a pH"
    ph < 6.5 -> "acidic"
    ph <= 7.5 -> "neutral"
    else -> "alkaline"
}

fun daysIn(month: Int): Int = when (month) {
    4, 6, 9, 11 -> 30
    2 -> 28
    in 1..12 -> 31
    else -> error("no month $month")
}

fun main() {
    for (ph in listOf(5.2, 7.0, 8.4, 15.0)) println("$ph is ${soilReaction(ph)}")

    println((1..12).sumOf { month -> daysIn(month) })

    for (i in 0..<3) print("$i ")            // 0, 1, 2
    for (i in 10 downTo 0 step 5) print("$i ")
    println()

    var n = 6
    var steps = 0
    while (n != 1) {
        n = if (n % 2 == 0) n / 2 else 3 * n + 1
        steps++
    }
    println("6 reaches 1 in $steps steps")
}
```

```text
5.2 is acidic
7.0 is neutral
8.4 is alkaline
15.0 is not a pH
365
0 1 2 10 5 0
6 reaches 1 in 8 steps
```

- `when` checks its branches from top to bottom and takes the first that fits.
- `1..12` includes 12. `0..<3` stops before 3, which suits positions in a list.
- `error("...")` stops the program with a message.
- The `while` loop follows the Collatz rule: halve an even number, turn an odd $`n`$ into $`3n+1`$.

**Exercise.** Write `isLeapYear(year)`. The years 2000 and 2024 are leap years, 1900 and 2023 are not.

## 4. Null safety

`null` means "no value". In many languages any variable may be null, and using it by mistake stops the program. In Kotlin, a type allows null only if it ends in `?`, and the compiler makes you deal with it.

```kotlin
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
```

```text
12 characters
0 characters
rain
(nothing)
[4.1, null, 3.8]
[4.1, 3.8]
74.5
null
0.0
```

| write | meaning when `note` is null |
| --- | --- |
| `note.length` | does not compile, because `note` may be null |
| `note?.length` | the result is null |
| `note?.length ?: 0` | the result is 0 |
| `note!!.length` | the program stops with a `NullPointerException` |

Avoid `!!`. After a check such as `if (note == null) return`, the compiler treats `note` as an ordinary `String`. This is called a **smart cast**.

**Exercise.** Write `initial(name: String?)`: the first letter as a capital, or `'?'` if there is none. Think of `"  "` as well as `null`.

## 5. Classes

A **data class** holds values. An ordinary class suits something with a state that changes.

```kotlin
import kotlin.math.sqrt

// A data class gets equals, hashCode, toString and copy for free.
data class Vector(val x: Double, val y: Double) {
    val length: Double get() = sqrt(x * x + y * y)

    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
    operator fun times(factor: Double) = Vector(x * factor, y * factor)
}

// An ordinary class can guard a state that changes.
class RunningStats {
    var count = 0
        private set
    var mean = 0.0
        private set
    private var squares = 0.0

    // Sample variance; it needs at least two values.
    val variance: Double? get() = if (count < 2) null else squares / (count - 1)

    fun add(value: Double) {
        require(value.isFinite()) { "value must be finite, got $value" }
        count++
        val before = value - mean
        mean += before / count
        squares += before * (value - mean)
    }
}

fun main() {
    val a = Vector(3.0, 4.0)
    println(a.length)
    println(a + a * 0.5)
    println(a == Vector(3.0, 4.0))
    println(a.copy(y = 0.0))

    val stats = RunningStats()
    println(stats.variance)
    for (value in listOf(2.0, 4.0, 6.0)) stats.add(value)
    println("n = ${stats.count}, mean = ${stats.mean}, variance = ${stats.variance}")
}
```

```text
5.0
Vector(x=4.5, y=6.0)
true
Vector(x=3.0, y=0.0)
null
n = 3, mean = 4.0, variance = 4.0
```

- The brackets after the class name declare the constructor and the properties together.
- `==` compares contents. To ask whether two names refer to the same object, use `===`.
- `operator fun plus` gives a meaning to `+` for this type.
- `private set` lets everyone read `count`, but only the class can change it.
- `require` rejects a bad argument at once, with a clear message.

`RunningStats` uses Welford's update, which needs no list of past values and stays accurate when the values are large and close together:

```math
m_n = m_{n-1} + \frac{x_n - m_{n-1}}{n}, \qquad
S_n = S_{n-1} + (x_n - m_{n-1})(x_n - m_n), \qquad
s^2 = \frac{S_n}{n-1} \quad (n \ge 2).
```

**Exercise.** Write a data class `Complex(re, im)` with `+` and `*`, and check that $`i \cdot i = -1`$.

## 6. Sealed types and `when`

A **sealed** type has a fixed list of subtypes. Use one when an answer is exactly one of several kinds, each with its own data. A quadratic equation with real coefficients has either two real roots, one repeated root, or a pair of complex roots:

```kotlin
import kotlin.math.sqrt

// Every possible kind of answer is listed here, and nowhere else.
sealed interface Roots
data class TwoReal(val low: Double, val high: Double) : Roots
data class OneReal(val root: Double) : Roots
data class ComplexPair(val real: Double, val imaginary: Double) : Roots

fun solve(a: Double, b: Double, c: Double): Roots {
    require(a != 0.0) { "a must not be zero" }
    val d = b * b - 4 * a * c
    return when {
        d < 0 -> ComplexPair(-b / (2 * a), sqrt(-d) / (2 * kotlin.math.abs(a)))
        d == 0.0 -> OneReal(-b / (2 * a))
        else -> {
            // Adding numbers of the same sign avoids losing digits.
            val q = if (b >= 0) -(b + sqrt(d)) / 2 else -(b - sqrt(d)) / 2
            val first = q / a
            val second = c / q
            TwoReal(minOf(first, second), maxOf(first, second))
        }
    }
}

// No else branch: the compiler checks that every case is covered.
fun explain(roots: Roots): String = when (roots) {
    is TwoReal -> "two real roots, ${roots.low} and ${roots.high}"
    is OneReal -> "one real root, ${roots.root}"
    is ComplexPair -> "complex roots, ${roots.real} +/- ${roots.imaginary}i"
}

fun main() {
    println(explain(solve(1.0, -3.0, 2.0)))
    println(explain(solve(1.0, 2.0, 1.0)))
    println(explain(solve(1.0, -2.0, 5.0)))
}
```

```text
two real roots, 1.0 and 2.0
one real root, -1.0
complex roots, 1.0 +/- 2.0i
```

- `explain` has no `else`. If you later add a fourth kind of `Roots`, the compiler marks every `when` that forgot it.
- Inside `is TwoReal ->`, the compiler knows the type, so `roots.low` is allowed.

The usual formula $`(-b \pm \sqrt{b^2-4ac})/2a`$ loses digits when $`b^2`$ is much larger than $`4ac`$, because it subtracts two nearly equal numbers. The program computes one root without a subtraction and finds the other from the product of the roots, $`x_1 x_2 = c/a`$.

**Exercise.** Write a sealed type `Shape` with `Circle` and `Rectangle`, and a function `area(shape)`.

## 7. Collections

Most work on lists needs no loop. Say what you want with `filter`, `map`, `groupBy` and their relatives.

```kotlin
import kotlin.math.round

data class Plot(val variety: String, val yieldTonnes: Double, val irrigated: Boolean)

fun Double.rounded(): Double = round(this * 100) / 100

fun main() {
    // Invented numbers, tonnes per hectare.
    val plots = listOf(
        Plot("A", 4.2, irrigated = true),
        Plot("B", 3.1, irrigated = false),
        Plot("A", 3.6, irrigated = false),
        Plot("B", 4.4, irrigated = true),
        Plot("C", 5.0, irrigated = true),
    )

    println(plots.filter { it.irrigated }.map { it.variety })
    println(plots.maxBy { it.yieldTonnes })
    println(plots.count { it.yieldTonnes > 4 })

    val means = plots
        .groupBy { it.variety }
        .mapValues { (_, group) -> group.map { it.yieldTonnes }.average().rounded() }
    println(means)

    for ((variety, mean) in means.entries.sortedByDescending { it.value }) {
        println("$variety $mean")
    }

    val (wet, dry) = plots.partition { it.irrigated }
    println("${wet.size} irrigated, ${dry.size} rainfed")

    val names = mutableListOf("A", "B")      // listOf gives a read-only list
    names += "C"
    println(names)
}
```

```text
[A, B, C]
Plot(variety=C, yieldTonnes=5.0, irrigated=true)
3
{A=3.9, B=3.75, C=5.0}
C 5.0
A 3.9
B 3.75
3 irrigated, 2 rainfed
[A, B, C]
```

- `it` is the name of a lambda's only parameter if you give no other.
- `(variety, mean)` takes a pair apart into two names.
- `listOf` gives a list that you can only read; `mutableListOf` gives one that you can change.

| to get | use |
| --- | --- |
| some of the elements | `filter`, `take`, `drop`, `distinct` |
| each element changed | `map`, `mapNotNull`, `zip` |
| one value | `sum`, `average`, `count`, `maxBy`, `fold` |
| groups | `groupBy`, `partition`, `chunked`, `windowed` |
| another order | `sorted`, `sortedBy`, `reversed`, `shuffled` |
| yes or no | `any`, `all`, `none`, `contains` |

`max`, `maxBy` and `first` stop with an exception on an empty list. `maxOrNull`, `maxByOrNull` and `firstOrNull` give null instead.

**Exercise.** Write `topWords(text, n)`, the `n` most frequent words with their counts.

## 8. Sequences

A list finishes one step for all elements before the next step starts. A **sequence** takes one element through all the steps, and stops as soon as it has enough.

```kotlin
fun main() {
    var calls = 0

    // A list finishes each step for all elements before the next step starts.
    val fromList = (1..20).toList()
        .map { calls++; it * it }
        .filter { calls++; it % 2 == 0 }
        .take(3)
    println("list:     $fromList after $calls calls")

    // A sequence takes one element through all steps, and stops when it can.
    calls = 0
    val fromSequence = (1..20).asSequence()
        .map { calls++; it * it }
        .filter { calls++; it % 2 == 0 }
        .take(3)
        .toList()
    println("sequence: $fromSequence after $calls calls")

    // A sequence may be infinite, because nothing is computed before it is needed.
    val fibonacci = sequence {
        var a = 0L
        var b = 1L
        while (true) {
            yield(a)
            val next = a + b
            a = b
            b = next
        }
    }
    println(fibonacci.take(10).toList())
    println(fibonacci.first { it > 1_000_000 })
}
```

```text
list:     [4, 16, 36] after 40 calls
sequence: [4, 16, 36] after 12 calls
[0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
1346269
```

![For the same three results, a list makes 40 calls and a sequence makes 12](../figures/list_or_sequence.svg)

*The same task with a list and with a sequence. The sequence stops at 6, where it has its third even square.*

Use a sequence when the data are large and there are several steps, when you need only the first few results, or when there is no natural end. For short lists, plain lists are simpler and often faster.

**Exercise.** Write `primes`, a sequence of all prime numbers, and take the first ten.

## 9. Generics and errors

A **generic** function works for many types. `T` stands for the type, and `T : Comparable<T>` limits it to types that have an order.

```kotlin
// T stands for any type whose values can be compared.
fun <T : Comparable<T>> List<T>.isSorted(): Boolean =
    zipWithNext().all { (left, right) -> left <= right }

// Works for any type, as long as the caller says how to turn it into a number.
fun <T> List<T>.weightedMean(value: (T) -> Double, weight: (T) -> Double): Double {
    require(isNotEmpty()) { "the list is empty" }
    val total = sumOf(weight)
    require(total > 0) { "the weights must add up to more than zero" }
    return sumOf { value(it) * weight(it) } / total
}

fun main() {
    println(listOf(1, 2, 2, 5).isSorted())
    println(listOf("pea", "bean").isSorted())

    val marks = listOf("theory" to 80.0, "practical" to 50.0)
    println(marks.weightedMean({ it.second }, { if (it.first == "theory") 2.0 else 1.0 }))

    // try is an expression too.
    val parsed = try {
        "12a".toInt()
    } catch (e: NumberFormatException) {
        -1
    }
    println(parsed)

    // runCatching keeps the success or the failure as a value.
    val result = runCatching { emptyList<Double>().weightedMean({ it }, { 1.0 }) }
    println(result.isSuccess)
    println(result.exceptionOrNull()?.message)
}
```

```text
true
false
70.0
-1
false
the list is empty
```

There are three ways to report that something went wrong. Choose by who has to deal with it:

| situation | use |
| --- | --- |
| no answer is an ordinary outcome | return null, as `toIntOrNull` does |
| several outcomes, each with details | a sealed type (lesson 6) |
| the caller made a mistake | `require`, which throws an exception |

**Exercise.** Write `argMax()` for a list of any comparable type: the position of the largest element, or null if the list is empty.

## 10. Coroutines

A **coroutine** is a piece of work that can pause and let other work use its thread. It suits programs that wait: for a network, a file or a user.

```kotlin
import kotlin.time.measureTimedValue
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// suspend: this function may pause without blocking its thread.
suspend fun readSensor(name: String, wait: Long): String {
    delay(wait)              // stands in for a slow network call
    return "$name ready"
}

suspend fun oneByOne(): List<String> =
    listOf(readSensor("soil", 300), readSensor("air", 200), readSensor("light", 100))

suspend fun together(): List<String> = coroutineScope {
    val soil = async { readSensor("soil", 300) }
    val air = async { readSensor("air", 200) }
    val light = async { readSensor("light", 100) }
    listOf(soil.await(), air.await(), light.await())
}

fun main() = runBlocking {
    val (first, slow) = measureTimedValue { oneByOne() }
    val (second, fast) = measureTimedValue { together() }
    println(first)
    println(first == second)
    println("together was faster: ${fast < slow}")
}
```

```text
[soil ready, air ready, light ready]
true
together was faster: true
```

- `suspend` marks a function that may pause. Only a coroutine or another `suspend` function can call it.
- `async` starts work and returns at once; `await` waits for its result.
- `coroutineScope` ends only when everything started inside it has ended. If one part fails, the others are cancelled, so no work is left running unnoticed.

With waits $`w_1, \dots, w_n`$, one after another takes about $`\sum w_i`$ and together about $`\max w_i`$: here 600 ms and 300 ms. This holds for **waiting**. Heavy computation needs several threads as well, which `withContext(Dispatchers.Default)` provides.

**Exercise.** Write `mapTogether`, a version of `map` for lists that handles all elements at the same time.

## 11. Putting it together: Newton's method

Newton's method looks for a root of $`f`$ by following the tangent to where it crosses zero:

```math
x_{n+1} = x_n - \frac{f(x_n)}{f'(x_n)} , \qquad f'(x_n) \ne 0 .
```

It needs the derivative. The program finds that itself, exactly, with the rules $`(u+v)' = u' + v'`$ and $`(uv)' = u'v + uv'`$. It uses sealed types, operators, extension functions, recursion and null safety.

```kotlin
import kotlin.math.abs
import kotlin.math.max

// A formula is a tree: a number, x, a sum or a product.
sealed interface Formula
data object X : Formula
data class Number(val value: Double) : Formula
data class Sum(val left: Formula, val right: Formula) : Formula
data class Product(val left: Formula, val right: Formula) : Formula

operator fun Formula.plus(other: Formula): Formula = Sum(this, other)
operator fun Formula.plus(number: Double): Formula = Sum(this, Number(number))
operator fun Formula.times(other: Formula): Formula = Product(this, other)
operator fun Double.times(formula: Formula): Formula = Product(Number(this), formula)

// Calling a formula like a function: f(2.0)
operator fun Formula.invoke(x: Double): Double = when (this) {
    X -> x
    is Number -> value
    is Sum -> left(x) + right(x)
    is Product -> left(x) * right(x)
}

fun Formula.derivative(): Formula = when (this) {
    X -> Number(1.0)
    is Number -> Number(0.0)
    is Sum -> left.derivative() + right.derivative()
    is Product -> left.derivative() * right + left * right.derivative()
}

// All the points visited, or null if the method does not settle.
fun newton(f: Formula, start: Double, tolerance: Double = 1e-12, maxSteps: Int = 50): List<Double>? {
    val slope = f.derivative()
    val visited = mutableListOf(start)
    repeat(maxSteps) {
        val x = visited.last()
        if (f(x) == 0.0) return visited
        val next = x - f(x) / slope(x)
        if (!next.isFinite()) return null
        visited += next
        if (abs(next - x) <= tolerance * max(1.0, abs(next))) return visited
    }
    return null
}

fun main() {
    val f = X * X + -2.0
    println(f.derivative()(3.0))
    newton(f, start = 1.0)?.forEach { println(it) }

    val g = X * X * X + -2.0 * X + 2.0
    println(newton(g, start = 0.0))          // jumps between 0 and 1 for ever
    println(newton(g, start = -2.0)?.last())
}
```

```text
6.0
1.0
1.5
1.4166666666666667
1.4142156862745099
1.4142135623746899
1.4142135623730951
1.414213562373095
null
-1.7692923542386314
```

![Newton's method settles for one function and jumps between two points for another](../figures/newton.svg)

*Left: near a simple root, the number of correct digits roughly doubles at each step. Right: from 0 the tangent leads to 1, and from 1 back to 0.*

The method does not always settle. This is why `newton` returns `List<Double>?`: the `?` makes every caller think about failure.

**Exercise.** Use `newton` to find the cube root of a positive number $`a`$, as the root of $`x^3 - a`$.

## 12. Coming from Python or R

| | Python | R | Kotlin |
| --- | --- | --- | --- |
| constant, variable | `x = 1` | `x <- 1` | `val x = 1`, `var x = 1` |
| function | `def f(x): return x + 1` | `f <- function(x) x + 1` | `fun f(x: Int) = x + 1` |
| lambda | `lambda x: x + 1` | `\(x) x + 1` | `{ x: Int -> x + 1 }` |
| first element | `v[0]` | `v[1]` | `v[0]` |
| map | `[f(x) for x in v]` | `sapply(v, f)` | `v.map { f(it) }` |
| filter | `[x for x in v if x > 0]` | `v[v > 0]` | `v.filter { it > 0 }` |
| 1, 2, 3 | `range(1, 4)` | `1:3` | `1..3` |
| whole-number division | `7 // 2` | `7 %/% 2` | `7 / 2` |
| text with a value | `f"n = {n}"` | `paste0("n = ", n)` | `"n = $n"` |
| missing value | `None` | `NULL`, `NA` | `null` |
| named values | `{"a": 1}` | `c(a = 1)` | `mapOf("a" to 1)` |

Two differences to watch. For negative numbers, Python and R round whole-number division down and Kotlin rounds it towards zero: `-7 / 2` is `-3`. And arithmetic on lists is not element by element as in R: write `v.map { it * 2 }`.

## 13. Where to go next

- **Practise:** the [Kotlin koans](https://kotlinlang.org/docs/koans.html) are short exercises that check your answer in the browser.
- **Look things up:** the [official documentation](https://kotlinlang.org/docs/home.html).
- **Make an Android app:** start with [Kotlin for Android](https://developer.android.com/kotlin). Screens are written in Kotlin with Jetpack Compose. Lessons 4, 6 and 10 matter most there: a missing value, a screen that is loading, ready or failed, and work that must not freeze the screen.
