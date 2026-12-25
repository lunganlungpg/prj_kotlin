package practice

data class Complex(val re: Double, val im: Double) {
    operator fun plus(other: Complex) = Complex(re + other.re, im + other.im)
    operator fun times(other: Complex) =
        Complex(re * other.re - im * other.im, re * other.im + im * other.re)
}
