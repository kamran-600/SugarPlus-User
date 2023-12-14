package com.sugerplus.response

data class ManageDates(
    val cancle_delivered_rejected_date: Long?,
    val accept_by_admin: Long?,
    val packed_date: Long?,
    val shipped_date: Long?
)
