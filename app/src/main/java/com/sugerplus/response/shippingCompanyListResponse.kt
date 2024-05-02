package com.sugerplus.response

import java.io.Serializable

data class shippingCompanyListResponse(
    val vendor_id: String?,
    val vendor_logo: String?,
    val vendor_name: String?,
    val service_type: String?,
    val service_name: String?,
    val total_charge: String?,
    val currency: String?,
    val delivery_date: String?,
    val total_weight: String?,
    val save_amount: String?,
    val vat_amount: String?,
    val is_upon_payment: Boolean?,
    val after_payment: String?,
    val reference: String?,
    val isSelected:Boolean?=false
) : Serializable
