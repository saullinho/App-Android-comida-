package com.example

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import android.util.Log

class MealAlarmReceiver : BroadcastReceiver() {
    companion object {
        const val CHANNEL_ID = "meal_reminders_channel"
        const val CHANNEL_NAME = "Lembretes de Refeição"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("MealAlarmReceiver", "onReceive triggered with action: $action")

        if (action == Intent.ACTION_BOOT_COMPLETED) {
            if (MealAlarmScheduler.areAlarmsEnabled(context)) {
                MealAlarmScheduler.scheduleAllAlarms(context)
                Log.d("MealAlarmReceiver", "Rescheduled alarms after boot")
            }
            return
        }

        if (action == "com.example.ACTION_MEAL_ALARM") {
            val mealTitle = intent.getStringExtra("meal_title") ?: "Refeição"
            val mealTime = intent.getStringExtra("meal_time") ?: ""

            showNotification(context, mealTitle, mealTime)

            // Reschedule to repeat tomorrow
            if (MealAlarmScheduler.areAlarmsEnabled(context)) {
                MealAlarmScheduler.scheduleAllAlarms(context)
            }
        }
    }

    private fun showNotification(context: Context, mealTitle: String, mealTime: String) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notificações para avisar o horário das refeições do seu plano alimentar."
                enableVibration(true)
            }
            notificationManager.createNotificationChannel(channel)
        }

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            999,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Refeição em 30 minutos! 🍽️")
            .setContentText("Está quase na hora do seu: $mealTitle ($mealTime). Prepare seu prato!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        val notificationId = mealTitle.hashCode()
        notificationManager.notify(notificationId, notification)
        Log.d("MealAlarmReceiver", "Notification shown for $mealTitle")
    }
}
