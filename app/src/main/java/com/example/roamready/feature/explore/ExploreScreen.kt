package com.example.roamready.feature.explore

import androidx.compose.runtime.Composable
import com.example.roamready.core.designsystem.component.FoundationPlaceholder

@Composable
fun ExploreScreen(onOpenCity: (String) -> Unit) {
    FoundationPlaceholder(
        title = "Ready to roam?",
        description = "Cached city guides, search, refresh, and offline status arrive in Phase 3.",
        actionLabel = "Preview city navigation",
        onAction = { onOpenCity("demo-city") },
    )
}
