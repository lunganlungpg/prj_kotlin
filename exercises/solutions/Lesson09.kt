package practice

fun productOver(range: IntRange, term: (Int) -> Double): Double {
    var product = 1.0
    for (k in range) product *= term(k)
    return product
}
