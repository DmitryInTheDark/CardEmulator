package com.example.cardsemulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.cardsemulator.ui.screens.main.MainScreen
import com.example.cardsemulator.ui.theme.CardsEmulatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardsEmulatorTheme {
                Scaffold() { innerPadding ->
                    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)){
                        MainScreen(rememberNavController())
                    }
                }
            }
        }
    }
}

