package com.sugerplus.response

import java.io.Serializable

data class SubcategoriesDetails(
    val _id: String?,
    val add_admin_id: String?,
    val category: String?,
    val createdAt: String?,
    val edit_admin_id: Any?,
    val image: String?,
    val is_delete: Int?,
    val name: String?,
    val name_ar:String?,
    val status: Int?,
    val updatedAt: String?,
    var isSelected:Boolean ?= false
) : Serializable