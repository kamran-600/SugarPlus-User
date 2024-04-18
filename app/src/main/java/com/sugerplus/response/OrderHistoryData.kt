package com.sugerplus.response

import android.os.Parcel
import android.os.Parcelable
import com.sugerplus.model.WishQuote

data class OrderHistoryData(
    val _id: String?,
    val wish_quote: WishQuote?,
    val promocode_detail: ProductDetails?,
    val delivery_address_detail: AddressData?,
    val billing_address_detail: AddressData?,
    val manage_dates: ManageDates?,
    val user: String?,
    val order_id: Long?,
    val expected_delivery_date: Long?,
    val payment_method: String?,
    val tax: Double?,
    val total_amount: Double?,
    val coupon_discount: Double?,
    val total_mrp: Double?,
    val discount_on_mrp: Double?,
    val promocode_id: String?,
    val delivery_address: String?,
    val billing_address: String?,
    val same_as_delivery_address: Int?,
    val order_details: List<OrderDetails>?,
    val payment_id: String?,
    val cancle_reason: String?,
    val status: Int?,
    val createdAt:String,
    val shipping_price:String?,
    val shipping_company_data:shippingCompanyListResponse?

)
