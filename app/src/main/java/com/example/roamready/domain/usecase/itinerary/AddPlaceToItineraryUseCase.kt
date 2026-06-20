package com.example.roamready.domain.usecase.itinerary

import com.example.roamready.domain.repository.ItineraryRepository
import javax.inject.Inject

class AddPlaceToItineraryUseCase @Inject constructor(
    private val repository: ItineraryRepository,
) {
    suspend operator fun invoke(itineraryId: String, placeId: String) =
        repository.addPlace(itineraryId, placeId)
}
