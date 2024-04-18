package com.sugerplus.response

data class TamaraPaymentResponse(
    val message: String?, // Success..
    val response: Response?
) {
    data class Response(
        val _id: String?, // 661e133b63c6af1b5f8e0a54
        val billing_address: String?, // 658d7ca7df0ec798151aa6a3
        val billing_address_detail: BillingAddressDetail?,
        val cancle_reason: String?,
        val coupon_discount: String?, // 0
        val createdAt: String?, // 2024-04-16T05:57:15.981Z
        val delivery_address: String?, // 658d7ca7df0ec798151aa6a3
        val delivery_address_detail: DeliveryAddressDetail?,
        val discount_on_mrp: Double?, // 22.5
        val expected_delivery_date: Long?, // 1713678603974
        val invoice_url: String?,
        val manage_dates: ManageDates?,
        val order_buy_not_cart: String?, // 1
        val order_details: List<String?>?,
        val order_id: Long?, // 1713247035974
        val payment_id: String?, // 661e139063c6af1b5f8e0a63
        val payment_method: String?, // tamara
        val promocode_detail: PromocodeDetail?,
        val promocode_id: Any?, // null
        val same_as_delivery_address: Int?, // 1
        val shipment_id: Int?, // 0
        val shipping_company_data: ShippingCompanyData?,
        val shipping_price: String?, // 63
        val status: Int?, // 1
        val tax: Int?, // 0
        val total_amount: String?, // 490
        val total_mrp: String?, // 450
        val tracking_id: Int?, // null
        val updatedAt: String?, // 2024-04-16T05:58:40.505Z
        val user: String?, // 6582c56ed705bc3d949b35f4
        val wish_quote: WishQuote?
    ) {
        data class BillingAddressDetail(
            val address: String?, // zdzrrz
            val address_type: Int?, // 0
            val city: String?, // xrzrxr
            val locality: String?, // xrxttx
            val mobile_number: String?, // 89868686
            val name: String?, // hcchch
            val pincode: Int?, // 0
            val state: String? // ycycyc
        )

        data class DeliveryAddressDetail(
            val address: String?, // zdzrrz
            val address_type: Int?, // 0
            val city: String?, // xrzrxr
            val locality: String?, // xrxttx
            val mobile_number: String?, // 89868686
            val name: String?, // hcchch
            val pincode: Int?, // 0
            val state: String? // ycycyc
        )

        data class ManageDates(
            val accept_by_admin: Int?, // 0
            val cancle_delivered_rejected_date: Int?, // 0
            val packed_date: Int?, // 0
            val ready_for_shipment_date: Int?, // 0
            val shipped_date: Int? // 0
        )

        data class PromocodeDetail(
            val discount: String?, // 0
            val name: String?,
            val promocode: String?
        )

        data class ShippingCompanyData(
            val after_payment: String?, // 0
            val currency: String?, // SAR
            val delivery_date: String?, // 2024-04-23
            val is_upon_payment: Boolean?, // false
            val reference: String?, // e46b14e5-075c-4f60-b4e7-3380471973ad
            val save_amount: String?, // 0
            val service_name: String?, // Standard
            val service_type: String?, // iMile
            val total_charge: String?, // 63
            val total_weight: String?, // 1
            val vat_amount: String?, // 9.45
            val vendor_id: String?, // 9
            val vendor_logo: String?, // https://stage-api.boox.sa/storage/
            val vendor_name: String? // iMile
        )

        data class WishQuote(
            val from: String?,
            val message: String?,
            val to: String?
        )
    }
}