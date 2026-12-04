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

    val latticeSquaresCount = countLatticeSquares(treePositions)

    println("-".repeat(25))
    println("Part 2")
    println(latticeSquaresCount)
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

private fun countLatticeSquares(positions: Set<Pair<Int, Int>>): Int = positions.flatMap { tree1 ->
        positions.map { tree2 ->
            if (tree1 == tree2) return@map false

            val rowDiff = tree2.first - tree1.first
            val columnDiff = tree2.second - tree1.second

            val tree3 = Pair(tree2.first - columnDiff, tree2.second + rowDiff)
            val tree4 = Pair(tree1.first - columnDiff, tree1.second + rowDiff)

            return@map (tree3 in positions && tree4 in positions)
        }
    }.count { it } / 4 // Account for a square having 4 edges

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
