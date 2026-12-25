package lesson07

import kotlin.math.round

data class Plot(val variety: String, val yieldTonnes: Double, val irrigated: Boolean)

fun Double.rounded(): Double = round(this * 100) / 100

fun main() {
    // Invented numbers, tonnes per hectare.
    val plots = listOf(
        Plot("A", 4.2, irrigated = true),
        Plot("B", 3.1, irrigated = false),
        Plot("A", 3.6, irrigated = false),
        Plot("B", 4.4, irrigated = true),
        Plot("C", 5.0, irrigated = true),
    )

    println(plots.filter { it.irrigated }.map { it.variety })
    println(plots.maxBy { it.yieldTonnes })
    println(plots.count { it.yieldTonnes > 4 })

    val means = plots
        .groupBy { it.variety }
        .mapValues { (_, group) -> group.map { it.yieldTonnes }.average().rounded() }
    println(means)

    for ((variety, mean) in means.entries.sortedByDescending { it.value }) {
        println("$variety $mean")
    }

    val (wet, dry) = plots.partition { it.irrigated }
    println("${wet.size} irrigated, ${dry.size} rainfed")

    val names = mutableListOf("A", "B")      // listOf gives a read-only list
    names += "C"
    println(names)
}
