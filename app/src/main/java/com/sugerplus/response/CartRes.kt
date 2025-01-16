package com.sugerplus.response

data class CartRes(
    val cartData:List<CartData>?,
    val paymentDetails:PaymentDetails?,
    val primaryAddress:AddressData?,
    val shipping_company_list:ArrayList<shippingCompanyListResponsedata>
){
    data class shippingCompanyListResponsedata(
    val avgDeliveryTime: String,
    val cardOnDeliveryPercentage: String,
    val codCharge: Int,
    val currency: String,
    val deliveryCompanyName: String,
    val deliveryOptionId: Int,
    val deliveryOptionName: String,
    val extraWeightPerKg: Int,
    val logo: String,
    val maxCODValue: Int,
    val maxFreeWeight: Int,
    val maxOrderValue: Int,
    val pickupDropoff: String,
    val price: Int,
    val returnFee: Int,
    val serviceType: String,
    val trackingType: String
)
}
