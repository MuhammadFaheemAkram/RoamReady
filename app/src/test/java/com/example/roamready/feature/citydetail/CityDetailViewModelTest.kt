package com.example.roamready.feature.citydetail

import androidx.lifecycle.SavedStateHandle
import com.example.roamready.core.common.time.RelativeTimeFormatter
import com.example.roamready.core.testing.FakeCityRepository
import com.example.roamready.core.testing.FakeClock
import com.example.roamready.core.testing.FakePlaceRepository
import com.example.roamready.core.testing.FakeSyncRepository
import com.example.roamready.core.testing.MainDispatcherRule
import com.example.roamready.core.testing.cachedCity
import com.example.roamready.core.testing.cachedPlace
import com.example.roamready.domain.usecase.city.ObserveCityDetailUseCase
import com.example.roamready.domain.usecase.city.RefreshCityUseCase
import com.example.roamready.domain.usecase.place.ObservePopularPlacesUseCase
import com.example.roamready.domain.usecase.sync.ObserveSyncStateUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CityDetailViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `cached city and places produce offline-ready detail state`() = runTest {
        val cityRepository = FakeCityRepository().apply { cities.value = listOf(cachedCity()) }
        val placeRepository = FakePlaceRepository().apply { places.value = listOf(cachedPlace()) }
        val syncRepository = FakeSyncRepository()
        val viewModel = CityDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("cityId" to "lisbon")),
            observeCityDetail = ObserveCityDetailUseCase(cityRepository),
            observePopularPlaces = ObservePopularPlacesUseCase(placeRepository),
            observeSyncState = ObserveSyncStateUseCase(syncRepository),
            refreshCity = RefreshCityUseCase(cityRepository),
            timeFormatter = RelativeTimeFormatter(FakeClock()),
        )
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect() }
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isLoading)
        assertEquals("Lisbon", viewModel.uiState.value.city?.name)
        assertEquals("Belém Tower", viewModel.uiState.value.popularPlaces.single().name)
    }
}
