package com.sugerplus.response

data class ChangePasswordResponse(
    val message: String?, // Success
    val response: Response?
) {
    data class Response(
        val _id: String?, // 6582c56ed705bc3d949b35f4
        val access_token: String?, // eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6Im1vaGRAZ21haWwuY29tIiwiaWF0IjoxNzAzMDcwMzY4fQ.NFSwxlWqRhfzwDTwDDazKt98aYMiNrI_KpbmVAohtC8
        val country_code: String?,
        val createdAt: String?, // 2023-12-20T10:43:58.321Z
        val device_token: String?, // fAIj31j8SpGF2-b2nGhC4R:APA91bFGfFddlCCt-_EFCvtvG0zIBr-jniyowMsGNjRfAImYRiDG_iOO0iC0F-IL4YWn-xKXjYpSFyndfRpPFI6xMFdpB0CWxjbC_rLileR8RJDX3_rTwZgc079wB_vZHVYu3Pg6NAL3
        val email: String?, // mohd@gmail.com
        val first_name: String?, // mohd
        val full_name: String?,
        val last_login: Long?, // 1703068365528
        val last_name: String?, // mohd
        val latitude: Double?, // 28.2233
        val location: Location?,
        val longitude: Double?, // 77.23243
        val mobile_number: Any?, // null
        val otp: Int?, // 0
        val password: String?, // $2b$10$nrnn9iav.gc0O798ZmnCXeoTdy3BaTpCZzhn5Z1CWPG0axpaTTBY.
        val profile_image: String?,
        val show_password: String?, // Mohd@321
        val social_id: String?,
        val social_type: Int?, // 0
        val status: Int?, // 0
        val updatedAt: String? // 2023-12-20T11:12:25.711Z
    ) {
        data class Location(
            val coordinates: List<Any?>?,
            val type: String? // Point
        )
    }
}