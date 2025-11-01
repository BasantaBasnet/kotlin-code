package com.example.not1

fun main(){
    val numbers = setOf(1, 2, 3, 4)
    for(elements in numbers){
        println(elements)
    }

    val numbersBackwards = setOf(4, 3, 2, 1)
    println("The sets are equal: ${numbers == numbersBackwards}")


        val countriesCapitals = mapOf(
            "Nepal" to "Kathmandu",
            "China" to "Beijing",
            "India" to "New Delhi"
        )
        println("All keys : ${countriesCapitals.keys}")
        println("All values : ${countriesCapitals.values}")
        println("Capital of Nepal is : ${countriesCapitals["Nepal"]}")

}