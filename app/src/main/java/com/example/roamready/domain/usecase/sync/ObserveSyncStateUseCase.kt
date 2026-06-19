package com.example.roamready.domain.usecase.sync

import com.example.roamready.domain.model.SyncState
import com.example.roamready.domain.repository.SyncRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveSyncStateUseCase @Inject constructor(
    private val repository: SyncRepository,
) {
    operator fun invoke(): Flow<SyncState> = repository.observeSyncState()
}
