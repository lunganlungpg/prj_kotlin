package puzzle3

fun soil(ph: Double): String = when {
    ph < 5.5 -> "strongly acidic"
    ph < 6.5 -> "acidic"
    else -> "not acidic"
}
// given
fun main() {
    println(soil(5.0))
    println(soil(6.0))
    println(soil(7.0))
}
