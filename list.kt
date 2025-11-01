package com.example.not1

fun main(){
    val numbers :List<String> = listOf("one", "two", "three", "four")

    println("Number of elements: ${numbers.size}")
    println("Third element: ${numbers.get(2)}")
    println("Fourth element: ${numbers[3]}")
    println("Index of element \"two\" ${numbers.indexOf("two")}")

        // Immutable List
        val lst = listOf("one", "two", "three")
        println("Mutable list")
        for(i in lst.indices){
            println(lst[i])
        }
        println()

        // Mutable List
        val mutableList = mutableListOf("one", "two", "three")
        mutableList.add("Four")
        println("Immutable list")
        for(i in mutableList.indices){
            println(mutableList[i])
        }
    }