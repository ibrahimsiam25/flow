package com.siam.myapplication

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val flow = flow {
        for (i in 1..3) {
            emit(i)
            delay(100) // emit every 100ms
        }
    }
    println("--------Collect")


    flow.collect { value ->
        println("Start processing $value")
        delay(300) // processing takes 300ms
        println("Finished processing $value")
    }




    println("----------CollectLatest")

    flow.collectLatest { value ->
        println("Start processing $value")
        delay(300)
        println("Finished processing $value")
    }



}