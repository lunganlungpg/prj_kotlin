package lesson17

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
