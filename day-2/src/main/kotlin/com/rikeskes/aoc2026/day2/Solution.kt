package com.rikeskes.aoc2026.day2

val waypoints = listOf("r", "o", "y", "g", "b", "v")
val startingPoint = waypoints.first()

fun main() {
    val input = readCharacters("input.txt")

    val output =
        input
            .mapIndexed { index, waypoint ->
                val previousWaypoint =
                    when (index == 0) {
                        true -> startingPoint
                        false -> input[index - 1]
                    }
                distanceToNextWaypoint(previousWaypoint, waypoint)
            }.sum()

    println(output)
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

fun readCharacters(fileName: String): List<String> =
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
