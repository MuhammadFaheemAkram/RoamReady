package com.example.roamready.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.roamready.core.database.dao.CityDao
import com.example.roamready.core.database.dao.ItineraryDao
import com.example.roamready.core.database.dao.PlaceDao
import com.example.roamready.core.database.dao.SavedPlaceDao
import com.example.roamready.core.database.dao.SyncDao
import com.example.roamready.core.database.entity.CityEntity
import com.example.roamready.core.database.entity.ItineraryEntity
import com.example.roamready.core.database.entity.ItineraryPlaceEntity
import com.example.roamready.core.database.entity.PlaceEntity
import com.example.roamready.core.database.entity.SavedPlaceEntity
import com.example.roamready.core.database.entity.SyncLogEntity

@Database(
    entities = [
        CityEntity::class,
        PlaceEntity::class,
        SavedPlaceEntity::class,
        ItineraryEntity::class,
        ItineraryPlaceEntity::class,
        SyncLogEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(RoamReadyTypeConverters::class)
abstract class RoamReadyDatabase : RoomDatabase() {
    abstract fun cityDao(): CityDao
    abstract fun placeDao(): PlaceDao
    abstract fun savedPlaceDao(): SavedPlaceDao
    abstract fun itineraryDao(): ItineraryDao
    abstract fun syncDao(): SyncDao
}
