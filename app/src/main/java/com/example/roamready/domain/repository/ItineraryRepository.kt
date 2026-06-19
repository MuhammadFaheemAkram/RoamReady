package com.example.roamready.domain.repository

import com.example.roamready.domain.model.Itinerary
import kotlinx.coroutines.flow.Flow

interface ItineraryRepository {
    fun observeItineraries(): Flow<List<Itinerary>>
    fun observeItinerary(itineraryId: String): Flow<Itinerary?>
    suspend fun createItinerary(id: String, title: String, cityId: String)
    suspend fun addPlace(itineraryId: String, placeId: String)
    suspend fun removePlace(itineraryId: String, placeId: String)
    suspend fun markVisited(itineraryId: String, placeId: String, isVisited: Boolean)
}
