package com.sugerplus.response

data class changeLanguageResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val _id: String?, // 6582c56ed705bc3d949b35f4
        val access_token: String?, // eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6Im1vaGRAZ21haWwuY29tIiwiaWF0IjoxNzEwODQwNzQxfQ.4WvQBJJimOwrfjIPZiTXf4DOYgsjwKWADXiuksFUr1M
        val country_code: String?,
        val createdAt: String?, // 2023-12-20T10:43:58.321Z
        val device_token: String?, // fXL65XMXTaaeeJNUAVvP-b:APA91bGOt9L3luO4eISwOXyJ-PTO2fbVckS0UDGypwZR50MXfWrzjS8a0uL3Y4Vh952fWxhVo3VQT9RWpoUjio7F-Zo7f4aJtpZpW_q4R-l7eCSlJxf6Gzxh307iTf8YrKZxmDliiFUs
        val email: String?, // mohd@gmail.com
        val first_name: String?, // mohd
        val full_name: String?,
        val language: String?, // en
        val last_login: Long?, // 1703068365528
        val last_name: String?, // mohd
        val latitude: Double?, // 28.2233
        val location: Location?,
        val longitude: Double?, // 77.23243
        val mobile_number: Any?, // null
        val otp: Int?, // 0
        val password: String?, // $2b$10$L56ce7Yr6ILScvSmMDJMk.wwqvQgdQYRLmYi08BFc9QgD4C3dMXcS
        val profile_image: String?,
        val show_password: String?, // Mohd@321
        val social_id: String?,
        val social_type: Int?, // 0
        val status: Int?, // 0
        val updatedAt: String? // 2024-03-22T06:21:38.495Z
    ) {
        data class Location(
            val coordinates: List<Any?>?,
            val type: String? // Point
        )
    }
}