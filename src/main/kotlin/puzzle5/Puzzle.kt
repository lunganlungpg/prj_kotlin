package puzzle5

class Average {
    var count = 0; var mean = 0.0
    fun add(value: Double) {
        count++
        mean += (value - mean) / count
    }
}
// given
fun main() {
    val average = Average()
    average.add(2.0)
    average.add(6.0)
    println(average.mean)
}
