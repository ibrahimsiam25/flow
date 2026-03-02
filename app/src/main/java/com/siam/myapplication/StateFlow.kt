package com.siam.myapplication

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {


    val stateFlow = MutableStateFlow(0)
    launch {
        stateFlow.collect { value ->
            println("collector  $value")
        }
    }

    delay(500)


    stateFlow.value = 10
    delay(500)
    stateFlow.value = 20
    stateFlow.value = 30

    delay(500)

    launch {
        stateFlow.collect { value ->
            println("collector 2  $value")
        }
    }
    delay(500)
    stateFlow.value = 40
    stateFlow.value = 50

}