package com.example.roamready.di

import com.example.roamready.data.repository.CityRepositoryImpl
import com.example.roamready.data.repository.ItineraryRepositoryImpl
import com.example.roamready.data.repository.PlaceRepositoryImpl
import com.example.roamready.data.repository.SavedPlaceRepositoryImpl
import com.example.roamready.data.repository.SettingsRepositoryImpl
import com.example.roamready.data.repository.SyncRepositoryImpl
import com.example.roamready.domain.repository.CityRepository
import com.example.roamready.domain.repository.ItineraryRepository
import com.example.roamready.domain.repository.PlaceRepository
import com.example.roamready.domain.repository.SavedPlaceRepository
import com.example.roamready.domain.repository.SettingsRepository
import com.example.roamready.domain.repository.SyncRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindCityRepository(impl: CityRepositoryImpl): CityRepository
    @Binds @Singleton abstract fun bindPlaceRepository(impl: PlaceRepositoryImpl): PlaceRepository
    @Binds @Singleton abstract fun bindSavedPlaceRepository(impl: SavedPlaceRepositoryImpl): SavedPlaceRepository
    @Binds @Singleton abstract fun bindItineraryRepository(impl: ItineraryRepositoryImpl): ItineraryRepository
    @Binds @Singleton abstract fun bindSyncRepository(impl: SyncRepositoryImpl): SyncRepository
    @Binds @Singleton abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
}
