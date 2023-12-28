package com.sugerplus.request

import com.google.gson.annotations.SerializedName

data class SupportChat(
    var msgList: Map<String, Chats> = emptyMap(),
)
{

}
data class Chats(
    var chat_id:String="",
    var message:String="",
    var read:Boolean=false,
    var receiverImage:String="",
    var receiverName:String="",
    var receiverid:String="",
    var senderImage:String="",
    var userName:String="",
    var senderName:String="",
    var senderid:String="",
    @SerializedName("timestamp")
    var timestamp:Any?=null,
    var uid:String=""
)