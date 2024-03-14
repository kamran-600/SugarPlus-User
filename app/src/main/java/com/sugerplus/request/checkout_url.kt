package com.sugerplus.request

data class checkout_url(
    val additional_data: AdditionalData?,
    val billing_address: String?,
    val consumer: Consumer?,
    val country_code: String?, // SA
    val description: String?, // string
    val discount: String?,
    val expires_in_minutes: Int?, // 0
    val instalments: Any?, // null
    val is_mobile: Boolean?, // false
    val items: List<Item?>?,
    val locale: String?, // en_US
    val merchant_url: MerchantUrl?,
    val order_number: String?, // A123456
    val order_reference_id: String?, // 123456
    val payment_type: String?, // PAY_BY_INSTALMENTS
    val platform: String?, // Magento
    val risk_assessment: RiskAssessment?,
    val shipping_address: String?,
    val shipping_amount: String?,
    val tax_amount: TaxAmount?,
    val total_amount: String?
) {
    data class AdditionalData(
        val delivery_method: String?, // home delivery
        val pickup_store: String?, // Store A
        val store_code: String?, // Store code A
        val vendor_info: List<VendorInfo?>?
    ) {
        data class VendorInfo(
            val merchant_settlement_amount: Int?, // 0
            val vendor_amount: Int?, // 0
            val vendor_reference_code: String? // string
        )
    }

    data class BillingAddress(
        val city: String?, // Riyadh
        val country_code: String?, // SA
        val first_name: String?, // Mona
        val last_name: String?, // Lisa
        val line1: String?, // 3764 Al Urubah Rd
        val line2: String?, // string
        val phone_number: String?, // 502223333
        val postal_code: String?, // 12345
        val region: String? // As Sulimaniyah
    )

    data class Consumer(
        val email: String?, // user@example.com
        val first_name: String?, // Mona
        val last_name: String?, // Lisa
        val phone_number: String? // 502223333
    )

    data class Discount(
        val amount: Amount?,
        val name: String? // Christmas 2020
    ) {
        data class Amount(
            val amount: String?, // 100.00
            val currency: String? // SAR
        )
    }

    data class Item(
        val discount_amount: DiscountAmount?,
        val image_url: String?, // https://www.example.com/product.jpg
        val item_url: String?, // https://www.example.com/product.html
        val name: String?, // Lego City 8601
        val quantity: Int?, // 1
        val reference_id: String?, // 123456
        val sku: String?, // SA-12436
        val tax_amount: TaxAmount?,
        val total_amount: TotalAmount?,
        val type: String?, // Digital
        val unit_price: UnitPrice?
    ) {
        data class DiscountAmount(
            val amount: String?, // 100.00
            val currency: String? // SAR
        )

        data class TaxAmount(
            val amount: String?, // 100.00
            val currency: String? // SAR
        )

        data class TotalAmount(
            val amount: String?, // 100.00
            val currency: String? // SAR
        )

        data class UnitPrice(
            val amount: String?, // 100.00
            val currency: String? // SAR
        )
    }

    data class MerchantUrl(
        val cancel: String?, // https://example.com/checkout/cancel
        val failure: String?, // https://example.com/checkout/failure
        val notification: String?, // https://example.com/payments/tamarapay
        val success: String? // https://example.com/checkout/success
    )

    data class RiskAssessment(
        val account_creation_date: String?, // 31-01-2019
        val customer_age: Int?, // 22
        val customer_dob: String?, // 31-01-2000
        val customer_gender: String?, // Male
        val customer_nationality: String?, // SA
        val date_of_first_transaction: String?, // 31-01-2019
        val has_delivered_order: Boolean?, // true
        val is_COD_customer: Boolean?, // true
        val is_card_on_file: Boolean?, // true
        val is_existing_customer: Boolean?, // true
        val is_fraudulent_customer: Boolean?, // true
        val is_guest_user: Boolean?, // true
        val is_phone_verified: Boolean?, // true
        val is_premium_customer: Boolean?, // true
        val last_order_amount: Double?, // 301.5
        val last_order_date: String?, // 31-01-2021
        val order_amount_last3months: Double?, // 301.5
        val order_count_last3months: Int?, // 2
        val platform_account_creation_date: String?, // string
        val reward_program_enrolled: Boolean?, // true
        val reward_program_points: Int?, // 300
        val total_ltv: Double?, // 501.5
        val total_order_count: Int? // 12
    )

    data class ShippingAddress(
        val city: String?, // Riyadh
        val country_code: String?, // SA
        val first_name: String?, // Mona
        val last_name: String?, // Lisa
        val line1: String?, // 3764 Al Urubah Rd
        val line2: String?, // string
        val phone_number: String?, // 502223333
        val postal_code: String?, // 12345
        val region: String? // As Sulimaniyah
    )

    data class ShippingAmount(
        val amount: String?, // 100.00
        val currency: String? // SAR
    )

    data class TaxAmount(
        val amount: String?, // 100.00
        val currency: String? // SAR
    )

    data class TotalAmount(
        val amount: Double?, // 100.55
        val currency: String? // SAR
    )
}