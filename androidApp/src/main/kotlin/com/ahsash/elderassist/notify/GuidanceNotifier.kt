package com.ahsash.elderassist.notify

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

/**
 * Plain ongoing notification shown while guidance is active, so it can never
 * run silently in the background. Not a true foreground service: avoids the
 * foregroundServiceType churn on newer Android for what only needs to be a
 * visible, dismiss-proof indicator.
 */
class GuidanceNotifier(private val context: Context) {

    private val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    init {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Guidance active",
                NotificationManager.IMPORTANCE_LOW,
            ).apply {
                description = "Shown while the app is pointing out steps on screen."
            }
            manager.createNotificationChannel(channel)
        }
    }

    /**
     * @param askSomeoneText if non-null, adds an "Ask someone" button that opens the share sheet
     * (SMS, WhatsApp, email... whatever the person already uses) with this text pre-filled.
     * Nothing is sent until the person picks an app and presses send there.
     */
    fun showActive(taskTitle: String, askSomeoneText: String? = null) {
        try {
            val builder = NotificationCompat.Builder(context, CHANNEL_ID)
                .setContentTitle("Guiding: $taskTitle")
                .setContentText(
                    if (askSomeoneText != null) "Stuck? Tap \"Ask someone\" to message a person you trust."
                    else "Guidance is active. Open the app to stop."
                )
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
            if (askSomeoneText != null) {
                val send = Intent(Intent.ACTION_SEND)
                    .setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT, askSomeoneText)
                val chooser = Intent.createChooser(send, "Ask someone for help")
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                val pending = PendingIntent.getActivity(
                    context, ASK_REQUEST_CODE, chooser,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
                )
                builder.addAction(android.R.drawable.ic_menu_send, "Ask someone", pending)
            }
            manager.notify(NOTIFICATION_ID, builder.build())
        } catch (t: Throwable) {
            // Notification permission may be missing (API 33+); guidance still works.
        }
    }

    fun cancel() {
        try {
            manager.cancel(NOTIFICATION_ID)
        } catch (t: Throwable) {
            // Nothing to do.
        }
    }

    companion object {
        private const val CHANNEL_ID = "guidance_active"
        private const val NOTIFICATION_ID = 1001
        private const val ASK_REQUEST_CODE = 2001
    }
}
