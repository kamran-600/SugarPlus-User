package com.sugerplus.response

data class MarkAllReadNotificationResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val acknowledged: Boolean?, // true
        val matchedCount: Int?, // 6
        val modifiedCount: Int?, // 6
        val upsertedCount: Int?, // 0
        val upsertedId: Any? // null
    )
}