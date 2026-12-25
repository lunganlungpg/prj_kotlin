package practice

/**
 * Lesson 6. Complex numbers.
 * (a + bi) + (c + di) = (a + c) + (b + d)i
 * (a + bi)(c + di) = (ac - bd) + (ad + bc)i
 */
data class Complex(val re: Double, val im: Double) {
    operator fun plus(other: Complex): Complex = TODO("lesson 6: plus")
    operator fun times(other: Complex): Complex = TODO("lesson 6: times")
}
