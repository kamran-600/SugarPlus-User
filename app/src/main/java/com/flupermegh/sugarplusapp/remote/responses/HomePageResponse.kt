package com.flupermegh.sugarplusapp.remote.responses

data class HomePageResponse(
    val message: String,
    val response: Response?
)

data class Response (
    val banner_list: List<Banner>,
    val category_list: List<Category>,
    val recommendations: List<Any>
)

data class Banner(
    val _id: String,
    val add_admin_id: String,
    val category: String,
    val createdAt: String,
    val edit_admin_id: String,
    val from: Long,
    val image: String,
    val is_delete: Int,
    val status: Int,
    val title: String,
    val to: Long,
    val updatedAt: String,
    val url: String
)

data class Category(
    val _id: String,
    val add_admin_id: String,
    val createdAt: String,
    val edit_admin_id: String,
    val image: String,
    val is_delete: Int,
    val name: String,
    val status: Int,
    val updatedAt: String
)