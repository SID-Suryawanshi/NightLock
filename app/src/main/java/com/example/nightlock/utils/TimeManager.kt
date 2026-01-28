package com.example.nightlock.utils

import java.util.Calendar

object TimeManager {

    fun isBlockedTime(): Boolean {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

        // Block from 12 AM to 6 AM
        return hour < 6
    }
}
