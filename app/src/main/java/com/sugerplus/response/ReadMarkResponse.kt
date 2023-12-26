package com.sugerplus.response

data class ReadMarkResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val _id: String?, // 6584303a40a66c17b08c353c
        val createdAt: String?, // 2023-12-21T12:31:54.016Z
        val is_read: Int?, // 0
        val notification: Notification?,
        val read_array: List<String?>?,
        val status: Int?, // 0
        val updatedAt: String?, // 2023-12-26T12:56:57.299Z
        val user_id: List<String?>?
    ) {
        data class Notification(
            val description: String?, // test
            val title: String? // test
        )
    }
}