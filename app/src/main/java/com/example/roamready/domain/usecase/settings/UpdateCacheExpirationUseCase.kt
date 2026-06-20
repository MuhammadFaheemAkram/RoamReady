package com.example.roamready.domain.usecase.settings

import com.example.roamready.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateCacheExpirationUseCase @Inject constructor(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(expirationMillis: Long) =
        repository.setCacheExpiration(expirationMillis)
}
