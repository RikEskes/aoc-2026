plugins {
    // Apply the shared build logic from a convention plugin.
    // The shared code is located in `buildSrc/src/main/kotlin/kotlin-jvm.gradle.kts`.
    id("buildsrc.convention.kotlin-jvm")

    application
}

dependencies {
    implementation(project(":utils"))
}

application {
    mainClass = "com.rikeskes.aoc2026.day2.SolutionKt"
}
