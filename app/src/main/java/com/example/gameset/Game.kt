package com.example.gameset

data class Game(
    val id: Int,
    val name: String,
    val genre: String,
    val platform: String,
    var isFavorite: Boolean = false
)
