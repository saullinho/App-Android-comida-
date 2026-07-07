package com.example

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import com.example.data.DietPlanData
import java.util.Calendar

object MealAlarmScheduler {
    private const val PREFS_NAME = "meal_alarms_prefs"
    private const val KEY_ALARMS_ENABLED = "alarms_enabled"

    fun areAlarmsEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_ALARMS_ENABLED, false)
    }

    fun setAlarmsEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ALARMS_ENABLED, enabled).apply()
        if (enabled) {
            scheduleAllAlarms(context)
        } else {
            cancelAllAlarms(context)
        }
    }

    fun scheduleAllAlarms(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        
        DietPlanData.meals.forEachIndexed { index, meal ->
            val time = parseMealTime(meal.time) ?: return@forEachIndexed
            val calendar = Calendar.getInstance().apply {
                timeInMillis = System.currentTimeMillis()
                set(Calendar.HOUR_OF_DAY, time.first)
                set(Calendar.MINUTE, time.second)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                
                // Subtract 30 minutes to notify 30 minutes before
                add(Calendar.MINUTE, -30)
                
                // If the time has already passed today, schedule for tomorrow
                if (timeInMillis <= System.currentTimeMillis()) {
                    add(Calendar.DAY_OF_YEAR, 1)
                }
            }

            val intent = Intent(context, MealAlarmReceiver::class.java).apply {
                action = "com.example.ACTION_MEAL_ALARM"
                putExtra("meal_id", meal.id)
                putExtra("meal_title", meal.title)
                putExtra("meal_time", meal.time)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                index, // unique request code per meal
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (alarmManager.canScheduleExactAlarms()) {
                        alarmManager.setExactAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            calendar.timeInMillis,
                            pendingIntent
                        )
                    } else {
                        alarmManager.setAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            calendar.timeInMillis,
                            pendingIntent
                        )
                    }
                } else {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        calendar.timeInMillis,
                        pendingIntent
                    )
                }
                Log.d("MealAlarmScheduler", "Alarm scheduled for ${meal.title} at ${time.first}:${time.second}")
            } catch (e: SecurityException) {
                alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
                Log.e("MealAlarmScheduler", "Failed to schedule exact alarm, scheduled inexact instead", e)
            }
        }
    }

    fun cancelAllAlarms(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        DietPlanData.meals.forEachIndexed { index, meal ->
            val intent = Intent(context, MealAlarmReceiver::class.java).apply {
                action = "com.example.ACTION_MEAL_ALARM"
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                index,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pendingIntent != null) {
                alarmManager.cancel(pendingIntent)
                pendingIntent.cancel()
            }
        }
        Log.d("MealAlarmScheduler", "All alarms cancelled")
    }

    private fun parseMealTime(timeRange: String): Pair<Int, Int>? {
        return try {
            val startTime = timeRange.split("-").first().trim() // e.g. "07:00"
            val parts = startTime.split(":")
            val hour = parts[0].toInt()
            val minute = parts[1].toInt()
            Pair(hour, minute)
        } catch (e: Exception) {
            null
        }
    }
}
