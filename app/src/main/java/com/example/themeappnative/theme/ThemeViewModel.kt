package com.example.themeappnative.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ThemeViewModel : ViewModel() {
    
    private val _themeState = MutableStateFlow(ThemeState())
    val themeState: StateFlow<ThemeState> = _themeState.asStateFlow()
    
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()
    
    init {
        // Initialize with default theme
        _themeState.value = ThemeState(
            themeMode = ThemeMode.LIGHT,
            customTheme = CustomTheme.DEFAULT,
            isDarkMode = false
        )
    }
    
    /**
     * Update the theme mode (Light, Dark, Auto)
     */
    fun updateThemeMode(themeMode: ThemeMode) {
        _themeState.value = _themeState.value.copy(themeMode = themeMode)
    }
    
    /**
     * Update the custom theme variant
     */
    fun updateCustomTheme(customTheme: CustomTheme) {
        _themeState.value = _themeState.value.copy(customTheme = customTheme)
    }
    
    /**
     * Update the system dark mode state (used for Auto mode)
     */
    fun updateSystemDarkMode(isDark: Boolean) {
        _isDarkMode.value = isDark
        _themeState.value = _themeState.value.copy(isDarkMode = isDark)
    }
    
    /**
     * Get the current effective theme state
     */
    fun getCurrentThemeState(): ThemeState {
        val currentState = _themeState.value
        val effectiveIsDark = when (currentState.themeMode) {
            ThemeMode.LIGHT -> false
            ThemeMode.DARK -> true
            ThemeMode.AUTO -> _isDarkMode.value
        }
        
        return currentState.copy(isDarkMode = effectiveIsDark)
    }
    
    /**
     * Reset to default theme
     */
    fun resetToDefault() {
        _themeState.value = ThemeState(
            themeMode = ThemeMode.LIGHT,
            customTheme = CustomTheme.DEFAULT,
            isDarkMode = false
        )
        _isDarkMode.value = false
    }
}
