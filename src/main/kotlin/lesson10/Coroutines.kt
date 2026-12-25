package lesson10

import kotlin.time.measureTimedValue
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// suspend: this function may pause without blocking its thread.
suspend fun readSensor(name: String, wait: Long): String {
    delay(wait)              // stands in for a slow network call
    return "$name ready"
}

suspend fun oneByOne(): List<String> =
    listOf(readSensor("soil", 300), readSensor("air", 200), readSensor("light", 100))

suspend fun together(): List<String> = coroutineScope {
    val soil = async { readSensor("soil", 300) }
    val air = async { readSensor("air", 200) }
    val light = async { readSensor("light", 100) }
    listOf(soil.await(), air.await(), light.await())
}

fun main() = runBlocking {
    val (first, slow) = measureTimedValue { oneByOne() }
    val (second, fast) = measureTimedValue { together() }
    println(first)
    println(first == second)
    println("together was faster: ${fast < slow}")
}
