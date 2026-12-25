package practice

fun interest(amount: Double, rate: Double = 0.05, years: Int = 1): Double = amount * rate * years

fun oneYearAtFivePerCent(amount: Double): Double = interest(amount)
fun tenYearsAtFivePerCent(amount: Double): Double = interest(amount, years = 10)
