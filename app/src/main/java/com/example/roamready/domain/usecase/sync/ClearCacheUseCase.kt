package com.example.roamready.domain.usecase.sync

import com.example.roamready.domain.repository.SyncRepository
import javax.inject.Inject

class ClearCacheUseCase @Inject constructor(
    private val repository: SyncRepository,
) {
    suspend operator fun invoke() = repository.clearCache()
}
