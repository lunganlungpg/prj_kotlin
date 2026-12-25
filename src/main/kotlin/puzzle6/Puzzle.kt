package puzzle6

fun root(a: Double): Double {
    var x = a
    repeat(20) {
        x = (x + a / x) / 2
    }
    return x
}
// given
fun main() {
    println(root(9.0))
}
