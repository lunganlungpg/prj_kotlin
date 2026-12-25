# Introduction to Kotlin

[![tests](https://github.com/lunganlungpg/prj_kotlin/actions/workflows/tests.yml/badge.svg)](https://github.com/lunganlungpg/prj_kotlin/actions/workflows/tests.yml)

Kotlin for people who work with data and formulas: 18 short lessons, from the first `val` to field data, least squares, simulation and Newton's method, and a small Android app at the end. You predict each program, run it, change it, and then write your own, with checks that tell you whether it is right. No Kotlin or Java is assumed, only a little programming in any language.

![For the same three results, a list makes 40 calls and a sequence makes 12](figures/list_or_sequence.svg)

*From lesson 11: the first three even squares from 1 to 20. A list finishes each step for all numbers; a sequence stops as soon as it has enough.*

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

## Learn

- **[Guide](docs/guide.md)**: all lessons, with a table for people coming from Python or R
- **[Exercises](exercises/start)**: one for each lesson, with checks and [solutions](exercises/solutions)
- **Pages to try things out**: [practise](docs/practice.html) (predict, run, put lines in order) and [four ideas to see](docs/index.html). Download a file and open it in a browser.
- **[Android app](android)**: a small app that uses the statistics from lesson 7

| part | lessons |
| --- | --- |
| Basics | [values](src/main/kotlin/lesson01/Values.kt), [numbers](src/main/kotlin/lesson02/Numbers.kt), [functions](src/main/kotlin/lesson03/Functions.kt), [decisions and loops](src/main/kotlin/lesson04/ControlFlow.kt), [null safety](src/main/kotlin/lesson05/NullSafety.kt) |
| Your own types | [data classes](src/main/kotlin/lesson06/DataClasses.kt), [classes that remember](src/main/kotlin/lesson07/State.kt), [sealed types](src/main/kotlin/lesson08/SealedTypes.kt) |
| Working with many values | [lambdas](src/main/kotlin/lesson09/Lambdas.kt), [collections](src/main/kotlin/lesson10/Collections.kt), [sequences](src/main/kotlin/lesson11/Sequences.kt), [generics](src/main/kotlin/lesson12/Generics.kt), [errors](src/main/kotlin/lesson13/Errors.kt), [coroutines](src/main/kotlin/lesson14/Coroutines.kt) |
| Kotlin for science | [field data](src/main/kotlin/lesson15/FieldData.kt), [least squares](src/main/kotlin/lesson16/LeastSquares.kt), [simulation](src/main/kotlin/lesson17/Simulation.kt), [Newton's method](src/main/kotlin/lesson18/Newton.kt), [an Android app](android) |

## Run

**Without installing anything:** copy a program from the [guide](docs/guide.md) into the [Kotlin Playground](https://play.kotlinlang.org/).

**On your computer:** install a Java development kit, version 17 or later. Gradle and Kotlin are downloaded the first time.

```bash
git clone https://github.com/lunganlungpg/prj_kotlin.git
cd prj_kotlin
./gradlew -q run               # all lessons
./gradlew -q run --args="7"    # one lesson
./gradlew practice --tests "*Lesson01*"    # check your answer to exercise 1
```

On Windows, write `gradlew` in place of `./gradlew`. To edit the programs, open the folder in IntelliJ IDEA or Android Studio.

## Change the repository

| after changing | run |
| --- | --- |
| a lesson or a puzzle | `./gradlew site`, and copy the program and its output into the guide |
| a figure | `./gradlew figures` |
| anything | `./gradlew build` |

The build compares every program and output in the guide and on the practice page with the code, so they cannot drift apart. It checks all solutions, and properties such as these: least-squares residuals are at right angles to every column, the roots of a quadratic have the right sum and product, and a derivative agrees with a finite difference.

Versions: Kotlin 2.5.0, kotlinx.coroutines 1.11.0, Gradle 9.8.1. The Android app uses Kotlin 2.4.21, Android Gradle plugin 9.1.1 and Gradle 9.3.1. All data are invented.

## Citation and licence

Cite with [`CITATION.cff`](CITATION.cff). Released under the [MIT licence](LICENSE).
