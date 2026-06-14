package com.example.textbookconnect.models

import java.io.Serializable

data class Book(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val price: Double = 0.0,
    val imageResourceId: Int = 0,
    val description: String = ""
) : Serializable
