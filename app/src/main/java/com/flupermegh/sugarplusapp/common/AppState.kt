package com.flupermegh.sugarplusapp.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.core.os.trace
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.flupermegh.sugarplusapp.features.account.accountNavigationRoute
import com.flupermegh.sugarplusapp.features.account.navigateToAccount
import com.flupermegh.sugarplusapp.features.category.categoryNavigationRoute
import com.flupermegh.sugarplusapp.features.category.navigateToCategory
import com.flupermegh.sugarplusapp.features.home.homeNavigationRoute
import com.flupermegh.sugarplusapp.features.home.navigateToHome
import com.flupermegh.sugarplusapp.navigation.TopLevelDestinations
import kotlinx.coroutines.CoroutineScope

@Composable
fun rememberAppState(
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
    navController: NavHostController = rememberNavController()
): AppState {
    return remember(navController, coroutineScope) {
         AppState(navController, coroutineScope)
    }
}

@Stable
class AppState(
    val navController: NavHostController,
    val coroutineScope: CoroutineScope
) {
    val currentDestination: NavDestination?
        @Composable get() = navController
            .currentBackStackEntryAsState().value?.destination

    val currentTopLevelDestination: TopLevelDestinations?
        @Composable get() =
            when (currentDestination?.route?.split("/")?.get(0)) {
                homeNavigationRoute -> TopLevelDestinations.HOME
                categoryNavigationRoute -> TopLevelDestinations.CATEGORY
//                favouriteNavigationRoute -> TopLevelDestinations.FAVOURITE
//                bagNavigationRoute -> TopLevelDestinations.BAG
                accountNavigationRoute -> TopLevelDestinations.ACCOUNT
                else -> null
            }

    val topLevelDestinations: List<TopLevelDestinations> = TopLevelDestinations.values().asList()

    fun navigateToTopLevelDestination(topLevelDestination: TopLevelDestinations) {
        trace("Navigation: ${topLevelDestination.name}") {
            val topLevelNavOptions = navOptions {
                // Pop up to the start destination of the graph to
                // avoid building up a large stack of destinations
                // on the back stack as users select items
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                // Avoid multiple copies of the same destination when
                // reselecting the same item
                launchSingleTop = true
                // Restore state when reselecting a previously selected item
                //Commenting this because on click of schedule chip, we want to open Matches tab
                restoreState = true
            }

            when (topLevelDestination) {
                TopLevelDestinations.HOME -> navController.navigateToHome(topLevelNavOptions)
                TopLevelDestinations.CATEGORY -> navController.navigateToCategory(null,topLevelNavOptions)
//                TopLevelDestinations.FAVOURITE -> navController.navigateToFavourite(topLevelNavOptions)
//                TopLevelDestinations.BAG -> navController.navigateToBag(topLevelNavOptions)
                TopLevelDestinations.ACCOUNT -> navController.navigateToAccount(topLevelNavOptions)
                else -> navController.navigateToHome(topLevelNavOptions)
            }

            fun onBackClick() {
                navController.popBackStack()
            }
        }
    }

    fun onBackClick() {
        navController.popBackStack()
    }}
