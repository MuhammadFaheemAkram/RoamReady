package com.example.roamready.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.roamready.feature.citydetail.CityDetailScreen
import com.example.roamready.feature.explore.ExploreScreen
import com.example.roamready.feature.itinerary.ItineraryScreen
import com.example.roamready.feature.places.PlacesScreen
import com.example.roamready.feature.saved.SavedScreen
import com.example.roamready.feature.settings.SettingsScreen
import com.example.roamready.feature.synccenter.SyncCenterScreen

@Composable
fun RoamReadyNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = RoamReadyDestination.Explore.route,
        modifier = modifier,
    ) {
        composable(RoamReadyDestination.Explore.route) {
            ExploreScreen(
                onOpenCity = { cityId ->
                    navController.navigate(RoamReadyDestination.CityDetail.route(cityId))
                },
            )
        }
        composable(RoamReadyDestination.CityDetail.route) { backStackEntry ->
            val cityId = backStackEntry.arguments?.getString("cityId").orEmpty()
            CityDetailScreen(
                cityId = cityId,
                onOpenPlaces = {
                    navController.navigate(RoamReadyDestination.Places.route(cityId))
                },
            )
        }
        composable(RoamReadyDestination.Places.route) { backStackEntry ->
            PlacesScreen(cityId = backStackEntry.arguments?.getString("cityId").orEmpty())
        }
        composable(RoamReadyDestination.Saved.route) { SavedScreen() }
        composable(RoamReadyDestination.Itinerary.route) { ItineraryScreen() }
        composable(RoamReadyDestination.SyncCenter.route) { SyncCenterScreen() }
        composable(RoamReadyDestination.Settings.route) { SettingsScreen() }
    }
}
