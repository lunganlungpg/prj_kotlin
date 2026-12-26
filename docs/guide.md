# A guide to Kotlin

**Basics:** [1 Values](#1-values-and-types) · [2 Numbers](#2-numbers) · [3 Functions](#3-functions) · [4 Decisions and loops](#4-decisions-and-loops) · [5 Null safety](#5-null-safety)

**Your own types:** [6 Data classes](#6-data-classes) · [7 Classes that remember](#7-classes-that-remember) · [8 Sealed types](#8-sealed-types)

**Working with many values:** [9 Lambdas](#9-lambdas-and-extensions) · [10 Collections](#10-collections) · [11 Sequences](#11-sequences) · [12 Generics](#12-generics) · [13 Errors](#13-errors) · [14 Coroutines](#14-coroutines)

**Kotlin for science:** [15 Field data](#15-field-data) · [16 Least squares](#16-least-squares) · [17 Simulation](#17-simulation) · [18 Newton's method](#18-newtons-method) · [19 An Android app](#19-an-android-app)

**Reference:** [Coming from Python or R](#coming-from-python-or-r) · [Where to go next](#where-to-go-next)

## How to use this guide

Kotlin is a programming language from JetBrains with **static types**: the compiler knows the type of every value before the program runs, and refuses programs in which the types do not fit. It works out most types by itself, so programs stay short. It is best known for Android apps, and also runs on servers, desktops, iOS and the web.

Each lesson has the same four steps:

1. **Predict.** Read the program and decide what it prints. Write it down.
2. **Run.** Open the answer and compare. Where you were wrong, find out why.
3. **Change.** Follow the suggestion under the program, and predict again before you run it.
4. **Make.** Do the exercise, and let the checks tell you whether it is right.

Every program in lessons 1 to 18 is complete. To run one without installing anything, paste it into the [Kotlin Playground](https://play.kotlinlang.org/).

For the exercises you need the repository on your computer ([how to get it](../README.md#run)). Each one is a file in [`exercises/start`](../exercises/start). Replace `TODO(...)` with your own code, then check one lesson, here lesson 1, with

```bash
./gradlew practice --tests "*Lesson01*"
```

The checks fail until your code is right. That is how they are meant to start. If you are stuck, look at [`exercises/solutions`](../exercises/solutions).

# Basics

## 1. Values and types

A program starts at `fun main()`. Names are declared with `val` or `var`.

```kotlin
fun main() {
    val crop = "wheat"       // val: set once
    var plots = 12           // var: can change
    plots += 3
    println("$crop: $plots plots")

    val area: Double = 2.5   // the type can be written, or left to the compiler
    println("total area ${plots * area}")
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
wheat: 15 plots
total area 37.5
```

</details>

- Use `val` unless the value really has to change. The compiler reports an error if a `val` is set twice.
- `$name` puts a value into a text; `${...}` does the same for any expression.

**Change.** Make `plots` a `val`. What does the compiler say, and about which line?

**Make.** [`Lesson01.kt`](../exercises/start/Lesson01.kt): a label such as `wheat: 12 plots`.

## 2. Numbers

`Int` holds whole numbers, `Double` numbers with decimals. The type decides what an operation does.

```kotlin
fun main() {
    println(7 / 2)           // two Ints give an Int
    println(7 % 2)           // the remainder
    println(7 / 2.0)         // one Double is enough to get a Double

    val largest = Int.MAX_VALUE
    println(largest + 1)     // Int has 32 bits and wraps around
    println(largest + 1L)    // Long has 64 bits

    println(0.1 + 0.2 == 0.3)
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
3
1
3.5
-2147483648
2147483648
false
```

</details>

- Dividing two `Int` values drops the remainder. Write `7 / 2.0` or `x.toDouble() / 2` for a decimal answer.
- `Int` covers $`-2^{31}`$ to $`2^{31}-1`$. Beyond that it wraps around **without a warning**. Use `Long` for large counts.
- `0.1` has no exact binary form, so compare `Double` values with a tolerance: `abs(a - b) < 1e-9`.

**Change.** Write `-7 / 2`. Python and R round whole-number division down. Does Kotlin?

**Make.** [`Lesson02.kt`](../exercises/start/Lesson02.kt): 500 minutes as `8 h 20 min`.

## 3. Functions

The type of each parameter follows its name, and the type of the result follows the brackets.

```kotlin
fun area(length: Double, width: Double): Double {
    return length * width
}

// One expression needs no braces and no return. The width is now optional.
fun fence(length: Double, width: Double = length) = 2 * (length + width)

fun main() {
    println(area(5.0, 2.0))
    println(fence(5.0, 2.0))
    println(fence(5.0))
    println(fence(width = 1.0, length = 4.0))
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
10.0
14.0
20.0
10.0
```

</details>

- A parameter with a default can be left out.
- With names, the arguments may come in any order. Names also make a call easier to read.

**Change.** Remove `= length` from `fence`. Which calls stop compiling?

**Make.** [`Lesson03.kt`](../exercises/start/Lesson03.kt): simple interest, with defaults for the rate and the years.

## 4. Decisions and loops

In Kotlin, `if` and `when` give back a value, so they can stand on the right of `=`.

```kotlin
// when is an expression: it gives back a value.
fun soilReaction(ph: Double): String = when {
    ph < 6.5 -> "acidic"
    ph <= 7.5 -> "neutral"
    else -> "alkaline"
}

fun main() {
    println(soilReaction(5.2))
    println(soilReaction(7.5))

    for (i in 1..3) print("$i ")             // includes 3
    for (i in 0..<3) print("$i ")            // stops before 3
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

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
acidic
neutral
1 2 3 0 1 2
6 reaches 1 in 8 steps
```

</details>

- `when` checks its branches from top to bottom and takes the first that fits.
- `1..3` includes 3. `0..<3` stops before it, which suits positions in a list.
- The `while` loop follows the Collatz rule: halve an even number, turn an odd $`n`$ into $`3n+1`$.

**Change.** Swap the first two branches of `when`. What does a pH of 5.2 give now?

**Make.** [`Lesson04.kt`](../exercises/start/Lesson04.kt): find leap years.

## 5. Null safety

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
    return note.substringBefore(' ')
}

fun main() {
    println(describe("rain at noon"))
    println(describe(null))
    println(firstWord("rain at noon"))
    println(firstWord(null))
    println("4.1".toDoubleOrNull())
    println("missing".toDoubleOrNull())
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
12 characters
0 characters
rain
(nothing)
4.1
null
```

</details>

| write | meaning when `note` is null |
| --- | --- |
| `note.length` | does not compile, because `note` may be null |
| `note?.length` | the result is null |
| `note?.length ?: 0` | the result is 0 |
| `note!!.length` | the program stops with a `NullPointerException` |

Avoid `!!`. After a check such as `if (note == null) return`, the compiler treats `note` as an ordinary `String`. This is called a **smart cast**.

**Change.** Delete the line with `if (note == null)`. Read what the compiler says.

**Make.** [`Lesson05.kt`](../exercises/start/Lesson05.kt): the first letter of a name that may be missing.

# Your own types

## 6. Data classes

A **data class** holds values that belong together.

```kotlin
import kotlin.math.sqrt

data class Vector(val x: Double, val y: Double) {
    val length: Double get() = sqrt(x * x + y * y)

    operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
}

fun main() {
    val a = Vector(3.0, 4.0)
    println(a)
    println(a.length)
    println(a + Vector(1.0, 0.0))
    println(a == Vector(3.0, 4.0))
    println(a.copy(y = 0.0))
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
Vector(x=3.0, y=4.0)
5.0
Vector(x=4.0, y=4.0)
true
Vector(x=3.0, y=0.0)
```

</details>

- The brackets after the class name declare the constructor and the properties together.
- You get a readable text form, `==` by contents and `copy` for free. To ask whether two names refer to the same object, use `===`.
- `operator fun plus` gives a meaning to `+` for this type.
- `length` is computed each time it is asked for.

**Change.** Remove the word `data`. Which lines print something else, and which no longer compiles?

**Make.** [`Lesson06.kt`](../exercises/start/Lesson06.kt): complex numbers with `+` and `*`.

## 7. Classes that remember

An ordinary class suits something that changes over time. It can guard its own state.

```kotlin
class RunningStats {
    var count = 0
        private set
    var mean = 0.0
        private set
    private var squares = 0.0

    // Sample variance; it needs at least two values.
    val variance: Double? get() = if (count < 2) null else squares / (count - 1)

    fun add(value: Double) {
        // Step 1: refuse what would spoil every later result
        require(value.isFinite()) { "value must be finite, got $value" }
        // Step 2: move the mean towards the new value
        count++
        val before = value - mean
        mean += before / count
        // Step 3: update the sum of squares with the old and the new distance
        squares += before * (value - mean)
    }
}

fun main() {
    val stats = RunningStats()
    println(stats.variance)
    stats.add(2.0)
    stats.add(4.0)
    stats.add(6.0)
    println("n = ${stats.count}, mean = ${stats.mean}, variance = ${stats.variance}")
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
null
n = 3, mean = 4.0, variance = 4.0
```

</details>

- `private set` lets everyone read `count`, but only the class can change it.
- `require` refuses a bad argument at once, with a clear message.

This is Welford's method. It needs no list of past values, and stays accurate when the values are large and close together:

```math
m_n = m_{n-1} + \frac{x_n - m_{n-1}}{n}, \qquad
S_n = S_{n-1} + (x_n - m_{n-1})(x_n - m_n), \qquad
s^2 = \frac{S_n}{n-1} \quad (n \ge 2).
```

**Change.** Add 1,000,000,000 to each of the three values. What should happen to the mean and to the variance?

**Make.** [`Lesson07.kt`](../exercises/start/Lesson07.kt): remember the lowest and the highest value.

## 8. Sealed types

A **sealed** type has a fixed list of subtypes. Use one when an answer is exactly one of several kinds, each with its own data. A quadratic equation with real coefficients has two real roots, one repeated root, or a pair of complex roots:

```kotlin
import kotlin.math.abs
import kotlin.math.sqrt

// Every possible kind of answer is listed here, and nowhere else.
sealed interface Roots
data class TwoReal(val low: Double, val high: Double) : Roots
data class OneReal(val root: Double) : Roots
data class ComplexPair(val real: Double, val imaginary: Double) : Roots

fun solve(a: Double, b: Double, c: Double): Roots {
    require(a != 0.0) { "a must not be zero" }
    // Step 1: the discriminant decides the kind of answer
    val d = b * b - 4 * a * c
    // Step 2: compute the roots of that kind; + 0.0 turns -0.0 into 0.0
    return when {
        d < 0 -> ComplexPair(-b / (2 * a) + 0.0, sqrt(-d) / (2 * abs(a)))
        d == 0.0 -> OneReal(-b / (2 * a) + 0.0)
        else -> {
            // Adding numbers of the same sign avoids losing digits.
            val q = if (b >= 0) -(b + sqrt(d)) / 2 else -(b - sqrt(d)) / 2
            val first = q / a
            val second = c / q + 0.0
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

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
two real roots, 1.0 and 2.0
one real root, -1.0
complex roots, 1.0 +/- 2.0i
```

</details>

- `explain` has no `else`. If you later add a fourth kind of `Roots`, the compiler marks every `when` that forgot it.
- Inside `is TwoReal ->`, the compiler knows the type, so `roots.low` is allowed.

The usual formula $`(-b \pm \sqrt{b^2-4ac})/2a`$ loses digits when $`b^2`$ is much larger than $`4ac`$, because it subtracts two nearly equal numbers. The program computes one root without a subtraction and finds the other from the product of the roots, $`x_1 x_2 = c/a`$.

A `Double` has two zeros, `0.0` and `-0.0`. Without `+ 0.0`, the equation $`x^2 + x = 0`$ would print the root `-0.0`, and `TwoReal(-1.0, -0.0) == TwoReal(-1.0, 0.0)` is `false`, because a data class compares its values with `equals`.

**Change.** Remove the line `is OneReal -> ...` from `explain`. What does the compiler say?

**Make.** [`Lesson08.kt`](../exercises/start/Lesson08.kt): the area of a circle or a rectangle.

# Working with many values

## 9. Lambdas and extensions

A **lambda** is a function without a name. You can store it, or hand it to another function.

```kotlin
// This function takes another function as its last parameter.
fun sumOver(range: IntRange, term: (Int) -> Double): Double {
    var total = 0.0
    for (k in range) total += term(k)
    return total
}

// An extension function adds a function to a type that already exists.
fun Int.squared(): Int = this * this

fun main() {
    val half = { k: Int -> k / 2.0 }         // a lambda: a function without a name
    println(half(5))
    println(sumOver(1..4, half))
    println(sumOver(1..4) { k -> 1.0 / k.squared() })
    println(7.squared())
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
2.5
5.0
1.4236111111111112
49
```

</details>

- When a lambda is the last argument, it goes outside the brackets.
- `7.squared()` reads like a built-in function, but it is yours.

**Change.** Add up to 1000 instead of 4 in the third line of output. The sum $`\sum 1/k^2`$ goes to $`\pi^2/6 \approx 1.6449`$. How close do you get?

**Make.** [`Lesson09.kt`](../exercises/start/Lesson09.kt): `productOver`, which multiplies instead of adding.

## 10. Collections

Most work on lists needs no loop. Say what you want with `filter`, `map`, `groupBy` and their relatives.

```kotlin
data class Plot(val variety: String, val yieldTonnes: Double, val irrigated: Boolean)

fun main() {
    // Invented numbers, tonnes per hectare.
    val plots = listOf(
        Plot("A", 4.5, irrigated = true),
        Plot("B", 3.0, irrigated = false),
        Plot("A", 3.5, irrigated = false),
        Plot("B", 4.5, irrigated = true),
        Plot("C", 5.0, irrigated = true),
    )

    println(plots.filter { it.irrigated }.map { it.variety })
    println(plots.count { it.yieldTonnes > 4 })

    val means = plots
        .groupBy { it.variety }
        .mapValues { (_, group) -> group.map { it.yieldTonnes }.average() }
    println(means)

    for ((variety, mean) in means.entries.sortedByDescending { it.value }) {
        println("$variety $mean")
    }
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
[A, B, C]
3
{A=4.0, B=3.75, C=5.0}
C 5.0
A 4.0
B 3.75
```

</details>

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

**Change.** Print the mean yield of irrigated and of rainfed plots.

**Make.** [`Lesson10.kt`](../exercises/start/Lesson10.kt): the most frequent words of a text.

## 11. Sequences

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

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
list:     [4, 16, 36] after 40 calls
sequence: [4, 16, 36] after 12 calls
[0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
1346269
```

</details>

![For the same three results, a list makes 40 calls and a sequence makes 12](../figures/list_or_sequence.svg)

*The same task with a list and with a sequence. The sequence stops at 6, where it has its third even square.*

Use a sequence when the data are large and there are several steps, when you need only the first few results, or when there is no natural end. For short lists, plain lists are simpler and often faster.

**Change.** Take 5 instead of 3. Predict both counts first.

**Make.** [`Lesson11.kt`](../exercises/start/Lesson11.kt): all prime numbers.

## 12. Generics

A **generic** function works for many types. `T` stands for the type, and `T : Comparable<T>` limits it to types that have an order.

```kotlin
// T stands for any type at all.
fun <T> List<T>.second(): T? = if (size < 2) null else this[1]

// T stands for any type whose values can be compared.
fun <T : Comparable<T>> List<T>.isSorted(): Boolean =
    zipWithNext().all { (left, right) -> left <= right }

fun main() {
    println(listOf("pea", "bean").second())
    println(listOf(3.5).second())
    println(listOf(1, 2, 2, 5).isSorted())
    println(listOf("pea", "bean").isSorted())
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
bean
null
true
false
```

</details>

**Change.** Call `isSorted()` on a list of `Vector` from lesson 6. Why does the compiler refuse?

**Make.** [`Lesson12.kt`](../exercises/start/Lesson12.kt): the position of the largest element.

## 13. Errors

An **exception** stops a function and goes to whoever called it, until someone catches it.

```kotlin
fun yieldPerHectare(kilograms: Double, squareMetres: Double): Double {
    require(squareMetres > 0) { "area must be positive, got $squareMetres" }
    return kilograms / squareMetres * 10
}

fun main() {
    println(yieldPerHectare(4.5, 10.0))      // tonnes per hectare

    // try is an expression: it gives back a value either way.
    val answer = try {
        yieldPerHectare(4.5, 0.0)
    } catch (e: IllegalArgumentException) {
        println("refused: ${e.message}")
        null
    }
    println(answer)

    // runCatching keeps the success or the failure as a value.
    val result = runCatching { yieldPerHectare(4.5, -1.0) }
    println(result.isSuccess)
    println(result.getOrDefault(0.0))
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
4.5
refused: area must be positive, got 0.0
null
false
0.0
```

</details>

There are three ways to report that something went wrong. Choose by who has to deal with it:

| situation | use |
| --- | --- |
| no answer is an ordinary outcome | return null, as `toIntOrNull` does |
| several outcomes, each with details | a sealed type (lesson 8) |
| the caller made a mistake | `require`, which throws an exception |

`runCatching` also catches errors you did not expect, and the signal that cancels a coroutine. Keep it to small pieces of code, and catch a named exception where you can.

**Change.** Remove `try` and `catch` and keep the call. What happens to the lines after it?

**Make.** [`Lesson13.kt`](../exercises/start/Lesson13.kt): a percentage that refuses impossible values.

## 14. Coroutines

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

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
[soil ready, air ready, light ready]
true
together was faster: true
```

</details>

- `suspend` marks a function that may pause. Only a coroutine or another `suspend` function can call it.
- `async` starts work and returns at once; `await` waits for its result.
- `coroutineScope` ends only when everything started inside it has ended. If one part fails, the others are cancelled, so no work is left running unnoticed.

With waits $`w_1, \dots, w_n`$, one after another takes about $`\sum w_i`$ and together about $`\max w_i`$: here 600 ms and 300 ms. This holds for **waiting**. Heavy computation needs several threads as well, which `withContext(Dispatchers.Default)` provides.

**Change.** Print `slow` and `fast`. Are they close to 600 and 300 ms?

**Make.** [`Lesson14.kt`](../exercises/start/Lesson14.kt): a `map` that handles all elements at the same time.

# Kotlin for science

The last lessons use what came before on small scientific tasks. They are longer. The comments that start with "Step" name the parts, so read those first.

## 15. Field data

Real data have gaps. This program reads a small trial as comma-separated text, in which `NA` marks a missing yield.

```kotlin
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
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
6 plots, 1 without a yield
A: mean of 3 plots = 3.1666666666666665
B: mean of 2 plots = 2.5
line 2 has 3 fields, not 4
```

</details>

- A missing yield is `null`, so the compiler reminds you of it wherever you use a yield.
- `parse` accepts `NA` as missing, but refuses other text. Reading `4,5` or `n/a` as missing without a word would hide mistakes.
- The error names the line, as an editor counts it. That is why `read` numbers the lines before it leaves out the blank ones.
- `toDouble()` turns the text `NaN` into a number that spoils every mean, so `decimal` refuses it.
- On your own computer, read the file itself: `read(File("data/plots.csv").readLines())`, with `import java.io.File` at the top.

This simple reader does not handle quotes or commas inside a field. For such files, use a library such as [Kotlin DataFrame](https://kotlin.github.io/dataframe/).

**Change.** Print the mean yield at each level of nitrogen.

**Make.** [`Lesson15.kt`](../exercises/start/Lesson15.kt): the mean yield of each variety, straight from the file.

## 16. Least squares

How does yield depend on nitrogen? A parabola is a common first model:

```math
y_i = b_0 + b_1 x_i + b_2 x_i^2 + e_i , \qquad i = 1, \dots, n .
```

**Least squares** chooses the coefficients that make $`\sum e_i^2`$ as small as possible. With the values $`1, x_i, x_i^2`$ as the rows of a matrix $`X`$, the program writes $`X = QR`$. The columns of $`Q`$ have length 1 and are at right angles to each other, and $`R`$ is triangular. Then $`Rb = Q^\top y`$ can be solved from the last row up.

```kotlin
import kotlin.math.round
import kotlin.math.sqrt

// Values are stored row by row in one array.
class Matrix(val rows: Int, val columns: Int, value: (Int, Int) -> Double) {
    private val cells = DoubleArray(rows * columns) { value(it / columns, it % columns) }

    operator fun get(row: Int, column: Int): Double = cells[row * columns + column]

    operator fun times(vector: DoubleArray): DoubleArray {
        require(vector.size == columns) { "need $columns values, got ${vector.size}" }
        return DoubleArray(rows) { i -> (0..<columns).sumOf { j -> this[i, j] * vector[j] } }
    }
}

fun dot(a: DoubleArray, b: DoubleArray): Double = a.indices.sumOf { a[it] * b[it] }

// The coefficients b that make the sum of squares of y - x b as small as possible.
fun leastSquares(x: Matrix, y: DoubleArray): DoubleArray {
    require(y.size == x.rows) { "need ${x.rows} observations, got ${y.size}" }
    require(x.rows >= x.columns) { "need at least as many rows as columns" }
    val p = x.columns
    val q = List(p) { j -> DoubleArray(x.rows) { i -> x[i, j] } }
    val r = List(p) { DoubleArray(p) }
    val rest = y.copyOf()
    val z = DoubleArray(p)

    for (j in 0..<p) {
        // Step 1: scale column j to length 1, and check that something new is left of it
        val original = sqrt((0..<x.rows).sumOf { i -> x[i, j] * x[i, j] })
        r[j][j] = sqrt(dot(q[j], q[j]))
        require(r[j][j] > 1e-10 * original) { "column $j depends on the columns before it" }
        for (i in 0..<x.rows) q[j][i] /= r[j][j]
        // Step 2: remove the direction of column j from the later columns and from y
        for (k in j + 1..<p) {
            r[j][k] = dot(q[j], q[k])
            for (i in 0..<x.rows) q[k][i] -= r[j][k] * q[j][i]
        }
        z[j] = dot(q[j], rest)
        for (i in 0..<x.rows) rest[i] -= z[j] * q[j][i]
    }

    // Step 3: solve the triangular system r b = z from the last row up
    val b = DoubleArray(p)
    for (j in p - 1 downTo 0) {
        b[j] = (z[j] - (j + 1..<p).sumOf { k -> r[j][k] * b[k] }) / r[j][j]
    }
    return b
}

fun Double.rounded(): Double = round(this * 1000) / 1000

fun main() {
    // Invented trial: nitrogen in units of 100 kg/ha, yield in t/ha.
    val nitrogen = doubleArrayOf(0.0, 0.4, 0.8, 1.2, 1.6, 2.0)
    val yields = doubleArrayOf(2.1, 3.2, 4.1, 4.4, 4.6, 4.3)

    val x = Matrix(nitrogen.size, 3) { i, j ->
        when (j) {
            0 -> 1.0
            1 -> nitrogen[i]
            else -> nitrogen[i] * nitrogen[i]
        }
    }
    val b = leastSquares(x, yields)
    println(b.map { it.rounded() })

    val fitted = x * b
    println(fitted.map { it.rounded() })
    println("highest yield at ${round(-b[1] / (2 * b[2]) * 100).toInt()} kg/ha")
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
[2.093, 3.295, -1.094]
[2.093, 3.236, 4.029, 4.471, 4.564, 4.307]
highest yield at 151 kg/ha
```

</details>

- `Matrix` hides how the values are stored. Outside the class you only write `x[i, j]` and `x * b`.
- The textbook formula $`b = (X^\top X)^{-1} X^\top y`$ squares the condition number of $`X`$, so it loses about twice as many digits. The $`QR`$ route avoids this.
- If one column is a combination of others, there is no single best answer, and the function says so.

The model assumes errors $`e_i`$ that are independent, with mean zero and equal variance. The highest point is $`-b_1 / 2b_2`$, which makes sense only if $`b_2 < 0`$ and the point lies within the levels tried. For real analyses use a tested library, such as [Multik](https://github.com/Kotlin/multik), or R.

**Change.** Fit a straight line by using two columns. How do the fitted values change?

**Make.** [`Lesson16.kt`](../exercises/start/Lesson16.kt): fit a straight line and return both coefficients.

## 17. Simulation

Twenty seeds are sown, and each germinates with probability 0.8. How often do at least 18 come up? Repeat the experiment many times and count.

```kotlin
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sqrt
import kotlin.random.Random

// How many of the seeds germinate, if each does with probability p?
fun germinated(seeds: Int, p: Double, random: Random): Int =
    (1..seeds).count { random.nextDouble() < p }

// The exact chance of exactly k successes in n independent trials.
fun binomial(n: Int, k: Int, p: Double): Double {
    var ways = 1.0
    for (i in 1..k) ways = ways * (n - k + i) / i
    return ways * p.pow(k) * (1 - p).pow(n - k)
}

fun main() {
    // Step 1: a fixed seed makes every run give the same numbers
    val random = Random(seed = 1)

    // Step 2: repeat the experiment and count how often the event happens
    val trials = 100_000
    val hits = (1..trials).count { germinated(seeds = 20, p = 0.8, random) >= 18 }
    val estimate = hits / trials.toDouble()

    // Step 3: say how far off the estimate may be
    val error = sqrt(estimate * (1 - estimate) / trials)

    // Step 4: compare with the exact answer, where there is one
    val exact = (18..20).sumOf { binomial(20, it, 0.8) }
    println("exact chance: ${round(exact * 1000) / 1000}")
    println("standard error below 0.0015: ${error < 0.0015}")
    println("estimate within 4 standard errors: ${abs(estimate - exact) < 4 * error}")
    println("same seed, same result: ${germinated(20, 0.8, Random(7)) == germinated(20, 0.8, Random(7))}")
}
```

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

```text
exact chance: 0.206
standard error below 0.0015: true
estimate within 4 standard errors: true
same seed, same result: true
```

</details>

- With a fixed seed, every run gives the same numbers, so others can check your result. A later version of Kotlin may use another method for its random numbers, so note the version as well.
- Pass `random` to a function instead of creating it inside. The caller then decides on the seed.
- For $`N`$ trials with relative frequency $`\hat p`$, the standard error is $`\sqrt{\hat p (1 - \hat p) / N}`$. Four times as many trials halve it.

Here an exact answer exists, which tests the program: $`P(X \ge 18) = \sum_{k=18}^{20} \binom{20}{k} 0.8^k \, 0.2^{20-k}`$.

**Change.** Print `estimate` for 100, 10,000 and 1,000,000 trials. Does the error shrink as the formula says?

**Make.** [`Lesson17.kt`](../exercises/start/Lesson17.kt): estimate $`\pi`$ with random points.

## 18. Newton's method

Newton's method looks for a root of $`f`$ by following the tangent to where it crosses zero:

```math
x_{n+1} = x_n - \frac{f(x_n)}{f'(x_n)} , \qquad f'(x_n) \ne 0 .
```

It needs the derivative. The program finds that itself, exactly, with the rules $`(u+v)' = u' + v'`$ and $`(uv)' = u'v + uv'`$. A formula is a tree, so `derivative` calls itself for each part. This is called **recursion**.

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
    val slope = f.derivative()             // found once, used in every step
    val visited = mutableListOf(start)
    repeat(maxSteps) {
        // Step 1: stop at a root
        val x = visited.last()
        if (f(x) == 0.0) return visited
        // Step 2: follow the tangent to where it crosses zero
        val next = x - f(x) / slope(x)
        if (!next.isFinite()) return null
        // Step 3: stop when the steps no longer change x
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

<details>
<summary><b>What does it print?</b> Decide first, then open.</summary>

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

</details>

![Newton's method settles for one function and jumps between two points for another](../figures/newton.svg)

*Left: near a simple root, the number of correct digits roughly doubles at each step. Right: from 0 the tangent leads to 1, and from 1 back to 0.*

The method does not always settle. This is why `newton` returns `List<Double>?`: the `?` makes every caller think about failure.

**Change.** Add `data class Sine(val inner: Formula) : Formula`. Which functions does the compiler ask you to complete? The derivative needs the chain rule.

**Make.** [`Lesson18.kt`](../exercises/start/Lesson18.kt): cube roots.

## 19. An Android app

The folder [`android`](../android) holds a small app: type a measurement, tap **Add**, and see the count, mean and standard deviation. The statistics are not written again. The app compiles `RunningStats` from [lesson 7](#7-classes-that-remember).

Text from a user can be wrong, so reading it has two kinds of answer (lesson 8):

```kotlin
sealed interface Entry {
    data class Reading(val value: Double) : Entry
    data class Mistake(val message: String) : Entry
}

fun readEntry(text: String): Entry {
    // Many keyboards offer a comma as the decimal sign.
    val value = text.trim().replace(',', '.').toDoubleOrNull()
    return when {
        text.isBlank() -> Entry.Mistake("Type a number first")
        value == null || !value.isFinite() -> Entry.Mistake("This is not a number")
        else -> Entry.Reading(value)
    }
}
```

The screen is written with **Jetpack Compose**. A function marked `@Composable` describes what the screen looks like for the present state. When the state changes, Android calls it again:

```kotlin
    var text by rememberSaveable { mutableStateOf("") }
    var mistake by rememberSaveable { mutableStateOf<String?>(null) }
    var values by rememberSaveable { mutableStateOf(listOf<Double>()) }

    val stats = RunningStats()
    for (value in values) stats.add(value)
```

- `rememberSaveable` keeps a value when the phone is turned round.
- `val` and read-only lists suit Compose: a new list is a clear signal that something changed.

To try it, open the folder `android` in [Android Studio](https://developer.android.com/studio) and press Run. Or build it with `cd android` and `./gradlew assembleDebug`; the app is then in `app/build/outputs/apk/debug`.

**Change.** Add a button that removes the last value. `values.dropLast(1)` gives a new list without it.

**Make.** Show the lowest and highest value, with your `Extremes` from lesson 7.

# Reference

## Coming from Python or R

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

## Where to go next

- **Practise:** the [Kotlin koans](https://kotlinlang.org/docs/koans.html) are short exercises that check your answer in the browser.
- **Look things up:** the [official documentation](https://kotlinlang.org/docs/home.html).
- **Work with data:** the [Kotlin overview for data analysis](https://kotlinlang.org/docs/data-analysis-overview.html).
- **Make Android apps:** [Kotlin for Android](https://developer.android.com/kotlin).
