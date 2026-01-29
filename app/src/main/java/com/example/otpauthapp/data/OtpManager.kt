package com.example.otpauthapp.data

import kotlin.random.Random

object OtpManager {

    private const val OTP_EXPIRY_MS = 60_000
    private const val MAX_ATTEMPTS = 3

    private val otpStore = mutableMapOf<String, OtpData>()

    data class OtpData(
        val otp: String,
        val expiryTime: Long,
        var attemptsLeft: Int
    )

    fun generateOtp(email: String): String {
        val otp = Random.nextInt(100000, 999999).toString()
        otpStore[email] = OtpData(
            otp = otp,
            expiryTime = System.currentTimeMillis() + OTP_EXPIRY_MS,
            attemptsLeft = MAX_ATTEMPTS
        )
        return otp
    }

    fun validateOtp(email: String, inputOtp: String): Boolean {
        val data = otpStore[email] ?: return false

        if (System.currentTimeMillis() > data.expiryTime) return false
        if (data.attemptsLeft <= 0) return false

        return if (data.otp == inputOtp) {
            otpStore.remove(email)
            true
        } else {
            data.attemptsLeft--
            false
        }
    }
}
