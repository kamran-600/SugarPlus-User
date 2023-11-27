package com.sugerplus.response

data class BaseReponse2<T>(
    val message: String?,
    var response: T? =null
)