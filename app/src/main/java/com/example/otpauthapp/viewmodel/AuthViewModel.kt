package com.example.otpauthapp.viewmodel

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.otpauthapp.analytics.AnalyticsLogger
import com.example.otpauthapp.data.OtpManager

class AuthViewModel : ViewModel() {

    var authState by mutableStateOf<AuthState>(AuthState.Login)
        private set

    fun sendOtp(email: String) {
        val otp = OtpManager.generateOtp(email)

        Log.d("OTP_DEBUG", "OTP generated for $email = $otp")

        AnalyticsLogger.otpGenerated(email)
        authState = AuthState.Otp(email)
    }

    fun verifyOtp(email: String, otp: String) {
        val success = OtpManager.validateOtp(email, otp)

        if (success) {
            Log.d("OTP_DEBUG", "OTP validation success")
            AnalyticsLogger.otpSuccess(email)
            authState = AuthState.Session(System.currentTimeMillis())
        } else {
            Log.d("OTP_DEBUG", "OTP validation failed")
            AnalyticsLogger.otpFailure(email)
        }
    }

    fun logout() {
        Log.d("OTP_DEBUG", "User logged out")
        AnalyticsLogger.logout()
        authState = AuthState.Login
    }
}
