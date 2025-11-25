package com.example

import io.micronaut.runtime.Micronaut.run
import reactor.core.publisher.Hooks

fun main(args: Array<String>) {
    Hooks.enableAutomaticContextPropagation()
    run(*args)
}
