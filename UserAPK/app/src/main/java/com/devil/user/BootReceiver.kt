package com.devil.user

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val prefs = context.getSharedPreferences("devil_prefs", Context.MODE_PRIVATE)
            if (prefs.getBoolean("screen_granted", false)) {
                val serviceIntent = Intent(context, ScreenCaptureService::class.java)
                context.startForegroundService(serviceIntent)
            }
        }
    }
}
