package com.rikeskes.aoc2026

fun main() {
    val input = readLines("input.txt")
    val mostCommonValues =
        input
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key.toInt() }

    val output =
        mostCommonValues
            .reduce { acc, element -> acc * element }
    println(output)
}

fun readLines(fileName: String): List<String> =
    object {}
        .javaClass
        .classLoader
        .getResourceAsStream(fileName)
        ?.bufferedReader()
        ?.readLines()
        ?: emptyList()
