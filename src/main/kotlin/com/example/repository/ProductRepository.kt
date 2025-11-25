package com.example.repository

import com.example.model.Product
import io.micronaut.data.annotation.Id
import io.micronaut.data.model.query.builder.sql.Dialect
import io.micronaut.data.r2dbc.annotation.R2dbcRepository
import io.micronaut.data.repository.kotlin.CoroutineCrudRepository
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn

@ExecuteOn(TaskExecutors.IO)
@R2dbcRepository(dialect = Dialect.POSTGRES)
abstract class ProductRepository: CoroutineCrudRepository<Product, String> {

    abstract suspend fun getProviderById(@Id id: String): String?
}