package com.example.roamready.domain.usecase.itinerary

import com.example.roamready.domain.model.Itinerary
import com.example.roamready.domain.repository.ItineraryRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveItineraryUseCase @Inject constructor(
    private val repository: ItineraryRepository,
) {
    operator fun invoke(): Flow<List<Itinerary>> = repository.observeItineraries()
}
