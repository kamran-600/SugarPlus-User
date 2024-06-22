package com.sugerplus.response


import com.google.gson.annotations.SerializedName

data class DeleteAccountResponse(
    @SerializedName("message")
    val message: String?,
    @SerializedName("response")
    val response: Response?
) {
    data class Response(
        @SerializedName("access_token")
        val accessToken: String?,
        @SerializedName("country_code")
        val countryCode: String?,
        @SerializedName("createdAt")
        val createdAt: String?,
        @SerializedName("device_token")
        val deviceToken: String?,
        @SerializedName("email")
        val email: String?,
        @SerializedName("first_name")
        val firstName: String?,
        @SerializedName("full_name")
        val fullName: String?,
        @SerializedName("_id")
        val id: String?,
        @SerializedName("language")
        val language: String?,
        @SerializedName("last_login")
        val lastLogin: Long?,
        @SerializedName("last_name")
        val lastName: String?,
        @SerializedName("latitude")
        val latitude: Double?,
        @SerializedName("location")
        val location: Location?,
        @SerializedName("longitude")
        val longitude: Double?,
        @SerializedName("mobile_number")
        val mobileNumber: Any?,
        @SerializedName("otp")
        val otp: Int?,
        @SerializedName("password")
        val password: String?,
        @SerializedName("profile_image")
        val profileImage: String?,
        @SerializedName("show_password")
        val showPassword: String?,
        @SerializedName("social_id")
        val socialId: String?,
        @SerializedName("social_type")
        val socialType: Int?,
        @SerializedName("status")
        val status: Int?,
        @SerializedName("updatedAt")
        val updatedAt: String?
    ) {
        data class Location(
            @SerializedName("coordinates")
            val coordinates: List<Any?>?,
            @SerializedName("type")
            val type: String?
        )
    }
}