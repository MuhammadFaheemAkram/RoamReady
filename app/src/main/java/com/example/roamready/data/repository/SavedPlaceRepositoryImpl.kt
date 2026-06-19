package com.example.roamready.data.repository

import com.example.roamready.core.common.dispatcher.IoDispatcher
import com.example.roamready.core.common.time.Clock
import com.example.roamready.core.database.dao.PlaceDao
import com.example.roamready.core.database.dao.SavedPlaceDao
import com.example.roamready.data.mapper.toDomain
import com.example.roamready.data.mapper.toSavedEntity
import com.example.roamready.domain.model.Place
import com.example.roamready.domain.repository.SavedPlaceRepository
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class SavedPlaceRepositoryImpl @Inject constructor(
    private val placeDao: PlaceDao,
    private val savedPlaceDao: SavedPlaceDao,
    private val clock: Clock,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : SavedPlaceRepository {
    override fun observeSavedPlaces(): Flow<List<Place>> =
        savedPlaceDao.observeSavedPlaces().map { places -> places.map { it.toDomain() } }

    override suspend fun savePlace(placeId: String) = withContext(ioDispatcher) {
        val place = requireNotNull(placeDao.getPlace(placeId)) {
            "Place must be cached before it can be saved: $placeId"
        }
        savedPlaceDao.upsert(place.toSavedEntity(clock.currentTimeMillis()))
    }

    override suspend fun unsavePlace(placeId: String) = withContext(ioDispatcher) {
        savedPlaceDao.delete(placeId)
    }
}
