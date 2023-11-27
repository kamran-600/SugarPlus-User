package com.sugerplus.model

/*{"code":400,"message":"Bad Request","detailMessage":"HTTP 400 Bad Request","stackTrace":[]}*/
data class ErrorModel(
    val code:Int?,
    val message:String?,
    val detailMessage:String?,
    val stackTrace:List<Any>?
)