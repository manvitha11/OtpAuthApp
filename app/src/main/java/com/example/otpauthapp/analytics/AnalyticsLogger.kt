package com.example.otpauthapp.analytics

import android.util.Log

object AnalyticsLogger {

    fun otpGenerated(email: String) {
        Log.d("ANALYTICS", "OTP generated for $email")
    }

    fun otpSuccess(email: String) {
        Log.d("ANALYTICS", "OTP success for $email")
    }

    fun otpFailure(email: String) {
        Log.d("ANALYTICS", "OTP failed for $email")
    }

    fun logout() {
        Log.d("ANALYTICS", "User logged out")
    }
}
