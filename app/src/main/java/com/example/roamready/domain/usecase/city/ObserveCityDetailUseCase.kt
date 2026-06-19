package com.example.roamready.domain.usecase.city

import com.example.roamready.domain.model.City
import com.example.roamready.domain.repository.CityRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveCityDetailUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    operator fun invoke(cityId: String): Flow<City?> = repository.observeCity(cityId)
}
