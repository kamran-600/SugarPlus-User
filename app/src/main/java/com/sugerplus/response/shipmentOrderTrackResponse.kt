package com.sugerplus.response

import com.google.gson.annotations.SerializedName

data class shipmentOrderTrackResponse(
    val message: String?, // Success.
    val response: Response?
) {
    data class Response(
        val delivered: Boolean?, // true
        val picked_up: Boolean?, // false
        val track_events: TrackEvents?,
        val tracking_id: Int?, // 1274879421
        val weight: Double? // 4.57
    ) {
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