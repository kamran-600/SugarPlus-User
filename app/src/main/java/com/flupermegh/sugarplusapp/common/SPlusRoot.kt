package com.flupermegh.sugarplusapp.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalAbsoluteTonalElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Bottom
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import com.flupermegh.sugarplusapp.R
import com.flupermegh.sugarplusapp.navigation.SPlusNavigation
import com.flupermegh.sugarplusapp.navigation.TopLevelDestinations
import kotlinx.coroutines.launch
import kotlin.reflect.KFunction1

@OptIn(
    ExperimentalComposeUiApi::class,
    ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class,
)
@Composable
internal fun SPlusRoot(
    appState: AppState = rememberAppState(),
    sheetState: ModalBottomSheetState,
) {
    val destination = appState.currentTopLevelDestination
    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    val scope = rememberCoroutineScope()

    CompositionLocalProvider {
        //content Background
        Surface(
            modifier = Modifier.fillMaxSize(),
        ) {
            CompositionLocalProvider(LocalAbsoluteTonalElevation provides 0.dp) {
                ModalBottomSheetLayout(
                    modifier = Modifier.fillMaxSize(),
                    sheetState = sheetState,
                    sheetShape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
                    sheetContent = {

                    },
                    sheetBackgroundColor = MaterialTheme.colorScheme.surface
                ) {
                    Scaffold (
                        bottomBar = {
                            if (destination != null) {
                                BottomBar(
                                    destinations = appState.topLevelDestinations,
                                    onNavigateToDestination = appState::navigateToTopLevelDestination,
                                    currentDestination = appState.currentDestination
                                )
                            }
                        }
                    ) {
                        it
                        val topText = remember {
                            mutableStateOf("")
                        }
                        val topBarTextChange = {newTitle: String->
                            topText.value = newTitle
                        }
                        Row(
                            Modifier
                                .fillMaxSize()
                                .systemBarsPadding()
                                .windowInsetsPadding(
                                    WindowInsets.safeDrawing.only(
                                        WindowInsetsSides.Horizontal
                                    )
                                )
                        ) {
                            Column(
                                Modifier.fillMaxSize(),
                            ) {
                                // Show the top app bar on top level destinations.
                                if (destination != null) {
                                    TopAppBar (
                                        modifier = Modifier.align(CenterHorizontally),
                                        title = {
                                            if (topText.value.isEmpty()) {
                                                Image(
                                                    modifier = Modifier.fillMaxWidth()
                                                        .align(CenterHorizontally)
                                                        .height(35.dp)
                                                        .padding(start = 35.dp),
                                                    painter = painterResource(R.drawable.sugar_plus_logo),
                                                    contentDescription = "Logo",
                                                    contentScale = ContentScale.Fit
                                                )
                                            } else {
                                                Text(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    textAlign = TextAlign.Center,
                                                    text = topText.value,
                                                    color = Color.Black,
                                                    fontSize = 16.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        },

                                        actions = {
                                            if(topText.value.isEmpty()) {
                                                IconButton(onClick = {

                                                }) {
                                                    Icon(
                                                        painterResource(id = R.drawable.language),
                                                        contentDescription = "Search",
                                                        tint = Color(R.color.dark_tint)
                                                    )
                                                }
                                            }
                                        },
                                        colors = TopAppBarDefaults.smallTopAppBarColors(
                                            containerColor = colorResource(id = R.color.primary_pink)
                                        ),
                                        scrollBehavior = scrollBehavior,
                                    )
                                }

                                SPlusNavigation(
                                    navController = appState.navController,
                                    onBackClick = appState::onBackClick,
                                    openLoginBottomSheet = {
                                        scope.launch {}
                                    },
                                    showBottomNavigation = {},
                                    topBarTextChange = topBarTextChange
                                )
                            }
                        }

                    }

                }
            }
        }
    }
}


@Composable
private fun BottomBar(
    destinations: List<TopLevelDestinations>,
    onNavigateToDestination: KFunction1<TopLevelDestinations, Unit>,
    currentDestination: NavDestination?
) {
    val color = colorResource(id = R.color.primary_pink)
    val colorMid = colorResource(id = R.color.med_pink)
    val colorDark = colorResource(id = R.color.dark_pink)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .systemBarsPadding(),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(
                    WindowInsets.navigationBars
                )
                .background(color),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = CenterVertically
        ) {
            destinations.forEach { destination ->
                val selected = currentDestination.isTopLevelDestinationInHierarchy(destination)

                Box(
                    modifier = Modifier
                        .height(60.dp)
                        .weight(0.2f)
                        .align(CenterVertically)
                        .clickable(onClick = {
                            onNavigateToDestination(destination)
                        })
                ) {
                    Column(
                        modifier = Modifier
                            .wrapContentSize()
                            .align(Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                    ) {
                        val icon = if (selected) {
                            destination.selectedIcon
                        } else {
                            destination.unselectedIcon
                        }
                        Icon(
                            icon,
                            contentDescription = null,
                            tint = if (selected) colorDark else colorMid,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(top = 6.dp, start = 10.dp, end = 10.dp)
                        )

                        Text(
                            modifier = Modifier.wrapContentWidth(),
                            text = if (selected) stringResource(destination.titleTextIdSelected) else stringResource(destination.titleTextId),
                            softWrap = false,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center,
                            color = if (selected) colorDark else colorMid,
                        )
                    }

                }
            }
        }
    }
}

private fun NavDestination?.isTopLevelDestinationInHierarchy(destination: TopLevelDestinations) =
    this?.hierarchy?.any {
        it.route?.contains(destination.name, true) ?: false
    } ?: false