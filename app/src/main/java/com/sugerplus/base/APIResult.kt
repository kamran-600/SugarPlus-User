package com.sugerplus.base

sealed class APIResult<out T> {
    object Loading : APIResult<Nothing>()
    data class Success<out T>(val value: T) : APIResult<T>()
    data class Failure(val throwable: Throwable) : APIResult<Nothing>()
    object Terminate: APIResult<Nothing>()

}
