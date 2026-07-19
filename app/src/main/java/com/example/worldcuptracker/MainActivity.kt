package com.example.worldcuptracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.worldcuptracker.ui.FifaApp
import com.example.worldcuptracker.ui.theme.WorldcupTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            WorldcupTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    FifaApp()
                }
            }
        }
    }
}