package com.example.roamready.domain.usecase.city

import com.example.roamready.domain.model.City
import javax.inject.Inject

class SearchCitiesUseCase @Inject constructor() {
    operator fun invoke(cities: List<City>, query: String): List<City> {
        val normalized = query.trim()
        if (normalized.isEmpty()) return cities
        return cities.filter { city ->
            city.name.contains(normalized, ignoreCase = true) ||
                city.country.contains(normalized, ignoreCase = true) ||
                city.description.contains(normalized, ignoreCase = true)
        }
    }
}
