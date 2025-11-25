package com.example.model

import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity
import io.micronaut.data.annotation.MappedProperty
import io.micronaut.serde.annotation.Serdeable

@Serdeable
@MappedEntity(schema = "example", value = "product_desc")
data class Product(
    @field:Id
    @field:MappedProperty("id")
    val id: String,

    @MappedProperty("provider")
    val provider: String,
)