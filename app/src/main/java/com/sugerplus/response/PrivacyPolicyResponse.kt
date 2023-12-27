package com.sugerplus.response

data class ResponsePrivacy(
    val message: String?, // Success..
    val response: Response?
) {
    data class Response(
        val _id: String?, // 65819b063969829c458b94b9
        val privacy_policy: String? ,// <h1>This is Privacy Policy..</h1>
        val terms_and_condition:String?="",
        val legal:String?="",
        val help:String?="",
        val about_us:String?=""

    )
}
