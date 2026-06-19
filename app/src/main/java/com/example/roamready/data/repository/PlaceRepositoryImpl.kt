package com.example.roamready.data.repository

import androidx.room.withTransaction
import com.example.roamready.core.common.dispatcher.IoDispatcher
import com.example.roamready.core.common.time.Clock
import com.example.roamready.core.database.RoamReadyDatabase
import com.example.roamready.core.database.dao.PlaceDao
import com.example.roamready.core.database.dao.SavedPlaceDao
import com.example.roamready.core.datastore.RoamReadyPreferencesDataSource
import com.example.roamready.core.network.NetworkMonitor
import com.example.roamready.core.network.OfflineException
import com.example.roamready.core.network.TravelApiService
import com.example.roamready.data.mapper.toDomain
import com.example.roamready.data.mapper.toEntity
import com.example.roamready.domain.model.Place
import com.example.roamready.domain.repository.PlaceRepository
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class PlaceRepositoryImpl @Inject constructor(
    private val database: RoamReadyDatabase,
    private val placeDao: PlaceDao,
    private val savedPlaceDao: SavedPlaceDao,
    private val api: TravelApiService,
    private val networkMonitor: NetworkMonitor,
    private val preferences: RoamReadyPreferencesDataSource,
    private val clock: Clock,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : PlaceRepository {
    override fun observePlaces(cityId: String): Flow<List<Place>> = combine(
        placeDao.observePlaces(cityId),
        savedPlaceDao.observeSavedPlaceIds(),
    ) { places, savedIds ->
        val saved = savedIds.toSet()
        places.map { it.toDomain(it.id in saved) }
    }

    override fun observePlace(placeId: String): Flow<Place?> = combine(
        placeDao.observePlace(placeId),
        savedPlaceDao.observeSavedPlaceIds(),
    ) { place, savedIds ->
        place?.toDomain(place.id in savedIds)
    }

    override suspend fun refreshPlaces(cityId: String): Result<Unit> = withContext(ioDispatcher) {
        try {
            if (!networkMonitor.isOnline.first()) throw OfflineException()
            val cachedAt = clock.currentTimeMillis()
            val places = api.getPlaces(cityId).map { it.toEntity(cachedAt) }
            database.withTransaction {
                placeDao.deleteForCity(cityId)
                placeDao.upsertPlaces(places)
            }
            preferences.recordSuccessfulSync(clock.currentTimeMillis())
            Result.success(Unit)
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (throwable: Throwable) {
            preferences.recordFailedSync(clock.currentTimeMillis())
            Result.failure(throwable)
        }
    }
}
