package com.example.roamready.core.network

import com.example.roamready.data.city.remote.CityDto
import com.example.roamready.data.place.remote.PlaceDto

interface TravelApiService {
    suspend fun getCities(): List<CityDto>
    suspend fun getCityDetails(cityId: String): CityDto
    suspend fun getPlaces(cityId: String): List<PlaceDto>
}
