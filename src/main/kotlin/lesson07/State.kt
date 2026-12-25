package lesson07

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
