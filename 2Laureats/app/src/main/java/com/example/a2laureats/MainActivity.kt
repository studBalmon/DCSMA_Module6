package com.example.a2laureats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a2laureats.presentation.navigation.NavGraph
import com.example.a2laureats.ui.theme._2LaureatsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2LaureatsTheme {
                NavGraph()
            }
        }
    }
}
