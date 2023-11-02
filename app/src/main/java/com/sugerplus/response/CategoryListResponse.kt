package com.sugerplus.response

data class CategoryListResponse(
    val message: String?,
    val response: ArrayList<Response>
) {
    data class Response(
        val _id: String?,
        val add_admin_id: String?,
        val createdAt: String?,
        val edit_admin_id: String?,
        val image: String?,
        val is_delete: Int?,
        val name: String?,
        val status: Int?,
        var selected: Boolean?=false,
        val updatedAt: String?
    )
}