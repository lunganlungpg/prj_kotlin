package practice

fun percentage(part: Double, whole: Double): Double {
    require(whole > 0) { "whole must be positive, got $whole" }
    require(part in 0.0..whole) { "part must lie between 0 and $whole, got $part" }
    return 100 * part / whole
}
