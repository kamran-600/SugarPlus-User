package com.sugerplus.request

data class RequestPayment(
    var payment_method:String,
    var status:String,
    var order_id:String,
    var transaction_id:String,
    var order_type:String,
)
