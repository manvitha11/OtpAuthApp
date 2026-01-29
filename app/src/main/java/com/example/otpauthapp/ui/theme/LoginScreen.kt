package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel

@Composable
fun LoginScreen(vm: AuthViewModel) {
    var email by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Email Login")

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Button(onClick = { vm.sendOtp(email) }) {
            Text("Send OTP")
        }
    }
}
