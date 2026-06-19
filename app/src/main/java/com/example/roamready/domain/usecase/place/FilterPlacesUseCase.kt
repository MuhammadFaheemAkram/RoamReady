package com.example.roamready.domain.usecase.place

import com.example.roamready.domain.model.Place
import com.example.roamready.domain.model.PlaceCategory
import javax.inject.Inject

class FilterPlacesUseCase @Inject constructor() {
    operator fun invoke(places: List<Place>, category: PlaceCategory?): List<Place> =
        if (category == null) places else places.filter { it.category == category }
}
