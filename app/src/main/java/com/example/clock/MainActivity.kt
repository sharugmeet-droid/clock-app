package com.example.clock

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.clock.alarm.AlarmFragment
import com.example.clock.stopwatch.StopwatchFragment
import com.example.clock.timer.TimerFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Create the channel before showing the layout
        createNotificationChannel()

        setContentView(R.layout.activity_main)

        val nav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Default fragment
        if (savedInstanceState == null) {
            loadFragment(AlarmFragment())
        }

        nav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_alarm -> loadFragment(AlarmFragment())
                R.id.nav_stopwatch -> loadFragment(StopwatchFragment())
                R.id.nav_timer -> loadFragment(TimerFragment())
            }
            true
        }
    }

    // 2. Added this method to enable sound/vibration for the alarm
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Alarm Clock Channel"
            val descriptionText = "Notifications for set alarms"
            val importance = NotificationManager.IMPORTANCE_HIGH // HIGH = Sound plays

            val channel = NotificationChannel("ALARM_CHAN", name, importance).apply {
                description = descriptionText
                // This ensures the notification can bypass "Do Not Disturb" if configured
                enableVibration(true)
            }

            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
