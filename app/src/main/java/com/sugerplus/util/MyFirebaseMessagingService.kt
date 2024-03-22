package com.sugerplus.util

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.sugerplus.R
import java.lang.ref.WeakReference
class MyFirebaseMessagingService : FirebaseMessagingService() {
    private val contextRef: WeakReference<Context> = WeakReference(this)
    /*
        override fun onNewToken(token: String) {
            getInstance(this).deviceToken = token
        }
    */
    override fun onMessageReceived(p0: RemoteMessage) {
        if (SharedPreferenceUtil.getInstance(this).language == "ar") {
            if (p0.data != null) {
                val title = p0.data["title_ar"]
                val body =p0.data["body_ar"]
                val type = p0.data["notificationType"]
                sendNotificationData(contextRef.get(), body, title)
            } else {
                sendNotificationData(contextRef.get(), "hello", resources.getString(R.string.app_name),)
            }
        } else {
            if (p0.notification != null) {
                val title = p0.notification?.title
                val body = p0.notification?.body
                val type = p0.data["notificationType"]
                sendNotificationData(contextRef.get(), body, title)
            } else {
                sendNotificationData(contextRef.get(), "hello", resources.getString(R.string.app_name))
            }
        }

    }
    @SuppressLint("SuspiciousIndentation")
    private fun sendNotificationData(
        context: Context?,
        body: String?,
        title: String?) {
        var intent: Intent? = null
        val channelId = context!!.getString(R.string.default_notification_channel_id)
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val notificationBuilder =
            NotificationCompat.Builder(context, channelId).setSmallIcon(R.mipmap.ic_launcher_foreground)
                .setContentTitle(title).setContentText(body).setAutoCancel(true)
                .setBadgeIconType(NotificationCompat.BADGE_ICON_SMALL)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setSound(null)
//                .setSound(
//                    Uri.parse("android.resource://"
//                        + context.getPackageName() + "/" + R.raw.silvido_mp3)
        //               )
        val notificationManager = context.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId, getString(R.string.app_name), NotificationManager.IMPORTANCE_HIGH)
            notificationManager.createNotificationChannel(channel)
        }
        notificationManager.notify(0, notificationBuilder.build())
    }
}