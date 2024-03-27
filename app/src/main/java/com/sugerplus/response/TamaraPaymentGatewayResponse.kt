package com.sugerplus.response

data class TamaraPaymentGatewayResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val checkout_id: String?, // a08800ad-e115-40b3-9a1c-d145ae108021
        val checkout_url: String?, // https://checkout-sandbox.tamara.co/checkout/a08800ad-e115-40b3-9a1c-d145ae108021?locale=ar_SA&orderId=978289ee-cd6b-4ab9-8da7-b1a7ff87d3e6&pay_the_difference_disclaimer=blue2&pay_in_full_value=value_secure&payment_fee_popup=simple
        val order_id: String?, // 978289ee-cd6b-4ab9-8da7-b1a7ff87d3e6
        val status: String? // new
    )
}