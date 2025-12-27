package com.example.exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun AppNavigator() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "class_activity"
    ) {

        composable("class_activity") {
            ClassActivity(navController)
        }

        composable("display_data_screen/{name}/{gender}/{hobbies}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val gender = backStackEntry.arguments?.getString("gender") ?: ""
            val hobbies = backStackEntry.arguments?.getString("hobbies") ?: ""

            DisplayDataScreen(navController, name, gender, hobbies)
        }
    }
}


@Composable
fun ClassActivity(navController: NavController) {

    var name by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf<String?>(null) }
    var selectedHobbies by remember { mutableStateOf<List<String>>(emptyList()) }
    var showData by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start   // 👈 LEFT ALIGN
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            placeholder = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth()      // 👈 FULL WIDTH
        )

        Spacer(modifier = Modifier.height(20.dp))

        val gender = listOf("MALE", "FEMALE")
        Text("Select Gender")

        gender.forEach { item ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedGender == item,
                    onClick = { selectedGender = item }
                )
                Text(item)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        val hobbiesList = listOf("Android", "IPhone", "IOS")
        Text("Select Hobbies")

        hobbiesList.forEach { item ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedHobbies.contains(item),
                    onCheckedChange = { isChecked ->
                        selectedHobbies =
                            if (isChecked) selectedHobbies + item else selectedHobbies - item
                    }
                )
                Text(item)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { showData = !showData },
            modifier = Modifier.fillMaxWidth()   // 👈 FULL WIDTH BUTTON
        ) {
            Text(if (showData) "Hide Data" else "Show Data")
        }

        if (showData) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Name: $name")
            Text("Gender: $selectedGender")
            Text("Hobbies: ${selectedHobbies.joinToString()}")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val hobbiesStr = selectedHobbies.joinToString(",")
                navController.navigate("display_data_screen/$name/${selectedGender ?: "None"}/$hobbiesStr")
            },
            modifier = Modifier.fillMaxWidth()   // 👈 FULL WIDTH BUTTON
        ) {
            Text("Submit and Go to Next Page")
        }
    }
}

@Composable
fun DisplayDataScreen(navController: NavController, name: String, gender: String, hobbies: String) {

    var showData by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = { showData = !showData }) {
            Text(if (showData) "Hide Data" else "Show Data")
        }

        if (showData) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Name: $name")
            Text("Gender: $gender")
            Text("Hobbies: $hobbies")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Go Back")
        }
    }
}
