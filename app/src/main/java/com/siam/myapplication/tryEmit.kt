package com.siam.myapplication
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {

    val sharedFlow = MutableSharedFlow<Int>(replay = 0)


    launch {
        sharedFlow.collect { value ->
            println("collector received $value")
        }
    }


    launch {
        sharedFlow.emit(1)
        sharedFlow.emit(2)
    }

    delay(500)


    val sharedFlow2 = MutableSharedFlow<Int>(replay = 0)
    launch {
        sharedFlow2.collect { value ->
            println("collector received $value")
        }
    }
    println(sharedFlow2.tryEmit(42))
    println(sharedFlow2.tryEmit(99))

}