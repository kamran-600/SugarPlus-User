package com.sugerplus.response

data class NotificationListResponse(
    val message: String?, // Success.
    val response: ArrayList<Response?>?
) {
    data class Response(
        val _id: String?, // 6584303a40a66c17b08c353c
        val createdAt: String?, // 2023-12-21T12:31:54.016Z
        var is_read: Int?, // 0
        val notification: Notification?,
        val status: Int?, // 0
        val updatedAt: String? // 2023-12-26T06:40:26.922Z
    ) {
        data class Notification(
            val description: String?, // test
            val title: String? // test
        )
    }
}