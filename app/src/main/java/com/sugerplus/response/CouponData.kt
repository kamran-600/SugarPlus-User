package com.sugerplus.response

data class CouponData(
    val _id: String?,
    val name: String?,
    val promocode: String?,
    val category: String?,
    val sub_category: String?,
    val discount: Int?,
    val usage_limit: Int?,
    val status: Int?,
    val start_date: Long?,
    val end_date: Long?,
    )