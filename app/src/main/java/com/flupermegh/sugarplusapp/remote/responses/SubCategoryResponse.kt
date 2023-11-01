package com.flupermegh.sugarplusapp.remote.responses

data class SubCategoryResponse(
    val message: String,
    val response: List<ResponseSub>?
)

data class ResponseSub(
    val _id: String,
    val add_admin_id: String,
    val category: String,
    val createdAt: String,
    val edit_admin_id: Any,
    val image: String,
    val is_delete: Int,
    val name: String,
    val status: Int,
    val updatedAt: String
)
