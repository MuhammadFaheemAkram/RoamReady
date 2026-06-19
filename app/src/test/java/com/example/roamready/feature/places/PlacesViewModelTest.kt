package com.example.roamready.feature.places

import androidx.lifecycle.SavedStateHandle
import com.example.roamready.core.common.time.RelativeTimeFormatter
import com.example.roamready.core.testing.FakeCityRepository
import com.example.roamready.core.testing.FakeClock
import com.example.roamready.core.testing.FakePlaceRepository
import com.example.roamready.core.testing.FakeSavedPlaceRepository
import com.example.roamready.core.testing.FakeSyncRepository
import com.example.roamready.core.testing.MainDispatcherRule
import com.example.roamready.core.testing.cachedCity
import com.example.roamready.core.testing.cachedPlace
import com.example.roamready.domain.model.PlaceCategory
import com.example.roamready.domain.usecase.city.ObserveCityDetailUseCase
import com.example.roamready.domain.usecase.place.FilterPlacesUseCase
import com.example.roamready.domain.usecase.place.ObservePlacesUseCase
import com.example.roamready.domain.usecase.place.RefreshPlacesUseCase
import com.example.roamready.domain.usecase.place.SavePlaceUseCase
import com.example.roamready.domain.usecase.place.SearchPlacesUseCase
import com.example.roamready.domain.usecase.place.UnsavePlaceUseCase
import com.example.roamready.domain.usecase.sync.ObserveSyncStateUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PlacesViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `search filter and save events operate on cached places`() = runTest {
        val cityRepository = FakeCityRepository().apply { cities.value = listOf(cachedCity()) }
        val placeRepository = FakePlaceRepository().apply {
            places.value = listOf(
                cachedPlace(),
                cachedPlace(id = "market", name = "Food Market", category = PlaceCategory.FOOD),
            )
        }
        val savedRepository = FakeSavedPlaceRepository()
        val viewModel = PlacesViewModel(
            savedStateHandle = SavedStateHandle(mapOf("cityId" to "lisbon")),
            observePlaces = ObservePlacesUseCase(placeRepository),
            observeCity = ObserveCityDetailUseCase(cityRepository),
            observeSyncState = ObserveSyncStateUseCase(FakeSyncRepository()),
            refreshPlaces = RefreshPlacesUseCase(placeRepository),
            savePlace = SavePlaceUseCase(savedRepository),
            unsavePlace = UnsavePlaceUseCase(savedRepository),
            searchPlaces = SearchPlacesUseCase(),
            filterPlaces = FilterPlacesUseCase(),
            timeFormatter = RelativeTimeFormatter(FakeClock()),
        )
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect() }
        advanceUntilIdle()

        viewModel.onCategorySelected(PlaceCategory.FOOD)
        advanceUntilIdle()
        assertEquals(listOf("market"), viewModel.uiState.value.places.map { it.id })

        viewModel.onCategorySelected(null)
        viewModel.onSearchQueryChanged("tower")
        advanceUntilIdle()
        assertEquals(listOf("belem-tower"), viewModel.uiState.value.places.map { it.id })

        viewModel.onSaveToggled(viewModel.uiState.value.places.single())
        advanceUntilIdle()
        assertEquals(listOf("belem-tower"), savedRepository.savedIds)
    }
}
