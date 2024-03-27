package com.sugerplus.request

import co.tamara.sdk.model.response.CheckoutSession
import com.myfatoorah.sdk.entity.paymentstatus.MFGetPaymentStatusResponse

data class RequestPayment(
    var payment_method: String,
    var status: String,
    var order_id: String,
    var transaction_id: String,
    var order_type: String,
    var payment_gateway: Int,
    var payment_gateway_response_my_fatoorah: MFGetPaymentStatusResponse?,
    var payment_gateway_response_tamara: CheckoutSession?
)

data class subSubCategoryRequest(
    var category_id: String?,
    var sub_category_id: String?
)

data class tamaraPaymentGatewayRequest(
    var order_id: String?
)
