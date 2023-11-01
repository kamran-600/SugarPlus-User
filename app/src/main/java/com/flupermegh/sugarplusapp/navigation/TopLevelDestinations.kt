package com.flupermegh.sugarplusapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import com.flupermegh.sugarplusapp.R

enum class TopLevelDestinations(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val iconTextId: Int,
    val titleTextId: Int,
    val titleTextIdSelected: Int
) {
    HOME(
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Filled.Home,
        iconTextId = R.string.home,
        titleTextId = R.string.home,
        titleTextIdSelected = R.string.home_sel
    ),
    CATEGORY(
        selectedIcon = Icons.Filled.Star,
        unselectedIcon = Icons.Filled.Star,
        iconTextId = R.string.category,
        titleTextId = R.string.category,
        titleTextIdSelected = R.string.category_sel
    ),
    FAVOURITE(
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Filled.Favorite,
        iconTextId = R.string.fav,
        titleTextId = R.string.fav,
        titleTextIdSelected = R.string.fav_sel
    ),
    BAG(
        selectedIcon = Icons.Filled.ShoppingCart,
        unselectedIcon = Icons.Filled.ShoppingCart,
        iconTextId = R.string.bag,
        titleTextId = R.string.bag,
        titleTextIdSelected = R.string.bag_sel
    ),
    ACCOUNT(
        selectedIcon = Icons.Filled.AccountCircle,
        unselectedIcon = Icons.Filled.AccountCircle,
        iconTextId = R.string.account,
        titleTextId = R.string.account,
        titleTextIdSelected = R.string.account
    )
}