package com.sugerplus.response

import java.io.Serializable

data class AddressData (
    val _id:String?,
    val user:String?,
    val name:String?,
    val mobile_number:String?,
    val address:String?,
    val locality:String?,
    val pincode:String?,
    val city:String?,
    val state:String?,
    var is_primary:Int?,
    val address_type:Int?,
):Serializable