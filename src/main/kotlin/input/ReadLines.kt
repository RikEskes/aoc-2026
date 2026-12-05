package com.rikeskes.aoc2026.input

fun readLines(fileName: String): List<String> =
    object {}
        .javaClass
        .classLoader
        .getResourceAsStream(fileName)
        ?.bufferedReader()
        ?.readLines()
        ?: emptyList()