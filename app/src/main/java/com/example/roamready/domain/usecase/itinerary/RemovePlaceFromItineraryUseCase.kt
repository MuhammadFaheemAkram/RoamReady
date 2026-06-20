package com.example.roamready.domain.usecase.itinerary

import com.example.roamready.domain.repository.ItineraryRepository
import javax.inject.Inject

class RemovePlaceFromItineraryUseCase @Inject constructor(
    private val repository: ItineraryRepository,
) {
    suspend operator fun invoke(itineraryId: String, placeId: String) =
        repository.removePlace(itineraryId, placeId)
}
