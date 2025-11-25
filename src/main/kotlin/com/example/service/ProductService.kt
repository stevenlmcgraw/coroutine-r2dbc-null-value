package com.example.service

import com.example.repository.ProductRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.coroutineScope
import org.slf4j.Logger
import org.slf4j.LoggerFactory

interface ProductService0 {

    suspend fun getProviderOrFallback(id: String, fallback: String): String
}

@Singleton
class ProductService(
    @Inject val productRepository: ProductRepository
): ProductService0 {

    val log: Logger = LoggerFactory.getLogger(ProductService::class.java)

    override suspend fun getProviderOrFallback(id: String, fallback: String): String = coroutineScope {
        val fromDb = productRepository.getProviderById(id)
        val result = fromDb ?: fallback
        log.warn("ARGS $id={$id} fallback={$fallback} | DB RESULT fromDb={$fromDb} | ELVIS OPERATOR RESULT result={$result}")
        result
    }
}
