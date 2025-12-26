package com.example.clock.alarm

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.widget.Toast
import androidx.core.app.NotificationCompat

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Show a quick toast message
        Toast.makeText(context, "Alarm Ringing!", Toast.LENGTH_LONG).show()

        // 1. Play the default Alarm Sound
        // We look for the Alarm sound first, then fall back to the Ringtone if not found
        val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE)

        val ringtone = RingtoneManager.getRingtone(context, alarmUri)
        ringtone?.play()

        // 2. Build the notification
        // Note: "ALARM_CHAN" must match the ID created in MainActivity
        val builder = NotificationCompat.Builder(context, "ALARM_CHAN")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Alarm")
            .setContentText("Time's up!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)

        // 3. Display the notification
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(1, builder.build())
    }
}



