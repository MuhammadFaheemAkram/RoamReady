package com.example.roamready.domain.usecase.place

import com.example.roamready.domain.repository.PlaceRepository
import javax.inject.Inject

class RefreshPlacesUseCase @Inject constructor(
    private val repository: PlaceRepository,
) {
    suspend operator fun invoke(cityId: String): Result<Unit> = repository.refreshPlaces(cityId)
}
