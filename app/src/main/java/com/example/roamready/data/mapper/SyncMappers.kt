package com.example.roamready.data.mapper

import com.example.roamready.core.database.entity.SyncLogEntity
import com.example.roamready.domain.model.SyncLog

fun SyncLogEntity.toDomain(): SyncLog = SyncLog(
    id = id,
    timestamp = timestamp,
    operation = operation,
    isSuccess = isSuccess,
    message = message,
)
