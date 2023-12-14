package com.sugerplus.response

import java.time.chrono.HijrahDate


data class OrderDetails(
    val _id: String?,
    val user: String?,
    val order: String?,
    val product_id: String?,
    val varient_id: String?,
    val name: String?,
    val subtitle: String?,
    val specification: List<Specification>?,
    val mrp: Double?,
    val selling_price: Double?,
    val discount: Int?,
    val description: String?,
    val title_image: String?,
    val color: String?,
    val shade: String?,
    val image: String?,
    val images: List<String>?,
    val size: String?,
    val quantity: Int?,
    var rating_id: String?,
    val delivery_date:Long?
    )
