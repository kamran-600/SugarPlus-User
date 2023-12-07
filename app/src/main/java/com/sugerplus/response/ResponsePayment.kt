package com.sugerplus.response

data class ResponsePayment(
    val message: String?,
    val response: Response?
) {
    data class Response(
        val wish_quote: WishQuote?,
        val promocode_detail: PromocodeDetail?,
        val delivery_address_detail: DeliveryAddressDetail?,
        val billing_address_detail: BillingAddressDetail?,
        val _id: String?,
        val user: String?,
        val order_id: Long?,
        val expected_delivery_date: Long?,
        val payment_method: String?,
        val tax: Int?,
        val total_amount: String?,
        val coupon_discount: String?,
        val total_mrp: String?,
        val discount_on_mrp: String?,
        val promocode_id: Any?,
        val delivery_address: String?,
        val billing_address: String?,
        val same_as_delivery_address: Int?,
        val order_details: List<String?>?,
        val payment_id: String?,
        val status: Int?,
        val createdAt: String?,
        val updatedAt: String?
    ) {
        data class WishQuote(
            val from: String?,
            val to: String?,
            val message: String?
        )

        data class PromocodeDetail(
            val name: String?,
            val promocode: String?,
            val discount: Int?
        )

        data class DeliveryAddressDetail(
            val name: String?,
            val mobile_number: String?,
            val address: String?,
            val locality: String?,
            val city: String?,
            val state: String?,
            val address_type: Int?
        )

        data class BillingAddressDetail(
            val name: String?,
            val mobile_number: String?,
            val address: String?,
            val locality: String?,
            val city: String?,
            val state: String?,
            val address_type: Int?
        )
    }
}