package com.sugerplus.response

data class checkout_urlResponse(
    val checkout_id: String?, // 0a17d40a-6180-4f4b-ba7c-498ae79e30dc
    val checkout_url: String?, // https://tamara.co/checkout/0a17d40a-6180-4f4b-ba7c-498ae79e30dc?locale=en_US
    val order_id: String?, // 0a17d40a-6180-4f4b-ba7c-498ae79e30dc
    val status: String? // new
)