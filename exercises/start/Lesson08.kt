package practice

/**
 * Lesson 8. The area of a shape. Use when without else.
 */
sealed interface Shape
data class Circle(val radius: Double) : Shape
data class Rectangle(val width: Double, val height: Double) : Shape

fun area(shape: Shape): Double = TODO("lesson 8")
