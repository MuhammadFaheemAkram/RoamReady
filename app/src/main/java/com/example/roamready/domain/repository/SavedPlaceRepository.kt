package com.example.roamready.domain.repository

import com.example.roamready.domain.model.Place
import kotlinx.coroutines.flow.Flow

interface SavedPlaceRepository {
    fun observeSavedPlaces(): Flow<List<Place>>
    suspend fun savePlace(placeId: String)
    suspend fun unsavePlace(placeId: String)
}
