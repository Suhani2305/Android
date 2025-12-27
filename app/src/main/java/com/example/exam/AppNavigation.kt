package com.example.exam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun AppNav(){
    val nav = rememberNavController()
    NavHost(navController = nav,
        startDestination="home",
        modifier=Modifier.fillMaxSize().padding(15.dp)
    ){
        composable(route="home") { homescreen(nav) }
        composable(route="detail"){ detailscreen(nav) }
        
    }
}
@Composable
fun homescreen(nav:NavController){
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Button(onClick = { nav.navigate("detail") }) {
            Text(text = "Go to Detail")
        }
    
    }
}

@Composable
fun detailscreen(nav:NavController){
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Button(onClick = { nav.navigate("home") }) {
            Text(text = "Go to Home")
        }
    }
}