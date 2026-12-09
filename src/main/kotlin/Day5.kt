package com.rikeskes.aoc2026

import com.rikeskes.aoc2026.input.readLines

fun main() {
    val input = readLines("inputs/day5.txt")
        .joinToString(" ")
        .trim()
        .split(" ")
        .map { it.removeSurrounding("[", "]") }

    val sumOfButtonPresses = input
        .combinationsOfMaxSize(3)
        .map(::performButtonPresses)
        .distinct()
        .sum()

    println("Day 5: ")
    println("-".repeat(25))
    println("Part 1")
    println(sumOfButtonPresses)
}

fun <T> List<T>.combinationsOfMaxSize(maxSize: Int): List<List<T>> {
    return (1..maxSize).flatMap { size ->
        (1..size).fold(listOf(emptyList())) { combinations, _ ->
            combinations.flatMap { combination ->
                map { item -> combination + item }
            }
        }
    }
}

fun performButtonPresses(buttonPresses: List<String>): Int {
    return buttonPresses.fold(0) { acc, button ->
        buttonOperation(button)(acc)
    }
}

fun buttonOperation(label: String): (Int) -> Int {
    return when {
        "*" in label -> { n ->  n * label[1].digitToInt() }
        "/" in label -> { n -> n / label[1].digitToInt() }
        "->" in label -> { n -> n.toString().replace(label[0], label[3]).toInt() }
        "oct" in label -> { n -> n.toString(radix = 8).toInt() }
        "bksp" in label -> { n -> if (n.toString().length > 1) n.toString().dropLast(1).toInt() else 0 }
        else -> { n -> (n.toString() + label).toInt() }
    }
}
