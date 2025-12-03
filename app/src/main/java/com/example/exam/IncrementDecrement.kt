package com.example.exam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun IncrementDecrementScreen() {
    var a by remember { mutableStateOf(5) }
    var inputValue by remember { mutableStateOf("5") }
    var result by remember { mutableStateOf("Result will be shown here") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Increment & Decrement",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = inputValue,
            onValueChange = { inputValue = it },
            label = { Text("Enter a number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                inputValue.toIntOrNull()?.let {
                    a = it
                }
                result = "Value set to $a"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Set Initial Value")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Current Value (a)", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "$a",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = result,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Operations", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val before = a
                val after = a++
                result = "Post-Increment (a++):\nValue of 'a' before: $before\nExpression 'a++' evaluates to: $after\nValue of 'a' after: $a"
            }) {
                Text(text = "a++")
            }
            Button(onClick = {
                val before = a
                val after = ++a
                result = "Pre-Increment (++a):\nValue of 'a' before: $before\nExpression '++a' evaluates to: $after\nValue of 'a' after: $a"
            }) {
                Text(text = "++a")
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val before = a
                val after = a--
                result = "Post-Decrement (a--):\nValue of 'a' before: $before\nExpression 'a--' evaluates to: $after\nValue of 'a' after: $a"
            }) {
                Text(text = "a--")
            }
            Button(onClick = {
                val before = a
                val after = --a
                result = "Pre-Decrement (--a):\nValue of 'a' before: $before\nExpression '--a' evaluates to: $after\nValue of 'a' after: $a"
            }) {
                Text(text = "--a")
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = {
                a = 5
                inputValue = "5"
                result = "Result will be shown here"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset to default")
        }
    }
}