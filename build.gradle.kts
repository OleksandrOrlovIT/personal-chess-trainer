plugins {
    kotlin("jvm") version "2.4.0"
    id("org.jetbrains.compose") version "1.11.1"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.0"
}

repositories {
    mavenCentral()
    google()
    maven(url = "https://jitpack.io")
}

dependencies {
    // Compose Desktop UI
    implementation(compose.desktop.currentOs)

    // Chess Logic (chesslib)
    implementation("com.github.bhlangonijr:chesslib:1.3.6")

    // Database: Exposed (JetBrains' lightweight Kotlin SQL framework) + H2
    implementation("org.jetbrains.exposed:exposed-core:1.0.0")
    implementation("org.jetbrains.exposed:exposed-dao:1.0.0")
    implementation("org.jetbrains.exposed:exposed-jdbc:1.0.0")
    implementation("com.h2database:h2:2.2.224")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.11.0")
}

compose.desktop {
    application {
        mainClass = "MainKt"
        nativeDistributions {
            // Include both Exe and Msi formats for Windows
            targetFormats(
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Exe,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Msi
            )
            packageName = "ChessRepsClone"
            packageVersion = "1.0.0"

            // Windows-specific installation behaviors
            windows {
                shortcut = true
                menu = true
            }
        }
    }
}
