package com.sugerplus.response

data class CartData(
    val _id: String?,
    val user: String?,
    val size: String?,
    var quantity: Int?,
    val product_id: ProductId?,
    val varient_id: VarientId?,
)
