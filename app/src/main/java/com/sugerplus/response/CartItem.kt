package com.sugerplus.response

data class CartItem(
    val _id:String?,
    val product_id:String?,
    val user:String?,
    var varient_id:String?,
    var size:String?,
    val quantity:Int?=0,
)
