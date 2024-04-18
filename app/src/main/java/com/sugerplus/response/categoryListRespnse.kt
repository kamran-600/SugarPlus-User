package com.sugerplus.response

data class categoryListRespnse(
    val message: String?, // Success
    val response: ArrayList<Response>
) {
    data class Response(
        val _id: String?, // 6541e132f71517a634a16380
        val add_admin_id: String?, // 6538f5100354951166e9bd98
        val createdAt: String?, // 2023-11-01T05:25:06.794Z
        val edit_admin_id: String?, // 65cc8cff3e48a6668b5073b1
        val image: String?, // https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2023/11/1/1698817060207_download%20%282%29.jpeg
        val is_delete: Int?, // 0
        val name: String?, // T-Shirt For Man
        val name_ar: String?, // تي شيرت للرجل
        val status: Int?, // 0
        val updatedAt: String?, // 2024-03-04T13:21:43.072Z,
        var isSelected:Boolean ?= false
    )
}