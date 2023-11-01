package com.flupermegh.sugarplusapp.features.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flupermegh.sugarplusapp.remote.responses.Category
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import com.flupermegh.sugarplusapp.remote.responses.SubCategoryResponse
import com.flupermegh.sugarplusapp.remote.usecase.FetchHomeRepositoryUseCase
import com.flupermegh.sugarplusapp.remote.usecase.FetchSubCategoryUseCase
import com.google.gson.JsonObject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CategoryUiState(
    val catLoading: Boolean = false,
    val subCatLoading: Boolean = false,
    val categoryItems: List<Category>?,
    val subCategoryItems: SubCategoryResponse?
)

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val fetchSubCategoryUseCase: FetchSubCategoryUseCase,
    private val fetchHomeDataUseCase: FetchHomeRepositoryUseCase
): ViewModel() {
    private val _uiCategoryState = MutableStateFlow(
            CategoryUiState(catLoading = true, subCatLoading = true,
            null, null))
    val uiCategoryState: StateFlow<CategoryUiState> = _uiCategoryState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            fetchHomeDataUseCase.getHomePageData().let { homePageData ->
                if (homePageData.response != null) {
                    _uiCategoryState.update {
                        it.copy(
                            catLoading = false,
                            subCatLoading = true,
                            categoryItems = homePageData.response.category_list
                        )
                    }
                    val id = homePageData.response.category_list[0]._id
                    newCategoryClicked(id)
                }
            }
        }
    }

    fun newCategoryClicked(id: String) {
        _uiCategoryState.update { state: CategoryUiState ->
            state.copy(
                subCatLoading = true
            )
        }

        val body = JsonObject().apply {
            addProperty("category_id", id)
        }

        viewModelScope.launch {
            val subCategoryData = fetchSubCategoryUseCase.getSubCategoryData(body)

            _uiCategoryState.update { state: CategoryUiState ->
                state.copy(
                    subCatLoading = false,
                    subCategoryItems = subCategoryData
                )
            }
        }
    }

}