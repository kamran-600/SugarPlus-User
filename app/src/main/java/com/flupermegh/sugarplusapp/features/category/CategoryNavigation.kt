package com.flupermegh.sugarplusapp.features.category

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.flupermegh.sugarplusapp.common.animatedComposable
import java.lang.reflect.Modifier

const val categoryGraphRoutePattern = "category_graph"
const val categoryNavigationRoute = "category_route"

fun NavController.navigateToCategory(
    categoryId: String?,
    navOptions: NavOptions? = null
) {
    this.navigate("$categoryGraphRoutePattern/${categoryId}", navOptions)
}

fun NavGraphBuilder.categoryGraph(
    modifier: Modifier = Modifier(),
    showBottomNavigation: () -> Unit,
    nestedGraphs: NavGraphBuilder.() -> Unit,
    topBarTextChange: (String) -> Unit
) {
    navigation(
        route = "$categoryGraphRoutePattern/{categoryId}",
        startDestination = categoryNavigationRoute
    ) {
        animatedComposable(
            route = categoryNavigationRoute,
            arguments = listOf(
                navArgument("categoryId") {
                    type = NavType.StringType
                }
            )
        ) {
            val categoryId = it.arguments?.getString("categoryId")
            CategoryRoute(
                categoryId = categoryId
            )
            topBarTextChange("Categories")
        }
        nestedGraphs()
    }
}