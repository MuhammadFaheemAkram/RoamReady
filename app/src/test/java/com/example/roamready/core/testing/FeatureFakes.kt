package com.example.roamready.core.testing

import com.example.roamready.core.common.time.Clock
import com.example.roamready.domain.model.CacheStatus
import com.example.roamready.domain.model.City
import com.example.roamready.domain.model.Place
import com.example.roamready.domain.model.PlaceCategory
import com.example.roamready.domain.model.SyncLog
import com.example.roamready.domain.model.SyncState
import com.example.roamready.domain.repository.CityRepository
import com.example.roamready.domain.repository.PlaceRepository
import com.example.roamready.domain.repository.SavedPlaceRepository
import com.example.roamready.domain.repository.SyncRepository
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeClock(var now: Long = 10_000L) : Clock {
    override fun currentTimeMillis(): Long = now
}

class FakeCityRepository : CityRepository {
    val cities = MutableStateFlow<List<City>>(emptyList())
    var refreshResult: Result<Unit> = Result.success(Unit)
    var refreshGate: CompletableDeferred<Unit>? = null
    var refreshCalls = 0

    override fun observeCities(): Flow<List<City>> = cities
    override fun observeCity(cityId: String): Flow<City?> =
        cities.map { values -> values.firstOrNull { it.id == cityId } }

    override suspend fun refreshCities(): Result<Unit> {
        refreshCalls++
        refreshGate?.await()
        return refreshResult
    }

    override suspend fun refreshCity(cityId: String): Result<Unit> = refreshCities()
}

class FakePlaceRepository : PlaceRepository {
    val places = MutableStateFlow<List<Place>>(emptyList())

    override fun observePlaces(cityId: String): Flow<List<Place>> =
        places.map { values -> values.filter { it.cityId == cityId } }

    override fun observePlace(placeId: String): Flow<Place?> =
        places.map { values -> values.firstOrNull { it.id == placeId } }

    override suspend fun refreshPlaces(cityId: String): Result<Unit> = Result.success(Unit)
}

class FakeSavedPlaceRepository : SavedPlaceRepository {
    val places = MutableStateFlow<List<Place>>(emptyList())
    val savedIds = mutableListOf<String>()
    val unsavedIds = mutableListOf<String>()

    override fun observeSavedPlaces(): Flow<List<Place>> = places

    override suspend fun savePlace(placeId: String) {
        savedIds += placeId
    }

    override suspend fun unsavePlace(placeId: String) {
        unsavedIds += placeId
        places.value = places.value.filterNot { it.id == placeId }
    }
}

class FakeSyncRepository : SyncRepository {
    val state = MutableStateFlow(syncState())
    val logs = MutableStateFlow<List<SyncLog>>(emptyList())

    override fun observeSyncState(): Flow<SyncState> = state
    override fun observeSyncLogs(): Flow<List<SyncLog>> = logs
    override suspend fun syncAll(): Result<Unit> = Result.success(Unit)
    override suspend fun clearCache() = Unit
}

fun cachedCity(
    id: String = "lisbon",
    name: String = "Lisbon",
    country: String = "Portugal",
) = City(
    id = id,
    name = name,
    country = country,
    description = "A cached city guide",
    imageUrl = "",
    travelTips = listOf("Start early"),
    lastUpdated = 9_000L,
    cacheStatus = CacheStatus.FRESH,
)

fun cachedPlace(
    id: String = "belem-tower",
    cityId: String = "lisbon",
    name: String = "Belém Tower",
    category: PlaceCategory = PlaceCategory.LANDMARK,
    isSaved: Boolean = false,
) = Place(
    id = id,
    cityId = cityId,
    name = name,
    description = "Riverside landmark",
    category = category,
    imageUrl = "",
    rating = 4.6,
    isSaved = isSaved,
)

fun syncState(
    isOnline: Boolean = true,
    cacheStatus: CacheStatus = CacheStatus.FRESH,
) = SyncState(
    isOnline = isOnline,
    isSyncing = false,
    lastSuccessfulSync = 9_000L,
    lastFailedSync = null,
    cacheStatus = cacheStatus,
    cachedCitiesCount = 1,
    cachedPlacesCount = 1,
    savedPlacesCount = 0,
)
