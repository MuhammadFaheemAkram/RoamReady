package com.example.roamready.domain.usecase.city

import com.example.roamready.domain.repository.CityRepository
import javax.inject.Inject

class RefreshCitiesUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    suspend operator fun invoke(): Result<Unit> = repository.refreshCities()
}
