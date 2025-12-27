package com.example.exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
//            TextFieldExample()
//            ContextExamples()
//            LogcatExample()
//            ToastExample()
//            myApp()
//            AdvancedNavApp()
//            Screenzfirst()
//            PermissionUsageScreen()
            ThemeToggleScreen()
//            myApplication()
        }
    }
}
