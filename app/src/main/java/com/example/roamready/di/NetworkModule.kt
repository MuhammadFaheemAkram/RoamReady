package com.example.roamready.di

import com.example.roamready.core.network.FakeNetworkMonitor
import com.example.roamready.core.network.FakeTravelApiService
import com.example.roamready.core.network.NetworkMonitor
import com.example.roamready.core.network.TravelApiService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {
    @Binds
    @Singleton
    abstract fun bindTravelApiService(implementation: FakeTravelApiService): TravelApiService

    @Binds
    @Singleton
    abstract fun bindNetworkMonitor(implementation: FakeNetworkMonitor): NetworkMonitor
}
