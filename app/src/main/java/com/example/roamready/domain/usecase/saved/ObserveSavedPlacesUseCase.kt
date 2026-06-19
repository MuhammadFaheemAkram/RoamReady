package com.example.roamready.domain.usecase.saved

import com.example.roamready.domain.model.Place
import com.example.roamready.domain.repository.SavedPlaceRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveSavedPlacesUseCase @Inject constructor(
    private val repository: SavedPlaceRepository,
) {
    operator fun invoke(): Flow<List<Place>> = repository.observeSavedPlaces()
}
