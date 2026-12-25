package practice

val primes: Sequence<Int> get() = generateSequence(2) { it + 1 }
    .filter { n -> (2..n).takeWhile { it <= n / it }.none { n % it == 0 } }
