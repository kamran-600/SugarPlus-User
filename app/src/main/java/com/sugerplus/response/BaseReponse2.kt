package com.sugerplus.response

data class BaseReponse2<T>(
    val message: String?,
    val response: T?
)