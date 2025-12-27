package com.example.exam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL

@Composable
fun InternetApiScreen() {
    var result by remember { mutableStateOf("Loading IP.....") }

    LaunchedEffect(Unit) {
        try {
            val ip = withContext(Dispatchers.IO) {
                URL("https://api.ipify.org").readText()
            }
            result = ip
        } catch (e: Exception) {
            result = "Error: ${e.message}"
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("IP address:", style = MaterialTheme.typography.labelLarge)
        Text(result, style = MaterialTheme.typography.headlineMedium)
    }
}
