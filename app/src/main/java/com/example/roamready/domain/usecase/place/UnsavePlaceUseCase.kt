package com.example.roamready.domain.usecase.place

import com.example.roamready.domain.repository.SavedPlaceRepository
import javax.inject.Inject

class UnsavePlaceUseCase @Inject constructor(
    private val repository: SavedPlaceRepository,
) {
    suspend operator fun invoke(placeId: String) = repository.unsavePlace(placeId)
}
