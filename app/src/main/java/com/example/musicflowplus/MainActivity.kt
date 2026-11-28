package com.example.musicflowplus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import com.example.musicflowplus.presentation.MusicFlowApp
import com.example.musicflowplus.ui.theme.MusicFlowPlusTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)


        // Создание пользовательского интерфейса
        setContent {

            MusicFlowPlusTheme {

                MusicFlowApp()

            }
        }
    }
}