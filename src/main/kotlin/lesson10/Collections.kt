package lesson10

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
