package com.rikeskes.aoc2026

import com.rikeskes.aoc2026.input.readLines

fun main() {
    val input = readLines("inputs/day4.txt")

    val separatedInstructions = input.sumOf(::minimumInstructionCount)

    println("Day 4: ")
    println("-".repeat(25))
    println("Part 1")
    println(separatedInstructions)

    val combinedInstructions = input.joinToString("").let(::minimumInstructionCount)

    println("-".repeat(25))
    println("Part 2")
    println(combinedInstructions)
}

/**
 * 1136 = too low
 * 16878 = too high
 * 3984 = too low
 */
private fun minimumInstructionCount(barcode: String): Int = (1..barcode.length).first { chunkSize ->
    hasRepeatedPattern(barcode, chunkSize)
}

private fun hasRepeatedPattern(barcode: String, chunkSize: Int): Boolean {
    return (0..<chunkSize).all { chunkStart ->
        barcode
            .slice(chunkStart..barcode.lastIndex step chunkSize)
            .toSet()
            .minus('?')
            .size < 2
    }
}