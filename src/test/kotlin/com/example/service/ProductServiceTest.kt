package com.example.service

import com.example.model.Product
import com.example.repository.ProductRepository
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.micronaut.test.extensions.kotest5.annotation.MicronautTest
import org.flywaydb.core.Flyway
import org.flywaydb.core.api.configuration.ClassicConfiguration

@MicronautTest(transactional = false)
class ProductServiceTest(
    private val repo: ProductRepository,
    private val service: ProductService0
): StringSpec(
    {
        isolationMode = IsolationMode.InstancePerLeaf

        beforeTest {
            val url = System.getProperty("flyway.datasources.default.url")
            val user = System.getProperty("flyway.datasources.default.user")
            val password = System.getProperty("flyway.datasources.default.password")

            val flyway = Flyway.configure().configuration(ClassicConfiguration())
                .cleanDisabled(false)
                .dataSource(url, user, password)
                .load()

            flyway.clean()
            flyway.migrate()
        }

        "'::getProviderOrFallback' returns persisted value when record present for 'id'" {

            val product = Product(id = "product-1", provider = "provider-1")

            repo.save(product)

            val result = service.getProviderOrFallback(id = "product-1", fallback = "fallback-1")

            result shouldBe "provider-1"
        }

        "'::getProviderOrFallback' returns supplied fallback value when record not present for 'id'" {

            // no entity saved

            val result = service.getProviderOrFallback(id = "product-2", fallback = "fallback-2")

            result shouldBe "fallback-2"
        }

        afterTest {
            val url = System.getProperty("flyway.datasources.default.url")
            val user = System.getProperty("flyway.datasources.default.user")
            val password = System.getProperty("flyway.datasources.default.password")

            val flyway = Flyway.configure().configuration(ClassicConfiguration())
                .cleanDisabled(false)
                .dataSource(url, user, password)
                .load()

            flyway.clean()
        }
    }
) {

}