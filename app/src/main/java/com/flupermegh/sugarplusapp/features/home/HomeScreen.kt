package com.flupermegh.sugarplusapp.features.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Bottom
import androidx.compose.ui.Alignment.Companion.BottomCenter
import androidx.compose.ui.Alignment.Companion.BottomEnd
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Alignment.Companion.TopEnd
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.flupermegh.sugarplusapp.R
import com.flupermegh.sugarplusapp.remote.responses.Banner

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeRoute(
    viewModel: HomeViewModel = hiltViewModel(),
    navigateToCategory: (String) -> Unit
) {
    val uiHomeState by viewModel.uiHomeState.collectAsStateWithLifecycle()
//    val uiBannerState by viewModel.uiBannerUiState.collectAsStateWithLifecycle()
    val uiRecommendState by viewModel.uiRecommendState.collectAsStateWithLifecycle()

    Column {
        var searchTerm by remember {
            mutableStateOf("")
        }
        Box(
            Modifier
                .fillMaxWidth()
                .wrapContentWidth()
                .background(colorResource(R.color.primary_pink))
                .clip(RoundedCornerShape(15.dp))
        ) {

            Card(
                shape = RoundedCornerShape(25.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                border = BorderStroke(1.dp, color = colorResource(id = R.color.dark_pink)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(start = 20.dp, end = 20.dp, bottom = 12.dp)
            ) {
                Box {
                    TextField (
                        modifier = Modifier
                            .wrapContentHeight()
                            .fillMaxWidth()
                            .background(Color.White),
                        textStyle = MaterialTheme.typography.bodySmall,
                        value = searchTerm,
                        onValueChange = {
                            searchTerm = it
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Filled.Search, "Search",
                                tint = colorResource(id = R.color.dark_tint)
                            )
                        },
                        colors = TextFieldDefaults.textFieldColors(
                            backgroundColor = colorResource(
                                id = (R.color.white)
                            ),
                            focusedIndicatorColor = Color.Transparent
                        )
                    )
                    if (searchTerm.isEmpty()) {
                        Text(
                            modifier = Modifier
                                .padding(start = 50.dp, top = 12.dp)
                                .height(60.dp),
                            textAlign = TextAlign.Center.also { TextAlign.Start },
                            text = "Search Here",
                            color = colorResource(id = R.color.fade_grey)
                        )
                    }
                }
            }
        }

        LazyColumn {
            item {
                Column {
                    if (!uiHomeState.loading) {
                        val bannerList = uiHomeState.homePageResponse?.response?.banner_list
                        val topPagerState =
                            rememberPagerState(pageCount = { bannerList?.size ?: 0 })

                        TabRow(
                            selectedTabIndex = topPagerState.currentPage
                        ) {
                            bannerList?.forEachIndexed { index, banner ->
                                Tab(selected = index == topPagerState.currentPage, onClick = {}) {}
                            }
                        }

                        HorizontalPager(
                            state = topPagerState,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp)
                        ) { page ->
                            LaunchedEffect("") {
                                topPagerState.scrollToPage(page)
                            }

                            Column {
                                //showing the banner
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(162.dp)
                                        .padding(horizontal = 29.dp),
                                    shape = RoundedCornerShape(15.dp)
                                ) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .align(CenterHorizontally)
                                            .clip(RoundedCornerShape(5.dp)),
                                        model = bannerList?.get(page)?.image,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "banner",
                                        placeholder = painterResource(id = R.drawable.header_banner)
                                    )
                                }
                            }
                        }

                        Row(Modifier.align(CenterHorizontally)) {
                            bannerList?.forEachIndexed { index: Int, it: Banner ->
                                Image(
                                    painter = painterResource(
                                        id = if (topPagerState.currentPage == index) R.drawable.radio_btn_active else R.drawable.radio_btn_inactive
                                    ),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(17.dp)
                                        .padding(horizontal = 3.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            item {

                if (uiHomeState.loading) {
                    Box(modifier = Modifier.height(40.dp).fillMaxWidth().align(CenterHorizontally)) {
                        CircularProgressIndicator(
                            Modifier.size(40.dp).align(Center).padding(14.dp)
                        )
                    }
                } else {
                    Column {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(CenterHorizontally),
                            text = "Latest",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            color = Color.Companion.Black
                        )
                    }

                    LazyHorizontalGrid(
                        modifier = Modifier
                            .heightIn(min = 30.dp, max = 300.dp)
                            .padding(
                                vertical = 12.dp
                            ),
                        rows = GridCells.Fixed(2)
                    ) {
                        val list = uiHomeState.homePageResponse?.response?.category_list
                        if (list != null) {
                            itemsIndexed(list) { index, item ->
                                Card(
                                    modifier = Modifier
                                        .width(130.dp)
                                        .height(85.dp)
                                        .padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
                                        .clickable {
                                            navigateToCategory(item._id)
                                        },
                                    shape = RoundedCornerShape(5.dp),
                                    elevation = CardDefaults.cardElevation(5.dp)
                                ) {
                                    Column(
                                        Modifier.background(Color.LightGray)
                                    ) {
                                        AsyncImage (
                                            modifier = Modifier
                                                .align(CenterHorizontally)
                                                .width(130.dp)
                                                .height(65.dp)
                                                .weight(1f)
                                                .clip(RoundedCornerShape(5.dp)),
                                            model = item.image,
                                            contentScale = ContentScale.Crop,
                                            contentDescription = ""
                                        )

                                        Text(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(20.dp)
                                                .background(Color.White),
                                            textAlign = TextAlign.Center,
                                            text = item.name,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 12.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                        item { Spacer(modifier = Modifier.width(16.dp)) }

                    }
                }
            }

            item {

                if (uiRecommendState.loading) {
                    Column(
                        modifier = Modifier,
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(BottomCenter),
                            text = "Recommendations",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            color = Color.Companion.Black
                        )

                        Text(
                            text = "View all",
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .wrapContentSize()
                                .align(BottomEnd)
                                .clickable {

                                },
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = colorResource(id = R.color.red_tint)
                        )
                    }

                    LazyRow(
                        modifier = Modifier
                            .padding(
                                vertical = 12.dp
                            )
                    ) {

                        item { Spacer(modifier = Modifier.width(8.dp)) }

                        itemsIndexed(uiRecommendState.recommendedItems) { index, item ->
                            Card(
                                modifier = Modifier
                                    .width(180.dp)
                                    .wrapContentHeight()
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                                shape = RoundedCornerShape(5.dp),
                                elevation = CardDefaults.cardElevation(5.dp)
                            ) {
                                Column {

                                    Box(
                                        modifier = Modifier
                                            .width(180.dp)
                                            .height(120.dp)
                                            .background(Color.LightGray)
                                            .clip(shape = RoundedCornerShape(5.dp))
                                    ) {
                                        Image(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(top = 12.dp, start = 8.dp, end = 8.dp),
                                            painter = painterResource(id = R.drawable.nail_paint),
                                            contentDescription = "banner"
                                        )

                                        Text(
                                            text = "BESTSELLER",
                                            color = Color.Black,
                                            modifier = Modifier.padding(8.dp),
                                            fontSize = 10.sp
                                        )

                                        Card(
                                            modifier = Modifier
                                                .padding(8.dp)
                                                .align(TopEnd)
                                                .height(18.dp),
                                            shape = RoundedCornerShape(20.dp)
                                        ) {

                                            Row(
                                                modifier = Modifier
                                                    .background(Color.White)
                                                    .wrapContentHeight()
                                                    .padding(3.dp)
                                            ) {

                                                Image(
                                                    painter = painterResource(id = R.drawable.review_rating_yellow_star),
                                                    contentDescription = null,
                                                    modifier = Modifier
                                                        .size(12.dp)
                                                        .padding(start = 3.dp)
                                                )

                                                Text (
                                                    text = item.rating,
                                                    fontSize = 10.sp,
                                                    modifier = Modifier.padding(end = 3.dp)
                                                )

                                            }
                                        }
                                    }


                                    Column(
                                        Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(
                                            text = item.title,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black,
                                            fontSize = 14.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )

                                        Text(
                                            text = item.details,
                                            color = Color.Black,
                                            fontSize = 12.sp,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )

                                        Row {
                                            Box {
                                                Text(
                                                    modifier = Modifier.padding(horizontal = 5.dp),
                                                    text = "$${item.originalPrice}",
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color.Black,
                                                    fontSize = 14.sp,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )

                                                Image(
                                                    modifier = Modifier.align(Center),
                                                    painter = painterResource(id = R.drawable.ic_line),
                                                    contentDescription = null
                                                )
                                            }

                                            Text(
                                                text = "$${item.price}",
                                                fontWeight = FontWeight.Bold,
                                                color = colorResource(id = R.color.dark_pink),
                                                fontSize = 14.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }

                                        Row {
                                            Button(
                                                modifier = Modifier.align(CenterVertically),
                                                shape = RoundedCornerShape(4.dp),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = colorResource(
                                                        id = R.color.dark_pink
                                                    )
                                                ),
                                                onClick = { }
                                            ) {
                                                Text(
                                                    text = "Add",
                                                    color = Color.White,
                                                    fontSize = 14.sp,
                                                    textAlign = TextAlign.Center
                                                )
                                            }

                                            OutlinedIconButton(
                                                border = BorderStroke(
                                                    1.dp,
                                                    colorResource(id = R.color.dark_pink)
                                                ),
                                                shape = RoundedCornerShape(4.dp),
                                                modifier = Modifier
                                                    .align(CenterVertically)
                                                    .size(40.dp)
                                                    .padding(horizontal = 12.dp)
                                                    .weight(1f),
                                                onClick = { /*TODO*/ }) {
                                                Image(
                                                    if (item.isFav) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder,
                                                    contentDescription = "fav",
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item { Spacer(modifier = Modifier.width(8.dp)) }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}