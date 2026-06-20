package com.example.roamready.domain.usecase.settings

import com.example.roamready.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateAutoSyncUseCase @Inject constructor(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(enabled: Boolean) = repository.setAutoSync(enabled)
}
