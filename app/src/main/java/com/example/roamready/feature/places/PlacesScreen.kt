package com.example.roamready.feature.places

import androidx.compose.runtime.Composable
import com.example.roamready.core.designsystem.component.FoundationPlaceholder

@Composable
fun PlacesScreen(cityId: String) {
    FoundationPlaceholder(
        title = "Places",
        description = "Searchable, filterable places for $cityId arrive in Phase 4.",
    )
}
