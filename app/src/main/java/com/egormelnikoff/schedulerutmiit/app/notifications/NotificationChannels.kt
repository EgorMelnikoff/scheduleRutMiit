package com.egormelnikoff.schedulerutmiit.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import com.egormelnikoff.schedulerutmiit.R

object NotificationChannels {
    const val ONE_TIME = "one_time"
    const val LIVE = "live"
}

fun createChannels(context: Context) {
    val manager = context.getSystemService(NotificationManager::class.java)

    val oneTimeChannel = NotificationChannel(
        NotificationChannels.ONE_TIME,
        context.getString(R.string.app_channel_one_time_name),
        NotificationManager.IMPORTANCE_HIGH
    )


    val liveChannel = NotificationChannel(
        NotificationChannels.LIVE,
        context.getString(R.string.app_channel_live_name),
        NotificationManager.IMPORTANCE_DEFAULT
    )

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.BAKLAVA) {
        manager.createNotificationChannels(listOf(oneTimeChannel, liveChannel))
    } else {
        manager.createNotificationChannel(oneTimeChannel)
    }

}