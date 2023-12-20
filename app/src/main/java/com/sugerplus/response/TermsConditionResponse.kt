package com.sugerplus.response

data class TermsConditionResponse(
    val message: String?, // Success..
    val response: Response?
) {
    data class Response(
        val _id: String?, // 65819b063969829c458b94b9
        val terms_and_condition: String?
    )
}