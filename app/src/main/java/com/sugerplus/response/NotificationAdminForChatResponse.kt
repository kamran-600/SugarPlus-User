package com.sugerplus.response

data class NotificationAdminForChatResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val _id: String?, // 65eeda9c19125bb5eddb8d1a
        val createdAt: String?, // 2024-03-11T10:19:08.611Z
        val is_read: Int?, // 0
        val notification: Notification?,
        val notificationType: Int?, // 0
        val read_array: List<Any?>?,
        val read_notification_by_admin: Int?, // 0
        val send_to_support: Int?, // 1
        val status: Int?, // 1
        val updatedAt: String?, // 2024-03-11T10:19:08.611Z
        val user_id: List<String?>?
    ) {
        data class Notification(
            val description: String?,
            val title: String? // Support Message.
        )
    }
}