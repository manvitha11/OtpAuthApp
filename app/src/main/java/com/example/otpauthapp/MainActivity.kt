package com.example.otpauthapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.otpauthapp.ui.*
import com.example.otpauthapp.viewmodel.*
import timber.log.Timber

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Timber.plant(Timber.DebugTree())

        setContent {
            val vm = remember { AuthViewModel() }

            when (val state = vm.authState) {
                is AuthState.Login -> LoginScreen(vm)
                is AuthState.Otp -> OtpScreen(vm, state.email)
                is AuthState.Session -> SessionScreen(vm, state.startTime)
            }
        }
    }
}
