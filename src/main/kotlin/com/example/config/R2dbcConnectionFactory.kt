package com.example.config

import io.micronaut.context.annotation.*
import io.micronaut.r2dbc.BasicR2dbcProperties
import io.micronaut.r2dbc.R2dbcConnectionFactoryBean
import io.r2dbc.spi.ConnectionFactories
import io.r2dbc.spi.ConnectionFactory
import io.r2dbc.spi.ConnectionFactoryOptions
import io.r2dbc.spi.Option
import reactor.netty.resources.LoopResources

@Factory
@Replaces(factory = R2dbcConnectionFactoryBean::class)
class R2dbcConnectionFactory {

    @EachBean(BasicR2dbcProperties::class)
    protected fun connectionFactoryOptionsBuilder(
        basicR2dbcProperties: BasicR2dbcProperties,
        @Value("\${r2dbc.datasources.default.options.maxSize}") numThreads: Int,
    ): ConnectionFactoryOptions.Builder {
        val loopResources = LoopResources.create("r2dbc", -1, numThreads, true, false)
        return basicR2dbcProperties.builder().option(Option.valueOf("loopResources"), loopResources)
    }

    @EachBean(ConnectionFactoryOptions.Builder::class)
    protected fun connectionFactoryOptions(builder: ConnectionFactoryOptions.Builder): ConnectionFactoryOptions {
        return builder.build()
    }

    @Context
    @EachBean(ConnectionFactoryOptions::class)
    protected fun connectionFactoryOptions(options: ConnectionFactoryOptions): ConnectionFactory {
        return ConnectionFactories.get(options)
    }
}