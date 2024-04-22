package com.sugerplus.response

data class stateListResponse(
    val message: String?, // Success.
    val response: ArrayList<Response>
) {
    data class Response(
        val countryCode: String?, // SA
        val isoCode: String?, // 14
        val latitude: String?, // 19.09690620
        val longitude: String?, // 42.86378750
        val name: String? // 'Asir
    )
}