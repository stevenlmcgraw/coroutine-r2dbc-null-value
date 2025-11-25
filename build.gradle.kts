import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm")
    kotlin("kapt")
    id("org.jetbrains.kotlin.plugin.allopen")
    id("io.micronaut.minimal.application")
    id("com.gradleup.shadow")
}

val flywayPostgresql: String by project
val kotestRunner: String by project
val kotlinVersion: String by project
val kotlinxVersion: String by project
val micronautPlatform: String by project
val postgresql: String by project
val r2dbcPool: String by project
val r2dbcPostgresql: String by project
val reactorCore: String by project
val reactorKotlin: String by project
val snakeYaml: String by project
val testcontainersVersion: String by project

version = "0.1"
group = "com.example"

repositories {
    mavenCentral()
}

dependencies {

    kapt(mn.micronaut.inject.java)
    kapt(mn.micronaut.data.processor)
    kapt(mn.micronaut.http.validation)
    kapt(mn.micronaut.serde.processor)

    runtimeOnly("ch.qos.logback:logback-classic")
    runtimeOnly("com.fasterxml.jackson.module:jackson-module-kotlin")
    runtimeOnly("org.yaml:snakeyaml:$snakeYaml")

    implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlinVersion")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:$kotlinVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor:$kotlinxVersion")

    implementation("io.micrometer:context-propagation")

    implementation(mn.micronaut.data.r2dbc)
    implementation(mn.micronaut.http.client)
    implementation(mn.micronaut.kotlin.extension.functions)
    implementation(mn.micronaut.kotlin.runtime)
    implementation(mn.micronaut.reactor)
    implementation(mn.micronaut.reactor.http.client)
    implementation(mn.micronaut.serde.jackson)

    implementation("io.r2dbc:r2dbc-pool:$r2dbcPool")
    implementation("org.postgresql:r2dbc-postgresql:$r2dbcPostgresql")

    implementation("io.projectreactor:reactor-core:$reactorCore")
    implementation("io.projectreactor.kotlin:reactor-kotlin-extensions:$reactorKotlin")



    kaptTest(mn.micronaut.inject.java)

    testImplementation("io.kotest:kotest-runner-junit5-jvm:$kotestRunner")
    testImplementation(mn.micronaut.test.kotest5)
    testImplementation(mn.micronaut.flyway)
    testImplementation("org.flywaydb:flyway-database-postgresql:$flywayPostgresql")
    testImplementation("org.postgresql:postgresql:$postgresql")
    testImplementation("org.testcontainers:testcontainers:$testcontainersVersion")
    testImplementation("org.testcontainers:postgresql:$testcontainersVersion")
}

allOpen {
    annotation("io.micronaut.context.annotation.Factory")
    annotation("io.micronaut.data.annotation.MappedEntity")
    annotation("io.micronaut.data.r2dbc.annotation.R2dbcRepository")
    annotation("jakarta.inject.Inject")
    annotation("jakarta.inject.Singleton")
}

application {
    mainClass = "com.example.ApplicationKt"
}

kotlin {
    jvmToolchain(17)
}

tasks {
    compileKotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
    compileTestKotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
}

tasks.shadowJar {
    mergeServiceFiles()
    manifest {
        archiveFileName.set("app.jar")
    }
}

micronaut {
    version.set(micronautPlatform)
    runtime("netty")
    testRuntime("kotest5")
    processing {
        incremental(true)
        annotations("com.example.*")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
    testLogging {
        exceptionFormat = TestExceptionFormat.FULL
        events = setOf(TestLogEvent.STARTED, TestLogEvent.PASSED, TestLogEvent.FAILED, TestLogEvent.SKIPPED)
        showStandardStreams = true
    }
}

