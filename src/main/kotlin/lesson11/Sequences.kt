package lesson11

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
