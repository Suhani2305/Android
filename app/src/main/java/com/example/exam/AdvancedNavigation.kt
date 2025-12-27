package com.example.exam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AdvancedNavApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            ScreenContent(title = "Home Screen", color = MaterialTheme.colorScheme.primary) {
                AdvancedNavigation(navController)
            }
        }
        composable("profile") {
            ScreenContent(title = "Profile Screen", color = MaterialTheme.colorScheme.secondary) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Go Back")
                }
            }
        }
        composable("settings") {
            ScreenContent(title = "Settings Screen", color = MaterialTheme.colorScheme.tertiary) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Go Back")
                }
            }
        }
    }
}

@Composable
fun ScreenContent(title: String, color: androidx.compose.ui.graphics.Color, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineMedium, color = color)
        Spacer(modifier = Modifier.height(20.dp))
        content()
    }
}

@Composable
fun AdvancedNavigation(navController: NavController) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Example 1: Single top (duplicate prevent)
        Button(onClick = {
            navController.navigate("profile") {
                launchSingleTop = true
            }
        }) {
            Text("Single Top Navigation (Profile)")
        }

        Spacer(modifier = Modifier.height(8.dp))
        
        // Example 2: Clear back stack
        Button(onClick = {
            navController.navigate("settings") {
                popUpTo("home") {
                    inclusive = false
                }
            }
        }) {
            Text("Clear Back to Home (Settings)")
        }

        Spacer(modifier = Modifier.height(8.dp))
        
        // Example 3: Complete back stack clear (Login use case)
        Button(onClick = {
            navController.navigate("home") {
                popUpTo(0) { inclusive = true }
            }
        }) {
            Text("Clear All & Go Home")
        }

        Spacer(modifier = Modifier.height(8.dp))
        
        // Example 4: Save and restore state
        Button(onClick = {
            navController.navigate("profile") {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }) {
            Text("Navigate with State (Profile)")
        }
    }
}
