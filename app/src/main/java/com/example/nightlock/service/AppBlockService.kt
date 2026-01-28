package com.example.nightlock.service

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import com.example.nightlock.ui.LockActivity
import com.example.nightlock.utils.AppWhitelist
import com.example.nightlock.utils.TimeManager



class AppBlockService : AccessibilityService() {


    override fun onAccessibilityEvent(event: AccessibilityEvent?) {

        if (event == null) return

        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val packageName = event.packageName?.toString() ?: return


        // Ignore launcher (home screen)
        if (isLauncher(packageName) || packageName == "com.android.systemui") {
            return
        }

        // If app is whitelisted
        if (AppWhitelist.isAllowed(packageName)) return



        // Block only during night
        if (TimeManager.isBlockedTime()) {

            val intent = Intent(this, LockActivity::class.java)
            intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
            )
            startActivity(intent)
        }

//        if (packageName.contains("settings") && TimeManager.isBlockedTime()) {
//            val intent = Intent(this, LockActivity::class.java)
//            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
//            startActivity(intent)
//        }


    }

    private fun isLauncher(packageName: String): Boolean {
        return packageName.contains("launcher")
    }


    override fun onInterrupt() {}
}
