package com.example.exam

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screenzfirst() {

    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = "Name: Vishal Patel", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(text = "Roll No: 8 | Reg No: 12320532", fontSize = 14.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("login") },
                    icon = { Icon(Icons.Default.Lock, null) },
                    label = { Text("Login") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("profile") },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Profile") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("call") },
                    icon = { Icon(Icons.Default.Call, null) },
                    label = { Text("Call") }
                )
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(padding)
        ) {
            composable("login") { LoginScreen() }
            composable("profile") { PprofileScreen() }
            composable("call") { CallScreen() }
        }
    }
}

@Composable
fun LoginScreen() {

    val context = LocalContext.current
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Login Screen")

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = user, onValueChange = { user = it }, label = { Text("Username") })
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Password") })

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            if (user.isEmpty() || pass.isEmpty())
                Toast.makeText(context, "Enter details", Toast.LENGTH_SHORT).show()
            else
                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
        }) {
            Text("Login")
        }
    }
}

@Composable
fun PprofileScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Profile Screen")
        Text("Student Name: Vishal Patel")
        Text("Registration No: 12320532")
    }
}

@Composable
fun CallScreen() {

    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Call Screen")

        Button(onClick = {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:9876543210")
            context.startActivity(intent)
        }) {
            Text("Open Dialer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    Screenzfirst()
}
