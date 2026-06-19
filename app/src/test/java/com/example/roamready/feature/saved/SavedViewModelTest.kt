package com.example.roamready.feature.saved

import com.example.roamready.core.testing.FakeCityRepository
import com.example.roamready.core.testing.FakeSavedPlaceRepository
import com.example.roamready.core.testing.FakeSyncRepository
import com.example.roamready.core.testing.MainDispatcherRule
import com.example.roamready.core.testing.cachedPlace
import com.example.roamready.core.testing.syncState
import com.example.roamready.domain.usecase.city.ObserveCitiesUseCase
import com.example.roamready.domain.usecase.saved.ObserveSavedPlacesUseCase
import com.example.roamready.domain.usecase.saved.RemoveSavedPlaceUseCase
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
class SavedViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `saved snapshots remain grouped when city cache is empty and device offline`() = runTest {
        val savedRepository = FakeSavedPlaceRepository().apply {
            places.value = listOf(cachedPlace(isSaved = true))
        }
        val syncRepository = FakeSyncRepository().apply { state.value = syncState(isOnline = false) }
        val viewModel = SavedViewModel(
            observeSavedPlaces = ObserveSavedPlacesUseCase(savedRepository),
            observeCities = ObserveCitiesUseCase(FakeCityRepository()),
            observeSyncState = ObserveSyncStateUseCase(syncRepository),
            removeSavedPlace = RemoveSavedPlaceUseCase(savedRepository),
        )
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect() }
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isOnline)
        assertEquals("Lisbon", viewModel.uiState.value.groups.single().cityName)
        assertEquals("Belém Tower", viewModel.uiState.value.groups.single().places.single().name)

        viewModel.remove("belem-tower")
        advanceUntilIdle()
        assertEquals(emptyList<SavedCityGroupUiModel>(), viewModel.uiState.value.groups)
    }
}
