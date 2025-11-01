package com.example.not1

fun main() {
    show(5, 10)

    val result = add(5, 10)
    println("Sum: $result")

    val min = findMinimumNumber(5, 10)
    println("Minimum: $min")
}

fun show(a: Int, b: Int) {
    println("You entered $a and $b")
}

fun add(a: Int, b: Int): Int {
    return a + b
}

fun findMinimumNumber(a: Int, b: Int): Int {
    return if (a < b) a else b
}