package com.bjdev.hangmangame

import  android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bjdev.hangmangame.ui.theme.HangManGameTheme
import com.bjdev.hangmangame.hanged.presentation.screens.HangedScreen



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HangManGameTheme {
                HangedScreen()
            }
        }
    }
}

