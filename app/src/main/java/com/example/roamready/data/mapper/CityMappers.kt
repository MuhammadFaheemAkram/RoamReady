package com.example.roamready.data.mapper

import com.example.roamready.core.database.entity.CityEntity
import com.example.roamready.data.city.remote.CityDto
import com.example.roamready.domain.model.CachePolicy
import com.example.roamready.domain.model.City

fun CityDto.toEntity(cachedAt: Long): CityEntity = CityEntity(
    id = id,
    name = name,
    country = country,
    description = description,
    imageUrl = imageUrl,
    travelTips = travelTips,
    lastUpdated = cachedAt,
)

fun CityEntity.toDomain(cachePolicy: CachePolicy, now: Long): City = City(
    id = id,
    name = name,
    country = country,
    description = description,
    imageUrl = imageUrl,
    travelTips = travelTips,
    lastUpdated = lastUpdated,
    cacheStatus = cachePolicy.statusFor(lastUpdated = lastUpdated, now = now),
)
