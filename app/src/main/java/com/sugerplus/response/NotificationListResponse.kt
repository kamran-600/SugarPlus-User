package com.sugerplus.response

data class NotificationListResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val is_read_count: Int?, // 0
        val is_unread_count:Int?,
        val notification_list: ArrayList<Notification>?
    ) {
        data class Notification(
            val _id: String?, // 658e95c9465a60637a0e8647
            val createdAt: String?, // 2023-12-29T09:47:53.820Z
            var is_read: Int?, // 0
            val notification: Notification?,
            val status: Int?, // 0
            val updatedAt: String? // 2023-12-29T09:47:53.820Z
        ) {
            data class Notification(
                val description: String?, // sound
                val title: String? // Push notification
            )
        }
    }
}