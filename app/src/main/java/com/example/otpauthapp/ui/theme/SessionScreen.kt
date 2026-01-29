package com.example.otpauthapp.ui


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SessionScreen(vm: AuthViewModel, startTime: Long) {

    var duration by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            duration = (System.currentTimeMillis() - startTime) / 1000
            delay(1000)
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Session Started")
        Text("Duration: ${duration / 60}:${duration % 60}")

        Button(onClick = { vm.logout() }) {
            Text("Logout")
        }
    }
}
