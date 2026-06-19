package com.example.roamready.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.roamready.feature.citydetail.CityDetailRoute
import com.example.roamready.feature.explore.ExploreRoute
import com.example.roamready.feature.itinerary.ItineraryScreen
import com.example.roamready.feature.places.PlacesRoute
import com.example.roamready.feature.saved.SavedRoute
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
            ExploreRoute(
                onOpenCity = { cityId ->
                    navController.navigate(RoamReadyDestination.CityDetail.route(cityId))
                },
            )
        }
        composable(RoamReadyDestination.CityDetail.route) { backStackEntry ->
            val cityId = backStackEntry.arguments?.getString("cityId").orEmpty()
            CityDetailRoute(
                onOpenPlaces = {
                    navController.navigate(RoamReadyDestination.Places.route(cityId))
                },
            )
        }
        composable(RoamReadyDestination.Places.route) {
            PlacesRoute()
        }
        composable(RoamReadyDestination.Saved.route) {
            SavedRoute(
                onOpenCity = { cityId ->
                    navController.navigate(RoamReadyDestination.CityDetail.route(cityId))
                },
            )
        }
        composable(RoamReadyDestination.Itinerary.route) { ItineraryScreen() }
        composable(RoamReadyDestination.SyncCenter.route) { SyncCenterScreen() }
        composable(RoamReadyDestination.Settings.route) { SettingsScreen() }
    }
}
