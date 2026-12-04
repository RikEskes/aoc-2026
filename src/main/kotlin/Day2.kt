package com.rikeskes.aoc2026

val waypoints = listOf("r", "o", "y", "g", "b", "v")
val startingPoint = waypoints.first()

fun main() {
    val input = readCharacters("inputs/day2.txt")

    val travelDistance =
        input
            .mapIndexed { index, waypoint ->
                val previousWaypoint =
                    when (index == 0) {
                        true -> startingPoint
                        false -> input[index - 1]
                    }
                distanceToNextWaypoint(previousWaypoint, waypoint)
            }.sum()

    println("Day 2: ")
    println("-".repeat(25))
    println("Part 1")
    println(travelDistance)

    val rearrangedInput =
        input
            // Since we start at a red waypoint, sorting by index works
            .sortedByDescending {
                when (waypoints.indexOf(it)) {
                    0 -> 6
                    else -> waypoints.indexOf(it)
                }
            }

    val maxDistance =
        rearrangedInput
            .mapIndexed { index, waypoint ->
                val previousWaypoint =
                    when (index == 0) {
                        true -> startingPoint
                        false -> rearrangedInput[index - 1]
                    }
                distanceToNextWaypoint(previousWaypoint, waypoint)
            }.sum()

    println("-".repeat(25))
    println("Part 2")
    println(maxDistance)
}

private fun distanceToNextWaypoint(
    current: String,
    next: String,
): Int {
    val currentIndex = waypoints.indexOf(current)
    val nextIndex = waypoints.indexOf(next)

    var distance = (nextIndex - currentIndex)
    if (distance <= 0) {
        distance += 6
    }
    return distance
}

private fun readCharacters(fileName: String): List<String> =
    object {}
        .javaClass
        .classLoader
        .getResourceAsStream(fileName)
        ?.bufferedReader()
        ?.readAllAsString()
        ?.trim()
        ?.toCharArray()
        ?.map { it.toString() }
        ?: emptyList()
