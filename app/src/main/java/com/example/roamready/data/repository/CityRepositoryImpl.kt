package com.example.roamready.data.repository

import androidx.room.withTransaction
import com.example.roamready.core.common.dispatcher.IoDispatcher
import com.example.roamready.core.common.time.Clock
import com.example.roamready.core.database.RoamReadyDatabase
import com.example.roamready.core.database.dao.CityDao
import com.example.roamready.core.datastore.RoamReadyPreferencesDataSource
import com.example.roamready.core.network.NetworkMonitor
import com.example.roamready.core.network.OfflineException
import com.example.roamready.core.network.TravelApiService
import com.example.roamready.data.mapper.toDomain
import com.example.roamready.data.mapper.toEntity
import com.example.roamready.domain.model.CachePolicy
import com.example.roamready.domain.model.City
import com.example.roamready.domain.repository.CityRepository
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class CityRepositoryImpl @Inject constructor(
    private val database: RoamReadyDatabase,
    private val cityDao: CityDao,
    private val api: TravelApiService,
    private val networkMonitor: NetworkMonitor,
    private val preferences: RoamReadyPreferencesDataSource,
    private val clock: Clock,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : CityRepository {
    override fun observeCities(): Flow<List<City>> = combine(
        cityDao.observeCities(),
        preferences.settings,
    ) { entities, settings ->
        val now = clock.currentTimeMillis()
        val policy = CachePolicy(settings.cacheExpirationMillis)
        entities.map { it.toDomain(policy, now) }
    }

    override fun observeCity(cityId: String): Flow<City?> = combine(
        cityDao.observeCity(cityId),
        preferences.settings,
    ) { entity, settings ->
        entity?.toDomain(
            cachePolicy = CachePolicy(settings.cacheExpirationMillis),
            now = clock.currentTimeMillis(),
        )
    }

    override suspend fun refreshCities(): Result<Unit> = refresh {
        val cachedAt = clock.currentTimeMillis()
        val entities = api.getCities().map { it.toEntity(cachedAt) }
        database.withTransaction {
            cityDao.deleteAll()
            cityDao.upsertCities(entities)
        }
    }

    override suspend fun refreshCity(cityId: String): Result<Unit> = refresh {
        cityDao.upsertCity(api.getCityDetails(cityId).toEntity(clock.currentTimeMillis()))
    }

    private suspend fun refresh(block: suspend () -> Unit): Result<Unit> = withContext(ioDispatcher) {
        try {
            if (!networkMonitor.isOnline.first()) throw OfflineException()
            block()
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
