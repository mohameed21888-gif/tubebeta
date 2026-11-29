package com.mohameedhassan.tubebeta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mohameedhassan.tubebeta.ui.screens.HomeScreen
import com.mohameedhassan.tubebeta.ui.theme.TubeBetaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TubeBetaTheme {
                HomeScreen()
            }
        }
    }
}
