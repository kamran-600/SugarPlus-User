package com.sugerplus.model

import com.sugerplus.response.shippingCompanyListResponse

/*{
    "delivery_address":"",
    "billing_address":"",
    "promocode_id":"",
    "wish_quote":{
        "from":"",
        "to":"",
        "message":""
    },
    "tax":"",
    "total_amount":"",
    "coupon_discount":"",
    "total_mrp":"",
    "discount_on_mrp":""
     "product_id":"",
    "varient_id":"",
    "size":"",
    "quantity":2
}*/
class PlaceOrderModel(
    val delivery_address:String,
    val billing_address:String,
    val promocode_id:String,
    val wish_quote:WishQuote,
    val tax:String,
    val total_amount:String,
    val coupon_discount:String,
    val total_mrp:String,
    val discount_on_mrp:String,
    val product_id:String,
    val varient_id:String,
    val size:String,
    val quantity:Int,
    val shipping_price:String,
    val shipping_company_data: shippingCompanyListResponse?

)