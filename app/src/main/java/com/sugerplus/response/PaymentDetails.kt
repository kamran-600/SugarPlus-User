package com.sugerplus.response


data class PaymentDetails(
    val totalMrp: Int?,
    val discountOnMrp: Float?,
    val couponDiscount: Int?,
    val totalAmount: Float?,
    val tax: Int?,
)
