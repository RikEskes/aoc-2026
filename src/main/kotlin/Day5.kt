package com.rikeskes.aoc2026

import com.rikeskes.aoc2026.input.readLines
import kotlin.collections.map

fun main() {
    val input = readLines("inputs/day5.txt")
        .joinToString(" ")
        .trim()
        .split(" ")
        .map { it.removeSurrounding("[", "]") }

    val sumOfButtonPresses = input
        .reachableButtonValues(maxSize = 3)
        .sum()

    println("Day 5: ")
    println("-".repeat(25))
    println("Part 1")
    println(sumOfButtonPresses)

    val sumOfEveryReachableNumber = input
        .reachableButtonValues(maxValue = 9999)
        .sum()

    println("-".repeat(25))
    println("Part 2")
    println(sumOfEveryReachableNumber)
}

fun List<String>.reachableButtonValues(maxSize: Int = Int.MAX_VALUE, maxValue: Int = Int.MAX_VALUE): List<Int> {
    val operations = map(::buttonOperation)
    val seen = mutableSetOf(0)
    var queue = listOf(0)
    var buttonPresses = 0

    while (buttonPresses < maxSize && queue.isNotEmpty()) {
        queue = queue
            .flatMap { value -> operations.map { buttonPress -> buttonPress(value) }}
            .filter { it <= maxValue && it !in seen }
            .distinct()
            .also { seen.addAll(it) }

        buttonPresses++
    }
    return seen.toList()
}

fun buttonOperation(label: String): (Int) -> Int {
    return when {
        "*" in label -> { n -> n * label[1].digitToInt() }
        "/" in label -> { n -> n / label[1].digitToInt() }
        "->" in label -> { n -> n.toString().replace(label[0], label[3]).toInt() }
        "oct" in label -> { n -> n.toString(radix = 8).toInt() }
        "bksp" in label -> { n -> if (n.toString().length > 1) n.toString().dropLast(1).toInt() else 0 }
        else -> { n -> (n.toString() + label).toInt() }
    }
}
