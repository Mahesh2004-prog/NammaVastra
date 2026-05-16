package com.nammavasra.models

data class Trend(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val colorPalette: List<String> = emptyList()
)