package com.example.roamready.domain.usecase.sync

import com.example.roamready.domain.model.CachePolicy
import com.example.roamready.domain.model.CacheStatus
import javax.inject.Inject

class CalculateCacheStatusUseCase @Inject constructor() {
    operator fun invoke(
        lastUpdated: Long?,
        now: Long,
        expirationMillis: Long,
        hasData: Boolean,
    ): CacheStatus = CachePolicy(expirationMillis).statusFor(lastUpdated, now, hasData)
}
