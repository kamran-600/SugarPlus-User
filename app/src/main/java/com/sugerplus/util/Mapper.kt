package com.sugerplus.util

import com.sugerplus.model.SubcategoryModel
import com.sugerplus.response.SubcategoriesDetails

fun SubcategoriesDetails.getModify(): SubcategoryModel {
    return SubcategoryModel(
        title = this.name ?: "Test Name"
    )
}

