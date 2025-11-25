dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

pluginManagement {
    val kotlinVersion: String by settings
    val micronautGradlePlugin: String by settings
    val shadow: String by settings
    plugins {
        kotlin("jvm") version kotlinVersion
        kotlin("kapt") version kotlinVersion
        id("org.jetbrains.kotlin.plugin.allopen") version kotlinVersion
        id("io.micronaut.minimal.application") version micronautGradlePlugin
        id("com.gradleup.shadow") version shadow
    }
}

plugins {
    id("io.micronaut.platform.catalog") version "4.6.1"
}

rootProject.name = "coroutine-r2dbc-null-value"

