package com.example.roamready.domain.usecase.city

import com.example.roamready.domain.repository.CityRepository
import javax.inject.Inject

class RefreshCityUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    suspend operator fun invoke(cityId: String): Result<Unit> = repository.refreshCity(cityId)
}
