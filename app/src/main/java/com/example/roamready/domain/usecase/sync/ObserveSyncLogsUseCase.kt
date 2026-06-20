package com.example.roamready.domain.usecase.sync

import com.example.roamready.domain.model.SyncLog
import com.example.roamready.domain.repository.SyncRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveSyncLogsUseCase @Inject constructor(
    private val repository: SyncRepository,
) {
    operator fun invoke(): Flow<List<SyncLog>> = repository.observeSyncLogs()
}
