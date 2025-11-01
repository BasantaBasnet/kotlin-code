package com.example.not1

fun main() {
    val dictionary = mapOf(
        "hello" to "used as a greeting",
        "cat" to "a small animal with fur",
        "sun" to "the star that gives light"
    )

    print("Enter a word: ")
    val word = readln().lowercase()

    val meaning = dictionary[word]

    if (meaning != null) {
        println("Meaning: $meaning")
    } else {
        println("Word not found")
    }
}