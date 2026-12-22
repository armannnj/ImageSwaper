package com.arrta.imageswaper

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arrta.imageswaper.ui.navigation.ImageSwaperNavGraph
import com.arrta.imageswaper.ui.theme.ImageSwaperTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        val repository = (application as ImageSwaperApp).container.repository

        setContent {
            ImageSwaperTheme {
                ImageSwaperNavGraph(repository = repository)
            }
        }
    }
}
