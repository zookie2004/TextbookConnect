package com.example.textbookconnect.models

data class Textbook(
    val title: String,
    val author: String,
    val edition: String,
    val price: Double,
    val description: String,
    val image: Int
)
