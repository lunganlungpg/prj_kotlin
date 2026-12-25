/** Runs one lesson by number, or all of them: `./gradlew -q run --args="7"`. */
val lessons: Map<Int, () -> Unit> = mapOf(
    1 to { lesson01.main() },
    2 to { lesson02.main() },
    3 to { lesson03.main() },
    4 to { lesson04.main() },
    5 to { lesson05.main() },
    6 to { lesson06.main() },
    7 to { lesson07.main() },
    8 to { lesson08.main() },
    9 to { lesson09.main() },
    10 to { lesson10.main() },
    11 to { lesson11.main() },
    12 to { lesson12.main() },
    13 to { lesson13.main() },
    14 to { lesson14.main() },
    15 to { lesson15.main() },
    16 to { lesson16.main() },
    17 to { lesson17.main() },
    18 to { lesson18.main() },
)

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        for ((number, lesson) in lessons) {
            println("--- Lesson $number ---")
            lesson()
            println()
        }
        return
    }
    val lesson = args[0].toIntOrNull()?.let { lessons[it] }
    if (lesson == null) println("Give a lesson number from 1 to ${lessons.size}.") else lesson()
}
