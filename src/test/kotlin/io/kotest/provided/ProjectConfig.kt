package io.kotest.provided

import com.example.config.TestPostgresContainer
import io.kotest.core.config.AbstractProjectConfig
import io.micronaut.test.extensions.kotest5.MicronautKotest5Extension

object ProjectConfig : AbstractProjectConfig() {

    override val autoScanEnabled: Boolean
        get() = false

    override fun extensions() = listOf(MicronautKotest5Extension)

    override suspend fun beforeProject() {
        TestPostgresContainer.start()
    }

    override suspend fun afterProject() {
        TestPostgresContainer.stop()
    }
}
