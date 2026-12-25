package practice

import java.io.File
import lesson15.read

fun meanYields(file: File): Map<String, Double> = read(file.readLines())
    .filter { it.yieldTonnes != null }
    .groupBy { it.variety }
    .mapValues { (_, group) -> group.mapNotNull { it.yieldTonnes }.average() }
