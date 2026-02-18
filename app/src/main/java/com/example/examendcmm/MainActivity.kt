package com.example.examendcmm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.examendcmm.ui.screens.ProductScreen
import com.example.examendcmm.ui.theme.ExamenDCMMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenDCMMTheme {
                ProductScreen()
            }
        }
    }
}
