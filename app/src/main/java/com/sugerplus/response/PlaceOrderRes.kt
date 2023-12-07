package com.sugerplus.response

import com.sugerplus.model.WishQuote


/**{
"message": "Success..",
"response": {
"wish_quote": {
"from": "Ria Sharma",
"to": "John Sharma",
"message": "Wish You A Happy Birthday"
},
"promocode_detail": {
"name": "",
"promocode": "",
"discount": 0
},
"delivery_address_detail": {
"name": "Laxman Poddar12",
"mobile_number": 918085431665,
"address": "Ashok Nagar",
"locality": "C57 New Ashok Nagar",
"city": "East Delhi",
"state": "Delhi",
"address_type": 1
},
"billing_address_detail": {
"name": "Laxman Poddar12",
"mobile_number": 918085431665,
"address": "Ashok Nagar",
"locality": "C57 New Ashok Nagar",
"city": "East Delhi",
"state": "Delhi",
"address_type": 1
},
"user": "654df698b5ea8fd319442275",
"order_id": 1701783870414,
"expected_delivery_date": 1702215438414,
"payment_method": "",
"tax": 0,
"total_amount": 80,
"coupon_discount": 0,
"total_mrp": 100,
"discount_on_mrp": 20,
"promocode_id": null,
"delivery_address": "6568935e2773aa4e4b9034db",
"billing_address": "6568935e2773aa4e4b9034db",
"same_as_delivery_address": 1,
"order_details": [
"656f293e660f11b47ee6cb02"
],
"payment_id": null,
"status": 0,
"_id": "656f293e660f11b47ee6cb01",
"createdAt": "2023-12-05T13:44:30.419Z",
"updatedAt": "2023-12-05T13:44:30.419Z"
}
}
* */
data class PlaceOrderRes (
    val _id:String?,
    val wish_quote: WishQuote?,
    val promocode_detail: CouponData?,
    val delivery_address_detail: AddressData?,
    val billing_address_detail: AddressData?,
    val order_details: List<String>?,
    val user:String,
    val order_id:Long?,
    val expected_delivery_date:Long?,
    val payment_method:String?,
    val promocode_id:String?,
    val tax:Int?,
    val total_amount:String?,
    val coupon_discount:String?,
    val total_mrp:Int?,
    val discount_on_mrp:String?,
    val same_as_delivery_address:Int?,
    val delivery_address:String?,
    val billing_address:String?,
    val payment_id:String?,
    val status:Int?,
)
