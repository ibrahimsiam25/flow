package com.siam.myapplication

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {

    val sharedFlow = MutableSharedFlow<Int>(replay = 2)

    launch {
        sharedFlow.collect { value ->
            println("collector 1  $value")
        }
    }

    delay(500)
    sharedFlow.emit(1)
    sharedFlow.emit(2)
    sharedFlow.emit(3)


    delay(500)

    launch {
        sharedFlow.collect { value ->
            println("collector 2  $value")
        }
    }


    sharedFlow.emit(4)
    sharedFlow.emit(5)

    delay(1000)
}