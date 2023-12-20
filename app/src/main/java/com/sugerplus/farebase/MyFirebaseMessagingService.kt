package com.sugerplus.farebase

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.sugerplus.R
import com.sugerplus.util.SharedPreferenceUtil.Companion.getInstance
import java.lang.ref.WeakReference


class MyFirebaseMessagingService : FirebaseMessagingService() {
    private var notificationType: String? = ""
    private val contextRef: WeakReference<Context> = WeakReference(this)
    override fun onNewToken(token: String) {
        getInstance(this).deviceToken = token
    }

    override fun onMessageReceived(p0: RemoteMessage) {
        if (p0.notification != null) {
            val title = p0.notification?.title
            val body = p0.notification?.body
            val type = p0.data["notificationType"]
            val intent = Intent("custom-event-name")
            notificationType = p0.toIntent().extras?.get("gcm.notification.notification_type").toString()
            if (p0.toIntent().extras?.get("gcm.notification.type")=="6") {
                notificationType = p0.toIntent().extras?.get("gcm.notification.type").toString()
            }
            // if (!LocalBroadcastManager.getInstance(this).sendBroadcast(intent))
            sendNotificationData(contextRef.get(), body, title, type, p0)
            // LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
        } else {
            sendNotificationData(
                contextRef.get(),
                "hello",
                resources.getString(R.string.app_name),
                "0",
                null
            )
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun sendNotificationData(
        context: Context?,
        body: String?,
        title: String?,
        type: String?,
        p0Value: RemoteMessage?
    ) {
        var intent: Intent? = null
        // intent?.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val channelId = context!!.getString(R.string.default_notification_channel_id)
        // intent = Intent(context, NotificationActivity::class.java)
        val notificationType = intent?.getStringExtra("notificationType")
        Log.e("messageNotification", notificationType.toString())

        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notificationBuilder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setBadgeIconType(NotificationCompat.BADGE_ICON_SMALL)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSound(defaultSoundUri)
            .setContentIntent(pendingIntent)

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Since android Oreo notification channel is needed.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                getString(R.string.app_name),
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(channel)
        }
        notificationManager.notify(0, notificationBuilder.build())
    }
}