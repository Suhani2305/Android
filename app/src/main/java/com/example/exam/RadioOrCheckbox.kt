package com.example.exam

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RadioOrCheckbox() {
    val items = listOf("Android", "IPhone", "IOS", "Nokia", "Kotlin", "XML")
    val selectedItems = remember { mutableStateListOf<String>() }
    Column(modifier = Modifier.padding(50.dp)) {
        Text("Select multiple options:")
        items.forEach { item ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = selectedItems.contains(item),
                    onCheckedChange = {
                        if (selectedItems.contains(item))
                            selectedItems.remove(item)
                        else
                            selectedItems.add(item)
                    })
                Text(text = item)
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = "Selected Items: ${selectedItems.joinToString(", ")}")


        Spacer(modifier = Modifier.height(30.dp))
        Text("Select one option:")
        val gender = listOf("MALE","FEMALE","OTHER")
        var selectedGender by remember { mutableStateOf<String?>(null) }
        Column {
            gender.forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = selectedGender == item,
                        onClick = {
                            selectedGender = item
                        })
                    Text(text = item)
                }
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = "Selected Gender: ${selectedGender ?: "None"}")
    }
}
