package com.sugerplus.response

data class CartRes(
    val cartData:List<CartData>?,
    val paymentDetails:PaymentDetails?,
    val primaryAddress:AddressData?,
    val shipping_company_list:ArrayList<shippingCompanyListResponse>
)
