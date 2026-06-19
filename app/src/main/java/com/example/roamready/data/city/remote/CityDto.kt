package com.example.roamready.data.city.remote

data class CityDto(
    val id: String,
    val name: String,
    val country: String,
    val description: String,
    val imageUrl: String,
    val travelTips: List<String>,
)
