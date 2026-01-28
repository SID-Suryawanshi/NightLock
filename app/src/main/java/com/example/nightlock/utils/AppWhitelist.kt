package com.example.nightlock.utils

object AppWhitelist {

    private val allowedPrefixes = listOf(

        // Dialer & calls
        "com.samsung.android.dialer",
        "com.samsung.android.incallui",
        "com.android.phone",
        "com.android.server.telecom",
        "com.android.dialer",
        "com.google.android.dialer",
        "com.android.incallui",


        // Messages
        "com.samsung.android.messaging",
        "com.google.android.apps.messaging",


        // Contacts
        "com.samsung.android.app.contacts",
        "com.samsung.android.providers.contacts",
        "com.android.contacts",
        "com.google.android.contacts",


        // Emergency
        "com.samsung.android.emergency",
        "com.sec.android.app.safetyassurance",

        // Clock / alarm
        "com.sec.android.app.clockpackage",
        "com.android.deskclock",
        "com.google.android.deskclock",

        // Settings
        "com.samsung.android.settings",
        "com.android.settings"
    )

    fun isAllowed(packageName: String): Boolean {
        return allowedPrefixes.any { packageName.startsWith(it) }
    }
}
