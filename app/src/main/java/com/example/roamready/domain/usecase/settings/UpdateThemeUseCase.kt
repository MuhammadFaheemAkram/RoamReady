package com.example.roamready.domain.usecase.settings

import com.example.roamready.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateThemeUseCase @Inject constructor(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(darkModeEnabled: Boolean) =
        repository.setDarkMode(darkModeEnabled)
}
