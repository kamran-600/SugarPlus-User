package com.sugerplus.response

data class CommonRes<T>(
    val message: String?,
    val     response: ArrayList<T>?
)
