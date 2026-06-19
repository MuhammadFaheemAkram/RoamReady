package com.example.roamready.feature.citydetail

import androidx.compose.runtime.Composable
import com.example.roamready.core.designsystem.component.FoundationPlaceholder

@Composable
fun CityDetailScreen(
    cityId: String,
    onOpenPlaces: () -> Unit,
) {
    FoundationPlaceholder(
        title = "City details",
        description = "The offline guide for $cityId will be built in Phase 3.",
        actionLabel = "Preview places navigation",
        onAction = onOpenPlaces,
    )
}
