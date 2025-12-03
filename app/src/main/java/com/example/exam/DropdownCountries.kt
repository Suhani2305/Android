package com.example.exam

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DropdownCountries() {
    val countries = listOf("India", "Australia", "USA", "UK", "Canada")
    var expanded by remember { mutableStateOf(false) }
    var selectedCountry by remember { mutableStateOf("Selected Country") }

    Column(modifier = Modifier.padding(50.dp)) {
        Box {
            Button(onClick = { expanded = true }) {
                Text(selectedCountry)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                countries.forEach { country ->
                    DropdownMenuItem(
                        text = { Text(country) },
                        onClick = {
                            selectedCountry = country
                            expanded = false
                        }
                    )
                }
            }
            Row(modifier = Modifier.padding(50.dp)) {
                Text(text = "Selected Country: $selectedCountry")
            }
        }
    }
}
