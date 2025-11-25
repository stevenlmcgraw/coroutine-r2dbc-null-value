package com.example.config

import org.testcontainers.containers.PostgreSQLContainer

class TestPostgresContainer: PostgreSQLContainer<TestPostgresContainer>("postgres:latest") {

    companion object {
        private lateinit var instance: TestPostgresContainer

        fun start() {
            if (!Companion::instance.isInitialized) {
                instance = TestPostgresContainer()
                instance.start()

                val host = instance.host
                val port = instance.getMappedPort(5432)
                val user = instance.username
                val password = instance.password

                System.setProperty("r2dbc.datasources.default.host", host)
                System.setProperty("r2dbc.datasources.default.port", port.toString())
                System.setProperty("r2dbc.datasources.default.username", user)
                System.setProperty("r2dbc.datasources.default.password", password)

                System.setProperty("flyway.datasources.default.url", "jdbc:postgresql://$host:$port/postgres")
                System.setProperty("flyway.datasources.default.host", host)
                System.setProperty("flyway.datasources.default.port", port.toString())
                System.setProperty("flyway.datasources.default.user", user)
                System.setProperty("flyway.datasources.default.password", password)
            }
        }

        fun stop() = instance.stop()
    }
}
