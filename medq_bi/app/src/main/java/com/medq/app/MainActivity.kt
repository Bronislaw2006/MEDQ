package com.medq.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.medq.app.navigation.MedQNavGraphKt
import com.medq.app.ui.theme.ThemeKt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as MedQApplication
        val repository = app.repository

        setContent {
            val isDarkTheme by repository.dataStore.isDarkTheme().collectAsState(initial = false)
            ThemeKt.MedQTheme(darkTheme = isDarkTheme) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    MedQNavGraphKt.MedQNavGraph(
                        navController = navController,
                        repository = repository
                    )
                }
            }
        }
    }
}
