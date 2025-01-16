package com.sugerplus.response

 class CityListResponse(
    val message: String?, // Success.
    val response: ArrayList<Name>
){
     data class Name(val name : String)
 }
