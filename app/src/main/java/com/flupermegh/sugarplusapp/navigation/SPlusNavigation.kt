package com.flupermegh.sugarplusapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.flupermegh.sugarplusapp.features.account.accountGraph
import com.flupermegh.sugarplusapp.features.category.categoryGraph
import com.flupermegh.sugarplusapp.features.category.navigateToCategory
import com.flupermegh.sugarplusapp.features.home.homeGraph
import com.flupermegh.sugarplusapp.features.home.homeGraphRoutePattern

@Composable
fun SPlusNavigation(
    navController: NavHostController,
    onBackClick: () -> Unit,
    startDestination: String = homeGraphRoutePattern,
    openLoginBottomSheet: () -> Unit,
    showBottomNavigation: () -> Unit,
    topBarTextChange: (String) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier,
    ) {
        homeGraph(
            showBottomNavigation = showBottomNavigation,
            nestedGraphs = {

            },
            topBarTextChange = topBarTextChange,
            navigateToCategory = {categoryId ->
                navController.navigateToCategory(categoryId)
            }
        )

        categoryGraph(
            showBottomNavigation = showBottomNavigation,
            topBarTextChange = topBarTextChange,
            nestedGraphs = {

            }
        )

        accountGraph(
            showBottomNavigation = showBottomNavigation,
            topBarTextChange = topBarTextChange,
            nestedGraphs = {

            }
        )
    }
}