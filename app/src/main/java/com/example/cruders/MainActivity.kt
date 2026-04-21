package com.example.cruders

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.cruders.ui.navigation.AppNavigation
import com.example.cruders.ui.screens.GameListScreen
import com.example.cruders.ui.screens.WelcomeScreen
import com.example.cruders.ui.theme.CrudersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CrudersTheme {
                AppNavigation()
            }
        }
    }
}