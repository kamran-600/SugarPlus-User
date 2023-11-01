package com.flupermegh.sugarplusapp.features.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import com.flupermegh.sugarplusapp.remote.usecase.FetchHomeRepositoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val loading: Boolean = false,
    val homePageResponse: HomePageResponse? = null
)

data class RecommendUiState(
    val loading: Boolean = false,
    val recommendedItems: List<RecommendItem> = listOf()
)

data class Banner(
    val url: String
)

data class RecommendItem(
    val title: String,
    val thumbImg: String,
    val price: String,
    val originalPrice: String,
    val details: String,
    val rating: String,
    val isFav: Boolean
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fetchHomeRepositoryUseCase: FetchHomeRepositoryUseCase
): ViewModel() {
    private val _uiHomeState = MutableStateFlow(HomeUiState(loading = true))
    val uiHomeState: StateFlow<HomeUiState> = _uiHomeState.asStateFlow()

    private val _uiRecommendUiState = MutableStateFlow(
        RecommendUiState(
            loading = true,
            recommendedItems = listOf()
        )
    )
    val uiRecommendState: StateFlow<RecommendUiState> = _uiRecommendUiState.asStateFlow()

    init {
        loadCategories()
        loadRecommends()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            val data = fetchHomeRepositoryUseCase.getHomePageData()
            data.let {
                _uiHomeState.update {
                    it.copy(
                        loading = false,
                        homePageResponse = data
                    )
                }
            }
        }
    }

    private fun loadRecommends() {
        viewModelScope.launch {
            val data = getRecommends()
            data.let {
                _uiRecommendUiState.update {
                    it.copy(
                        loading = false,
                        recommendedItems = data
                    )
                }
            }
        }
    }
    private fun getRecommends(): List<RecommendItem> {
        return listOf(
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",false),
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",false),
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",true),
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",false),
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",true),
            RecommendItem("Product Name","","30","40","Lorem ipsum","4.5",false),
        )
    }
}