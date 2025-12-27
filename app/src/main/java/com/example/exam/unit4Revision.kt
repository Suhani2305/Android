package com.example.exam

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

//Basic Navigation
//@Composable
//fun MyApp() {
//    val navController = rememberNavController()
//    NavHost(navController, startDestination = "home") {
//        composable("home") {
//            HomeScreen(navController)
//        }
//
//        // {userId} = placeholder for data
//        composable("profile/{userId}") { backStackEntry ->
//            // Step 2: Data nikalo
//            val userId = backStackEntry.arguments?.getString("userId") ?: "0"
//            ProfileScreen(navController, userId)
//        }
//    }
//}
//
//
//// Step 3: Data pass karo
//@Composable
//fun HomeScreen(navController: NavController) {
//    val userId = "12345"
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "Home Screen",
//            style = MaterialTheme.typography.headlineLarge
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(onClick = {
//            navController.navigate("profile/$userId")  // Data pass!
//        }) {
//            Text("Go to Profile with ID: $userId")
//        }
//    }
//}
//
//// Step 4: Data use karo
//@Composable
//fun ProfileScreen(navController: NavController, userId: String) {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "Profile Screen",
//            style = MaterialTheme.typography.headlineLarge
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(
//            text = "Received User ID: $userId",
//            style = MaterialTheme.typography.bodyLarge,
//            color = MaterialTheme.colorScheme.primary
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(onClick = {
//            navController.popBackStack()
//        }) {
//            Text("Go Back")
//        }
//    }
//}


@Composable
fun myApp(){
    val nav = rememberNavController()
    NavHost(navController = nav , startDestination = "home"){
        composable("home"){
            HomeScreen(nav)
        }

        composable("profile/{userId}/{name}",
            arguments = listOf(
                navArgument("userId") { type = NavType.StringType },
                navArgument("name") { type = NavType.StringType }
            )
            ){
            backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: "0"
            val name = backStackEntry.arguments?.getString("name") ?: "Unknown"
            ProfileScreen(nav, userId, name)
        }
    }
}

@Composable
fun HomeScreen(navController: NavController){
    var userId by remember { mutableStateOf("") }
    var name  by remember { mutableStateOf("") }
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        
        Text(text = "Home Screen", style = MaterialTheme.typography.headlineLarge)
        
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = userId,
            onValueChange = { userId = it },
            label = { Text("Enter User ID") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter Your Name") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))
        
        Button(onClick ={
            navController.navigate("profile/$userId/$name")
        })
        {
            Text(text = "Go to Profile")
        }
    }
}

@Composable
fun ProfileScreen(navController: NavController, userId: String, name: String){
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        
        Text(text = "Profile Screen", style = MaterialTheme.typography.headlineLarge)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = "Received User ID: $userId", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
        Text(text = "Received Name: $name", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(onClick = {
            navController.popBackStack()
        }) {
            Text(text = "Go Back")
        }
    }
}
