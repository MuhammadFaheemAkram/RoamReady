package com.example.roamready.domain.usecase.sync

import com.example.roamready.domain.repository.SyncRepository
import javax.inject.Inject

class SyncAllUseCase @Inject constructor(
    private val repository: SyncRepository,
) {
    suspend operator fun invoke(): Result<Unit> = repository.syncAll()
}
