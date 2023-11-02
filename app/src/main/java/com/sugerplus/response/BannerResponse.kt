package com.sugerplus.response

data class BannerResponse(
    val message: String?,
    val response: ArrayList<Response>
) {
    data class Response(
        val _id: String?,
        val add_admin_id: String?,
        val category: String?,
        val createdAt: String?,
        val edit_admin_id: String?,
        val from: Long?,
        val image: String?,
        val is_delete: Int?,
        val status: Int?,
        val title: String?,
        val to: Long?,
        val updatedAt: String?,
        val url: String?
    )
}