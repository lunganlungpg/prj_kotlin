# Introduction to Kotlin

[![tests](https://github.com/lunganlungpg/prj_kotlin/actions/workflows/tests.yml/badge.svg)](https://github.com/lunganlungpg/prj_kotlin/actions/workflows/tests.yml)

Kotlin in eleven short lessons, from the first `val` to a small program that differentiates formulas and finds their roots. Each lesson is one complete program with its output, notes and an exercise. No Kotlin or Java is assumed, only a little programming in any language.

![For the same three results, a list makes 40 calls and a sequence makes 12](figures/list_or_sequence.svg)

*From lesson 8: the first three even squares from 1 to 20. A list finishes each step for all numbers; a sequence stops as soon as it has enough.*

## A first look

```kotlin
data class Reading(val sensor: String, val value: Double?)

fun main() {
    val readings = listOf(Reading("soil", 21.5), Reading("air", null), Reading("leaf", 24.5))
    val known = readings.mapNotNull { it.value }
    println("${known.size} of ${readings.size} sensors answered, mean ${known.average()}")
}
```

```text
2 of 3 sensors answered, mean 23.0
```

The `?` in `Double?` says that a value may be missing. Without it, the compiler would not accept `null`.

## Read

- **[Guide](docs/guide.md)**: all lessons, with a table for people coming from Python or R
- **[Interactive page](docs/index.html)**: null safety, sequences, coroutines and Newton's method to try out (download the file and open it in a browser)
- **[Solutions](src/main/kotlin/exercises/Solutions.kt)** to the exercises

| lesson | topic | program |
| --- | --- | --- |
| 1 | values and types | [`Values.kt`](src/main/kotlin/lesson01/Values.kt) |
| 2 | functions, lambdas, extensions | [`Functions.kt`](src/main/kotlin/lesson02/Functions.kt) |
| 3 | `if`, `when`, loops | [`ControlFlow.kt`](src/main/kotlin/lesson03/ControlFlow.kt) |
| 4 | null safety | [`NullSafety.kt`](src/main/kotlin/lesson04/NullSafety.kt) |
| 5 | classes and operators | [`Classes.kt`](src/main/kotlin/lesson05/Classes.kt) |
| 6 | sealed types: roots of a quadratic | [`SealedTypes.kt`](src/main/kotlin/lesson06/SealedTypes.kt) |
| 7 | collections: a small field trial | [`Collections.kt`](src/main/kotlin/lesson07/Collections.kt) |
| 8 | sequences | [`Sequences.kt`](src/main/kotlin/lesson08/Sequences.kt) |
| 9 | generics and errors | [`GenericsAndErrors.kt`](src/main/kotlin/lesson09/GenericsAndErrors.kt) |
| 10 | coroutines | [`Coroutines.kt`](src/main/kotlin/lesson10/Coroutines.kt) |
| 11 | Newton's method with exact derivatives | [`Newton.kt`](src/main/kotlin/lesson11/Newton.kt) |

## Run

**Without installing anything:** copy a program from the [guide](docs/guide.md) into the [Kotlin Playground](https://play.kotlinlang.org/).

**On your computer:** install a Java development kit, version 17 or later. Gradle and Kotlin are downloaded the first time.

```bash
git clone https://github.com/lunganlungpg/prj_kotlin.git
cd prj_kotlin
./gradlew -q run               # all lessons
./gradlew -q run --args="7"    # one lesson
./gradlew test
./gradlew figures              # draw the figures again
```

On Windows, write `gradlew` in place of `./gradlew`. To edit the programs, open the folder in IntelliJ IDEA or Android Studio.

The tests compare every program and output in the guide with the code, so the two cannot drift apart. They also check properties: the roots of a quadratic have the right sum and product, a derivative agrees with a finite difference, and running statistics match the textbook formulas.

Versions: Kotlin 2.5.0, kotlinx.coroutines 1.11.0, Gradle 9.8.1. All data are invented.

## Citation and licence

Cite with [`CITATION.cff`](CITATION.cff). Released under the [MIT licence](LICENSE).
