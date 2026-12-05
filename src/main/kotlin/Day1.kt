package com.rikeskes.aoc2026

import com.rikeskes.aoc2026.input.readLines

fun main() {
    val input = readLines("inputs/day1.txt")
    val valuesWithCount =
        input
            .groupingBy { it }
            .eachCount()
            .entries

    val mostCommonValues =
        valuesWithCount
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key.toInt() }

    val leastCommonValues =
        valuesWithCount
            .sortedBy { it.value }
            .take(3)
            .map { it.key.toInt() }

    println("Day 1: ")
    println("-".repeat(25))
    println("Part 1")
    println(mostCommonValues.multiply())

    println("-".repeat(25))
    println("Part 2")
    println(leastCommonValues.multiply())
}

private fun List<Int>.multiply() = reduce { acc, element -> acc * element }

