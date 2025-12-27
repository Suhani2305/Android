package com.example.exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val firstName = intent.getStringExtra("FIRST_NAME") ?: "N/A"
        val lastName = intent.getStringExtra("LAST_NAME") ?: ""
        val age = intent.getStringExtra("AGE") ?: "N/A"
        val gender = intent.getStringExtra("GENDER") ?: "N/A"
        val email = intent.getStringExtra("EMAIL") ?: "N/A"
        val phone = intent.getStringExtra("PHONE") ?: "N/A"
        val city = intent.getStringExtra("CITY") ?: "N/A"
        val bio = intent.getStringExtra("BIO") ?: "N/A"

        setContent {
            ProfileScreen(
                firstName = firstName,
                lastName = lastName,
                age = age,
                gender = gender,
                email = email,
                phone = phone,
                city = city,
                bio = bio,
                onGoBack = { finish() } // Pass a lambda to handle the click
            )
        }
    }
}

@Composable
fun ProfileScreen(
    firstName: String,
    lastName: String,
    age: String,
    gender: String,
    email: String,
    phone: String,
    city: String,
    bio: String,
    onGoBack: () -> Unit // Accept a lambda for navigation
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("$firstName $lastName", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(bio, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Spacer(modifier = Modifier.height(24.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                ProfileInfoRow(icon = Icons.Default.Info, label = "Age", value = age)
                ProfileInfoRow(icon = Icons.Default.Person  ,label = "Gender", value = gender)
                
                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Contact Information", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                ProfileInfoRow(icon = Icons.Default.Email, label = "Email", value = email)
                ProfileInfoRow(icon = Icons.Default.Phone, label = "Phone", value = phone)
                ProfileInfoRow( icon = Icons.Default.Home, label = "City", value = city)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onGoBack, // Use the passed lambda
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Go Back", fontSize = 18.sp)
        }
    }
}

@Composable
fun ProfileInfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
        }
    }
}