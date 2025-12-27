package com.example.exam

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.view.Gravity
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

//INPUT CONTROLS - textfield
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldExample() {

    // State Management
    var text by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Name") },
            placeholder = { Text("Enter your Name") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.Gray,
                focusedTextColor = Color.Blue,
                unfocusedTextColor = Color.Green,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Color.Red
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                errorText = if (it.length < 3) "Min 3 characters required" else ""
            },
            isError = errorText.isNotEmpty(),
            supportingText = { Text(text = errorText) },
            label = { Text("Enter Class Name") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Green,
                unfocusedBorderColor = Color.Red,
                focusedContainerColor = Color.Yellow,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Blue,
                unfocusedTextColor = Color.Black,
                cursorColor = Color.Red
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}


//checkbox
@Composable
fun CheckBoxExample() {
    var checked by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(36.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    uncheckedColor = Color.Red,
                    checkmarkColor = Color.Blue
                ),
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("I agree to the terms and conditions")
        }
    }
}

@Composable
fun RadioButtonExample() {
    var selectedOption by remember { mutableStateOf("") }
    val options = listOf("Male", "Female", "Other")

    Column(modifier = Modifier.padding(36.dp)) {
        Text("Select your gender:")
        Spacer(modifier = Modifier.padding(8.dp))
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (option == selectedOption),
                        onClick = { selectedOption = option }
                    )
                    .padding(8.dp)
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { selectedOption = option }
                )
                Text(option, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Text("Selected: $selectedOption")
    }
}


@Composable
fun SliderExample() {
    var sliderValue by remember { mutableStateOf(50f) }
    var volume by remember { mutableStateOf(0.5f) }

    Column(modifier = Modifier.padding(36.dp)) {
        // Basic Slider
        Text("Value: ${sliderValue.toInt()}")
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            valueRange = 0f..200f,
            steps = 9  // 10 positions total (0 to 100)
        )

        // Range Slider
        var rangeSliderValue by remember { mutableStateOf(20f..80f) }
        Text("Range: ${rangeSliderValue.start.toInt()} to ${rangeSliderValue.endInclusive.toInt()}")
        RangeSlider(
            value = rangeSliderValue,
            onValueChange = { rangeSliderValue = it },
            valueRange = 0f..100f
        )

        // Volume Slider with Icon
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Settings, "Volume")
            Slider(
                value = volume,
                onValueChange = { volume = it },
                modifier = Modifier.weight(1f)
            )
            Text("${(volume * 100).toInt()}%")
        }
    }
}



@Composable
fun ContextExamples() {
    val context = LocalContext.current  // Context mil gaya!

    Column(modifier = Modifier.padding(36.dp)) {
        // Toast
        Button(onClick = {
            Toast.makeText(context, "Suhanii hehehehe", Toast.LENGTH_SHORT).show()
        }) {
            Text("Show Toast")
        }

        // SharedPreferences
        Button(onClick = {
            val prefs = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
            prefs.edit().putString("name", "John").apply()
        }) {
            Text("Save Data")
        }

        // Resources
        // Ensure R is imported if app_name is needed, or use a hardcoded string for revision
        Text("App Name Example")

        // Intent
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://google.com"))
            context.startActivity(intent)
        }) {
            Text("Open Browser")
        }
    }
}


@Composable
fun LogcatExample() {
    val TAG = "MyApp"
    Column(modifier = Modifier.padding(36.dp)) {
        Button(onClick = {
            // Different log levels
            Log.v(TAG, "Verbose log - detailed info")
            Log.d(TAG, "Debug log - debugging info")
            Log.i(TAG, "Info log - general info")
            Log.w(TAG, "Warning log - potential issues")
            Log.e(TAG, "Error log - errors occurred")

            // With exception
            try {
                val result = 10 / 0
                Log.d(TAG, result.toString())
            } catch (e: Exception) {
                Log.e(TAG, "Error occurred", e)
            }
        }) {
            Text("Generate Logs")
        }
    }
}

// Logcat mein dekhne ke liye:
// Android Studio -> Logcat -> Filter by TAG "MyApp"





//toast
@Composable
fun ToastExample() {
    val context = LocalContext.current
    Column(modifier = Modifier.padding(36.dp)) {
        Button(onClick = {
            Toast.makeText(context, "Short toast", Toast.LENGTH_SHORT).show()
        }) {
            Text("Show Short Toast")
        }

        Spacer(modifier = Modifier.padding(4.dp))

        Button(onClick = {
            Toast.makeText(context, "Long toast", Toast.LENGTH_LONG).show()
        }) {
            Text("Show Long Toast")
        }

        Spacer(modifier = Modifier.padding(4.dp))

        Button(onClick = {
            val toast = Toast.makeText(context, "Custom toast", Toast.LENGTH_SHORT)
            toast.setGravity(Gravity.TOP or Gravity.CENTER_HORIZONTAL, 0, 100)
            toast.show()
        }) {
            Text("Custom Position Toast")
        }
    }
}
