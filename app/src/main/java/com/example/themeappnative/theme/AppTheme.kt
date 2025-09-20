package com.example.themeappnative.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext

@Composable
fun AppTheme(
    themeViewModel: ThemeViewModel,
    content: @Composable () -> Unit
) {
    val themeState by themeViewModel.themeState.collectAsState()
    val isSystemDark by themeViewModel.isDarkMode.collectAsState()
    
    val colorScheme = ColorSchemes.getColorScheme(
        themeMode = themeState.themeMode,
        customTheme = themeState.customTheme,
        isDarkMode = isSystemDark
    )
    
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

@Composable
fun PreviewAppTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    customTheme: CustomTheme = CustomTheme.DEFAULT,
    isDarkMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = ColorSchemes.getColorScheme(
        themeMode = themeMode,
        customTheme = customTheme,
        isDarkMode = isDarkMode
    )
    
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
