package com.flupermegh.sugarplusapp.features.category

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.flupermegh.sugarplusapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryRoute(
    viewModel: CategoryViewModel = hiltViewModel(),
    categoryId: String?
) {

    val uiCategoryState by viewModel.uiCategoryState.collectAsStateWithLifecycle()
    var categoryClickedIndex by remember {
        mutableIntStateOf(0)
    }

    Column {
        var searchTerm by remember {
            mutableStateOf("")
        }
        Card(
            shape = RoundedCornerShape(25.dp),
            border = BorderStroke(1.dp, color = colorResource(id = R.color.dark_pink)),
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 7.dp)
        ) {
            Box {
                TextField(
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

        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            if (uiCategoryState.catLoading) {
                Box(
                    Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(bottom = 100.dp)
                        .background(colorResource(id = R.color.light_pink))
                ) {
                    CircularProgressIndicator(
                        Modifier
                            .size(40.dp)
                            .align(Center))
                }
            } else {
                LazyColumn(
                    Modifier
                        .weight(1f)
                        .background(colorResource(id = R.color.light_pink))
                ) {
                    val categoryData = uiCategoryState.categoryItems
                    if (categoryData != null) {
                        itemsIndexed(categoryData) { index, item ->
                            Column {
                                Row {
                                    Column(
                                        Modifier
                                            .width(130.dp)
                                            .height(90.dp)
                                            .padding(8.dp)
                                            .weight(1f)
                                            .clickable {
                                                categoryClickedIndex = index

                                                viewModel.newCategoryClicked(item._id)
                                            },
                                    ) {
                                        AsyncImage(
                                            modifier = Modifier
                                                .align(CenterHorizontally)
                                                .height(65.dp)
                                                .width(120.dp)
                                                .weight(1f)
                                                .clip(RoundedCornerShape(5.dp)),
                                            model = item.image,
                                            contentDescription = "category"
                                        )

                                        Text(
                                            modifier = Modifier
                                                .fillMaxWidth(),
                                            textAlign = TextAlign.Center,
                                            text = item.name,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 12.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if(!categoryId.isNullOrEmpty()) {
                                            LaunchedEffect(key1 = "") {
                                                if (categoryId == item._id) {
                                                    categoryClickedIndex = index

                                                    viewModel.newCategoryClicked(categoryId)
                                                }
                                            }
                                        }
                                    }

                                    //the red bar
                                    if (categoryClickedIndex == index) {
                                        Divider(
                                            Modifier
                                                .width(2.dp)
                                                .height(75.dp)
                                                .align(CenterVertically),
                                            color = colorResource(id = R.color.dark_pink)
                                        )
                                    }
                                }

                                Divider(
                                    modifier = Modifier
                                        .height(1.dp)
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp),
                                    color = colorResource(id = R.color.divider)
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }

            if (uiCategoryState.subCatLoading) {
                Box(
                    Modifier
                        .weight(3.3f)
                        .fillMaxHeight()
                        .padding(bottom = 100.dp)
                ) {
                    CircularProgressIndicator(
                        Modifier
                            .size(40.dp)
                            .align(Center))
                }
            } else {
                LazyVerticalGrid(
                    modifier = Modifier
                        .padding(16.dp)
                        .weight(3.3f),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    columns = GridCells.Fixed(3)
                ) {
                    val subCategoryData = uiCategoryState.subCategoryItems?.response
                    if (subCategoryData != null) {
                        itemsIndexed(subCategoryData) { index, item ->
                            Column() {
                                Card(
                                    modifier = Modifier
                                        .size(65.dp)
                                        .align(CenterHorizontally),
                                    shape = CircleShape,
                                    border = BorderStroke(
                                        1.dp,
                                        colorResource(id = R.color.dark_pink)
                                    )
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .align(CenterHorizontally)
                                            .background(colorResource(id = R.color.light_pink))
                                    ) {
                                        AsyncImage(
                                            modifier = Modifier
                                                .size(60.dp)
                                                .align(Center)
                                                .padding(4.dp),
                                            model = item.image,
                                            contentDescription = "sub category"
                                        )
                                    }
                                }

                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    textAlign = TextAlign.Center,
                                    text = item.name,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }
    }
}

