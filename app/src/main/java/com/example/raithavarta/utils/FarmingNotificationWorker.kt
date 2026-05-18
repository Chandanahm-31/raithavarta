package com.raithavarta.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.concurrent.TimeUnit

class FarmingNotificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        const val CHANNEL_ID = "raitha_varta_channel"
        const val CHANNEL_NAME = "Raitha-Varta Reminders"

        fun scheduleDailyReminder(context: Context) {
            val request = PeriodicWorkRequestBuilder<FarmingNotificationWorker>(
                1, TimeUnit.DAYS
            )
                .setInitialDelay(8, TimeUnit.HOURS)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "daily_farming_tip",
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }

    override suspend fun doWork(): Result {
        val tips = listOf(
            "🌱 Today's Tip: Check your crop for early signs of disease",
            "💧 Reminder: Monitor soil moisture levels this afternoon",
            "🌤️ Weather Alert: Good day for fertilizer application",
            "🌾 Season Tip: Paddy tillering stage needs proper nutrition"
        )

        createNotificationChannel()
        showNotification(tips.random())

        return Result.success()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Daily farming tips and weather alerts"
        }
        val manager = applicationContext.getSystemService(NotificationManager::class.java)
        manager?.createNotificationChannel(channel)
    }

    private fun showNotification(message: String) {
        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setContentTitle("Raitha-Varta 🌾")
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        val manager = applicationContext.getSystemService(NotificationManager::class.java)
        manager?.notify(System.currentTimeMillis().toInt(), notification)
    }
}