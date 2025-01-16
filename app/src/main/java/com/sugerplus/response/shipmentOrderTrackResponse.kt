package com.sugerplus.response

import com.google.gson.annotations.SerializedName
import com.sugerplus.response.shipmentOrderTrackResponse.Response.StatusHistory

data class shipmentOrderTrackResponse
(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val delivered: Boolean?, // true
        val picked_up: Boolean?, // false
        val track_events: TrackEvents?,
        val tracking_id: Int?, // 1274879421
        val weight: Double?, // 4.574
        val trackingURL : String?,
        val statusHistory: List<StatusHistory>
        ) {

        data class StatusHistory(
            val date: String,
            val description: String,
            val status: String
        )

        data class TrackEvents(
            @SerializedName("JD014600009918363463")
            val data: ArrayList<JD014600009918363463>
        ) {
            data class JD014600009918363463(
                val is_delivered: Boolean?, // false
                val is_picked_up: Boolean?, // true
                val location: String?, // Tampa - East-United States Of America
                val status: String?, // Shipment picked up
                val time: String? // 2022-05-13T18:04:38
            )
        }
    }
}


/*(
    val message: String,
    val response: Response
){
    data class Response(
        val amount: Int,
        val amount_due: Int,
        val currency: String,
        val customer: Customer,
        val deliveryOptionId: Int,
        val id: Int,
        val items: List<Item>,
        val orderDate: String,
        val orderDocs: List<Any>,
        val orderId: String,
        val packageCount: Int,
        val packageWeight: Int,
        val payment_method: String,
        val pickupLocation: String,
        val status: String,
        val statusHistory: List<StatusHistory>,
        val success: Boolean
    ){
        data class Customer(
            val address: String,
            val city: String,
            val country: String,
            val district: String,
            val mobile: String,
            val name: String,
            val region: String
        )

        data class Item(
            val price: Int,
            val quantity: Int,
            val sku: String
        )

        data class StatusHistory(
            val date: String,
            val description: String,
            val status: String
        )
    }
}*/
