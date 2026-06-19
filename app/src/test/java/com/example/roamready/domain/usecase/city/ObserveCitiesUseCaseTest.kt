package com.example.roamready.domain.usecase.city

import app.cash.turbine.test
import com.example.roamready.core.testing.FakeCityRepository
import com.example.roamready.core.testing.cachedCity
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ObserveCitiesUseCaseTest {
    @Test
    fun `cached repository updates flow through use case`() = runTest {
        val repository = FakeCityRepository()
        val useCase = ObserveCitiesUseCase(repository)

        useCase().test {
            assertEquals(emptyList<Any>(), awaitItem())
            repository.cities.value = listOf(cachedCity())
            assertEquals("Lisbon", awaitItem().single().name)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
