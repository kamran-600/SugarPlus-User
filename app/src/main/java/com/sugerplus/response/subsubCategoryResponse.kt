package com.sugerplus.response

data class subsubCategoryResponse(
    val message: String?, // Success
    val response: ArrayList<Response>
) {
    data class Response(
        val _id: String?, // 659f88ec8643d652e4f1e6df
        val image: String?, // https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2024/1/12/1705042780659_shoes%203.jpg
        val name: String? ,// formal
        val name_ar:String?,
        var isSelected:Boolean ?= false
    )
}