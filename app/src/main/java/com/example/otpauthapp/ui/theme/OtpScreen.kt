package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel

@Composable
fun OtpScreen(vm: AuthViewModel, email: String) {
    var otp by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Enter OTP")

        // 👇 TEMP DEMO TEXT
        Text(
            text = "Check Logcat for OTP",
            color = MaterialTheme.colorScheme.primary
        )

        TextField(
            value = otp,
            onValueChange = { otp = it },
            label = { Text("6-digit OTP") }
        )

        Button(onClick = { vm.verifyOtp(email, otp) }) {
            Text("Verify OTP")
        }
    }
}
