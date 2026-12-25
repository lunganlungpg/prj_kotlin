package practice

class Extremes {
    var lowest: Double? = null
        private set
    var highest: Double? = null
        private set

    fun add(value: Double) {
        lowest = minOf(lowest ?: value, value)
        highest = maxOf(highest ?: value, value)
    }
}
