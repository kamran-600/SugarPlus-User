package com.sugerplus.response

data class ContactUsResponse(
    val message: String?, // Success..
    val response: Response?
) {
    data class Response(
        val _id: String?, // 65819b063969829c458b94b9
        val contact_us: ContactUs?
    ) {
        data class ContactUs(
            val address: String?, // MMRM+4XQ, King Fahd Rd, Al Olaya, Riyadh 30194, Saudi Arabia
            val address_ar:String?,
            val contact_number: String?, // 9090909090
            val email: String?, // admin@gmail.com
            val latitude: Double?, // 0
            val longitude: Double?, // 0
            val social_media_links: SocialMediaLinks?
        ) {
            data class SocialMediaLinks(
                val facebook: String?, // https://www.facebook.com/login/
                val insta: String?, // https://www.instagram.com/accounts/login/
                val twitter: String?, // https://twitter.com/i/flow/login
                val youtube: String? // https://www.youtube.com/watch?v=8Su--rJef5s
            )
        }
    }
}