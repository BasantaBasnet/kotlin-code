package com.example.not1

fun main() {

    var sum: Int = 0
    for (x in 0..5) {
        println(x)
        sum + x // sum = sum + x
    }

    var sum1: Int = 0
    for (x in 0..10) {
        if (x % 2 == 0) {
            println(x)
            sum + x // sum = sum + x
        }
    }
    println("The sum of even number is $sum1")

    var vehicle = arrayListOf<String>("Tata", "Kia", "Hyundai", "MG")
    for (y in vehicle.indices) {
        println("The value in $y index is : - " + vehicle[y])
    }
}