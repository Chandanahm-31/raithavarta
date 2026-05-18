package com.raithavarta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.raithavarta.navigation.RaithaNavGraph
import com.raithavarta.ui.theme.RaithaVartaTheme
import com.raithavarta.utils.FarmingNotificationWorker
import com.raithavarta.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        FarmingNotificationWorker.scheduleDailyReminder(this)

        setContent {
            val viewModel: MainViewModel = viewModel()
            val prefs by viewModel.userPreferences.collectAsState()
            val systemDark = isSystemInDarkTheme()

            RaithaVartaTheme(darkTheme = prefs.isDarkMode || systemDark) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    RaithaNavGraph(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}