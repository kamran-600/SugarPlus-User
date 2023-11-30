package com.sugerplus.response


data class PaymentDetails(
    val totalMrp: Int?,
    val discountOnMrp: Int?,
    val couponDiscount: Int?,
    val totalAmount: Int?,
    val tax: Int?,
)
