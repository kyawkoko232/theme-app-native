package com.example.themeappnative.theme

/**
 * Represents the different theme modes available in the app
 */
enum class ThemeMode {
    LIGHT,
    DARK,
    AUTO
}

/**
 * Represents the different custom theme variants
 */
enum class CustomTheme {
    DEFAULT,
    OCEAN,
    FOREST,
    SUNSET,
    PURPLE,
    MINIMAL
}

/**
 * Data class representing the current theme state
 */
data class ThemeState(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val customTheme: CustomTheme = CustomTheme.DEFAULT,
    val isDarkMode: Boolean = false
)
