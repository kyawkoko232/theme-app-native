package com.example.themeappnative

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.themeappnative.theme.AppTheme
import com.example.themeappnative.theme.ThemeMode
import com.example.themeappnative.theme.ThemeViewModel
import com.example.themeappnative.ui.DemoScreen
import com.example.themeappnative.ui.ThemeSelectionScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val themeViewModel: ThemeViewModel = viewModel()
            val isSystemInDarkTheme = isSystemInDarkTheme()
            
            // Update system dark mode state when it changes
            LaunchedEffect(isSystemInDarkTheme) {
                themeViewModel.updateSystemDarkMode(isSystemInDarkTheme)
            }
            
            AppTheme(themeViewModel = themeViewModel) {
                var showThemeSettings by remember { mutableStateOf(false) }
                val snackbarHostState = remember { SnackbarHostState() }
                
                if (showThemeSettings) {
                    ThemeSelectionScreen(
                        themeViewModel = themeViewModel,
                        onNavigateBack = { showThemeSettings = false }
                    )
                } else {
                    DemoScreen(
                        themeViewModel = themeViewModel,
                        onNavigateToSettings = { showThemeSettings = true }
                    )
                }
            }
        }
    }
}