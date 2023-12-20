package com.sugerplus.response


import com.google.gson.annotations.SerializedName

data class FaqResponse(
    @SerializedName("message")
    val message: String,
    @SerializedName("response")
    val response: ArrayList<Response>
) {
    data class Response(
        @SerializedName("answer")
        val answer: String,
        @SerializedName("createdAt")
        val createdAt: String,
        @SerializedName("_id")
        val id: String,
        @SerializedName("question")
        val question: String,
        @SerializedName("updatedAt")
        val updatedAt: String
    )
}