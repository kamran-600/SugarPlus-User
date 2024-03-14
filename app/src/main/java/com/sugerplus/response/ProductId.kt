package com.sugerplus.response

data class ProductId (
    val _id:String?,
    val category:String?,
    val sub_category:String?,
    val name:String?,
    val subtitle:String?,
    var mrp:Int?=0,
    var selling_price:Float?=0f,
    val discount:Int?=0,
    val description:String?,

)