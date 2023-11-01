package com.flupermegh.sugarplusapp.features.account

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.flupermegh.sugarplusapp.common.animatedComposable
import java.lang.reflect.Modifier

const val accountGraphRoutePattern = "account_graph"
const val accountNavigationRoute = "account_route"

fun NavController.navigateToAccount(navOptions: NavOptions? = null) {
    this.navigate(accountGraphRoutePattern, navOptions)
}

fun NavGraphBuilder.accountGraph(
    modifier: Modifier = Modifier(),
    showBottomNavigation: () -> Unit,
    nestedGraphs: NavGraphBuilder.() -> Unit,
    topBarTextChange: (String) -> Unit
) {
    navigation(
        route = accountGraphRoutePattern,
        startDestination = accountNavigationRoute
    ) {
        animatedComposable(
            route = accountNavigationRoute
        ) {
            AccountRoute(

            )
            topBarTextChange("App Settings")
        }
        nestedGraphs()
    }
}