package com.flupermegh.sugarplusapp.features.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.flupermegh.sugarplusapp.common.animatedComposable
import java.lang.reflect.Modifier

const val homeGraphRoutePattern = "home_graph"
const val homeNavigationRoute = "home_route"

fun NavController.navigateToHome(navOptions: NavOptions? = null) {
    this.navigate(homeGraphRoutePattern, navOptions)
}

fun NavGraphBuilder.homeGraph(
    modifier: Modifier = Modifier(),
    showBottomNavigation: () -> Unit,
    nestedGraphs: NavGraphBuilder.() -> Unit,
    topBarTextChange: (String) -> Unit,
    navigateToCategory: (String) -> Unit
) {
    navigation(
        route = homeGraphRoutePattern,
        startDestination = homeNavigationRoute
    ) {
        animatedComposable(
            route = homeNavigationRoute
        ) {
            HomeRoute(
                navigateToCategory = navigateToCategory
            )
            topBarTextChange("")
        }
        nestedGraphs()
    }
}