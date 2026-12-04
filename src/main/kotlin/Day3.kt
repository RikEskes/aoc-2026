package com.rikeskes.aoc2026

fun main() {
    val input = readGrid("inputs/day3.txt")
    val gridSize = input.size
    val treePositions = getTreePositions(input)

    val squaresCount = treePositions.sumOf(squaresForTree(gridSize, treePositions))

    println("Day 3: ")
    println("-".repeat(25))
    println("Part 1")
    println(squaresCount)
}

private fun squaresForTree(
    gridSize: Int,
    treePositions: Set<Pair<Int, Int>>
): (Pair<Int, Int>) -> Int = { tree ->
    val (row, column) = tree

    val maxCoordinate = maxOf(row, column)
    val maxSpan = gridSize - maxCoordinate

    (1 until maxSpan)
        .count { index ->
            (row to column + index) in treePositions &&
                (row + index to column) in treePositions &&
                (row + index to column + index) in treePositions
        }
}

private fun getTreePositions(input: List<List<String>>): Set<Pair<Int, Int>> = input.flatMapIndexed { rowIndex, row ->
    row.mapIndexed { columnIndex, position ->
        if (position != "#") return@mapIndexed null

        return@mapIndexed Pair(rowIndex, columnIndex)
    }
}.filterNotNull().toSet()

private fun readGrid(fileName: String): List<List<String>> =
    object {}
        .javaClass
        .classLoader
        .getResourceAsStream(fileName)
        ?.bufferedReader()
        ?.readLines()
        ?.map {
            it
                .toCharArray()
                .map { char -> char.toString() }
        }
        ?: emptyList()
