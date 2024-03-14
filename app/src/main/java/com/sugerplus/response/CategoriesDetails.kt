package com.sugerplus.response

import java.io.Serializable

data class CategoriesDetails(
    val _id: String?,
    val add_admin_id: String?,
    val createdAt: String?,
    val edit_admin_id: String?,
    val image: String?,
    val is_delete: Int?,
    val name: String?,
    val name_ar:String?,
    val status: Int?,
    var selected: Boolean?=false,
    val updatedAt: String?
):Serializable