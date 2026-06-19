package com.example.roamready.domain.repository

import com.example.roamready.domain.model.SyncLog
import com.example.roamready.domain.model.SyncState
import kotlinx.coroutines.flow.Flow

interface SyncRepository {
    fun observeSyncState(): Flow<SyncState>
    fun observeSyncLogs(): Flow<List<SyncLog>>
    suspend fun syncAll(): Result<Unit>
    suspend fun clearCache()
}
