package com.sugerplus.response

data class CartRes(
    val cartData:List<CartData>?,
    val paymentDetails:PaymentDetails?,
    val primaryAddress:AddressData?
)
