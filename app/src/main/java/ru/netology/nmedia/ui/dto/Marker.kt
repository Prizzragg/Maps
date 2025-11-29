package ru.netology.nmedia.ui.dto

data class Marker(
    val id: Int = 0,
    val latitude: Double,
    val longitude: Double,
    val text: String
)