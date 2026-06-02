package com.ratanapps.consultoapp.data.service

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
import com.ratanapps.consultoapp.R
import com.ratanapps.consultoapp.ui.activity.HomeActivity
import com.ratanapps.consultoapp.utils.FCMConstant

class MyFirebaseMessagingService: FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        var notifMessage: String = "Consulto Notification"
        var notifRedirection: String? = null


        message.notification?.let {
            Log.d("CONSULTO_APP", "Message Notification Body: ${it.body}")
            notifMessage = it.body ?: ""
        }

        message.data?.let {
            Log.d("CONSULTO_APP", "Message Data: ${it.toString()}")
            if (it.contains("navigation")) {
                notifRedirection = it["navigation"]
            }
        }

        sendNotification(messageBody = notifMessage, redirection = notifRedirection)
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.e("CONSULTO_APP","New FCM Token Generated $token")
    }

    private fun sendNotification(messageBody: String, redirection: String? = null) {
        val requestCode = 0
        val intent = Intent(this, HomeActivity::class.java)
        if (redirection != null) {
            intent.putExtra(FCMConstant.FCM_NOTIFICATION_REDIRECTION_KEY, redirection)
        }
        intent.putExtra(FCMConstant.FCM_SOURCE_NAV_KEY,FCMConstant.FCM_SOURCE_NAV_VALUE)

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val pendingIntent = PendingIntent.getActivity(
            this,
            requestCode,
            intent,
            PendingIntent.FLAG_IMMUTABLE,
        )

        val channelId = getString(R.string.default_notification_channel_id)
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.profile_avatar)
            .setContentTitle("FCM Message")
            .setContentText(messageBody)
            .setAutoCancel(true)
            .setSound(defaultSoundUri)
            .setContentIntent(pendingIntent)

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Since android Oreo notification channel is needed.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Channel human readable title",
                NotificationManager.IMPORTANCE_DEFAULT,
            )
            notificationManager.createNotificationChannel(channel)
        }

        val notificationId = 0
        notificationManager.notify(notificationId, notificationBuilder.build())
    }

    companion object {

        private const val TAG = "MyFirebaseMsgService"
    }
}