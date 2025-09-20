package com.example.themeappnative.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Predefined color schemes for different custom themes
 */
object ColorSchemes {
    
    // Default Theme
    val defaultLight = lightColorScheme(
        primary = Color(0xFF6750A4),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFEADDFF),
        onPrimaryContainer = Color(0xFF21005D),
        secondary = Color(0xFF625B71),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE8DEF8),
        onSecondaryContainer = Color(0xFF1D192B),
        tertiary = Color(0xFF7D5260),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFD8E4),
        onTertiaryContainer = Color(0xFF31111D),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        background = Color(0xFFFFFBFE),
        onBackground = Color(0xFF1C1B1F),
        surface = Color(0xFFFFFBFE),
        onSurface = Color(0xFF1C1B1F),
        surfaceVariant = Color(0xFFE7E0EC),
        onSurfaceVariant = Color(0xFF49454F),
        outline = Color(0xFF79747E),
        outlineVariant = Color(0xFFCAC4D0),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFF313033),
        inverseOnSurface = Color(0xFFF4EFF4),
        inversePrimary = Color(0xFFD0BCFF),
        surfaceDim = Color(0xFFDDD9DD),
        surfaceBright = Color(0xFFFFFBFE),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF7F2FA),
        surfaceContainer = Color(0xFFF1ECF4),
        surfaceContainerHigh = Color(0xFFEBE6EF),
        surfaceContainerHighest = Color(0xFFE6E0E9)
    )

    val defaultDark = darkColorScheme(
        primary = Color(0xFFD0BCFF),
        onPrimary = Color(0xFF381E72),
        primaryContainer = Color(0xFF4F378B),
        onPrimaryContainer = Color(0xFFEADDFF),
        secondary = Color(0xFFCCC2DC),
        onSecondary = Color(0xFF332D41),
        secondaryContainer = Color(0xFF4A4458),
        onSecondaryContainer = Color(0xFFE8DEF8),
        tertiary = Color(0xFFEFB8C8),
        onTertiary = Color(0xFF492532),
        tertiaryContainer = Color(0xFF633B48),
        onTertiaryContainer = Color(0xFFFFD8E4),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        background = Color(0xFF1C1B1F),
        onBackground = Color(0xFFE6E0E9),
        surface = Color(0xFF1C1B1F),
        onSurface = Color(0xFFE6E0E9),
        surfaceVariant = Color(0xFF49454F),
        onSurfaceVariant = Color(0xFFCAC4D0),
        outline = Color(0xFF938F99),
        outlineVariant = Color(0xFF49454F),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFFE6E0E9),
        inverseOnSurface = Color(0xFF313033),
        inversePrimary = Color(0xFF6750A4),
        surfaceDim = Color(0xFF141218),
        surfaceBright = Color(0xFF3B383E),
        surfaceContainerLowest = Color(0xFF0F0D13),
        surfaceContainerLow = Color(0xFF1C1B1F),
        surfaceContainer = Color(0xFF201F23),
        surfaceContainerHigh = Color(0xFF2B2930),
        surfaceContainerHighest = Color(0xFF36343B)
    )

    // Ocean Theme
    val oceanLight = lightColorScheme(
        primary = Color(0xFF006A6B),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFF6FF7F8),
        onPrimaryContainer = Color(0xFF002020),
        secondary = Color(0xFF4A6363),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFCCE8E8),
        onSecondaryContainer = Color(0xFF051F1F),
        tertiary = Color(0xFF456179),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFCCE5FF),
        onTertiaryContainer = Color(0xFF001E31),
        background = Color(0xFFFAFDFD),
        onBackground = Color(0xFF161D1D),
        surface = Color(0xFFFAFDFD),
        onSurface = Color(0xFF161D1D)
    )

    val oceanDark = darkColorScheme(
        primary = Color(0xFF4DDADB),
        onPrimary = Color(0xFF003738),
        primaryContainer = Color(0xFF004F50),
        onPrimaryContainer = Color(0xFF6FF7F8),
        secondary = Color(0xFFB0CCCC),
        onSecondary = Color(0xFF1B3535),
        secondaryContainer = Color(0xFF324B4B),
        onSecondaryContainer = Color(0xFFCCE8E8),
        tertiary = Color(0xFFA6C9E1),
        onTertiary = Color(0xFF0D3449),
        tertiaryContainer = Color(0xFF2D4A61),
        onTertiaryContainer = Color(0xFFCCE5FF),
        background = Color(0xFF0E1515),
        onBackground = Color(0xFFE0E5E5),
        surface = Color(0xFF0E1515),
        onSurface = Color(0xFFE0E5E5)
    )

    // Forest Theme
    val forestLight = lightColorScheme(
        primary = Color(0xFF2E7D32),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFA8F5A8),
        onPrimaryContainer = Color(0xFF002106),
        secondary = Color(0xFF54634A),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFD8E7CD),
        onSecondaryContainer = Color(0xFF121F0E),
        tertiary = Color(0xFF38656A),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFBCEBF1),
        onTertiaryContainer = Color(0xFF002022),
        background = Color(0xFFFCFDF7),
        onBackground = Color(0xFF1A1C18),
        surface = Color(0xFFFCFDF7),
        onSurface = Color(0xFF1A1C18)
    )

    val forestDark = darkColorScheme(
        primary = Color(0xFF8DD88C),
        onPrimary = Color(0xFF003A0B),
        primaryContainer = Color(0xFF005F1A),
        onPrimaryContainer = Color(0xFFA8F5A8),
        secondary = Color(0xFFBCCBB2),
        onSecondary = Color(0xFF273420),
        secondaryContainer = Color(0xFF3E4A35),
        onSecondaryContainer = Color(0xFFD8E7CD),
        tertiary = Color(0xFFA0CFD4),
        onTertiary = Color(0xFF00363A),
        tertiaryContainer = Color(0xFF1E4D52),
        onTertiaryContainer = Color(0xFFBCEBF1),
        background = Color(0xFF10140F),
        onBackground = Color(0xFFE1E3DD),
        surface = Color(0xFF10140F),
        onSurface = Color(0xFFE1E3DD)
    )

    // Sunset Theme
    val sunsetLight = lightColorScheme(
        primary = Color(0xFFD84315),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFDAD6),
        onPrimaryContainer = Color(0xFF3B0C00),
        secondary = Color(0xFF775652),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFFDAD6),
        onSecondaryContainer = Color(0xFF2C1512),
        tertiary = Color(0xFF6B5B2F),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFF4E0A6),
        onTertiaryContainer = Color(0xFF231B00),
        background = Color(0xFFFFF8F6),
        onBackground = Color(0xFF231918),
        surface = Color(0xFFFFF8F6),
        onSurface = Color(0xFF231918)
    )

    val sunsetDark = darkColorScheme(
        primary = Color(0xFFFFB4A8),
        onPrimary = Color(0xFF5D1500),
        primaryContainer = Color(0xFF8B2A0A),
        onPrimaryContainer = Color(0xFFFFDAD6),
        secondary = Color(0xFFE7BDB8),
        onSecondary = Color(0xFF442925),
        secondaryContainer = Color(0xFF5D3F3B),
        onSecondaryContainer = Color(0xFFFFDAD6),
        tertiary = Color(0xFFD7C48C),
        onTertiary = Color(0xFF3A2F05),
        tertiaryContainer = Color(0xFF52451A),
        onTertiaryContainer = Color(0xFFF4E0A6),
        background = Color(0xFF1A0F0D),
        onBackground = Color(0xFFF0DED9),
        surface = Color(0xFF1A0F0D),
        onSurface = Color(0xFFF0DED9)
    )

    // Purple Theme
    val purpleLight = lightColorScheme(
        primary = Color(0xFF7C4DFF),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE8DDFF),
        onPrimaryContainer = Color(0xFF2A0054),
        secondary = Color(0xFF6B5B95),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF2EFFF),
        onSecondaryContainer = Color(0xFF251A43),
        tertiary = Color(0xFF8B5000),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFDCC2),
        onTertiaryContainer = Color(0xFF2C1600),
        background = Color(0xFFFFFBFE),
        onBackground = Color(0xFF1C1B20),
        surface = Color(0xFFFFFBFE),
        onSurface = Color(0xFF1C1B20)
    )

    val purpleDark = darkColorScheme(
        primary = Color(0xFFD0BCFF),
        onPrimary = Color(0xFF3F1A73),
        primaryContainer = Color(0xFF5A3A8A),
        onPrimaryContainer = Color(0xFFE8DDFF),
        secondary = Color(0xFFD6C3FF),
        onSecondary = Color(0xFF3B2F5A),
        secondaryContainer = Color(0xFF524572),
        onSecondaryContainer = Color(0xFFF2EFFF),
        tertiary = Color(0xFFFFB77A),
        onTertiary = Color(0xFF462800),
        tertiaryContainer = Color(0xFF653B00),
        onTertiaryContainer = Color(0xFFFFDCC2),
        background = Color(0xFF141218),
        onBackground = Color(0xFFE6E0E9),
        surface = Color(0xFF141218),
        onSurface = Color(0xFFE6E0E9)
    )

    // Minimal Theme
    val minimalLight = lightColorScheme(
        primary = Color(0xFF424242),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE0E0E0),
        onPrimaryContainer = Color(0xFF212121),
        secondary = Color(0xFF616161),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF5F5F5),
        onSecondaryContainer = Color(0xFF1C1C1C),
        tertiary = Color(0xFF757575),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFAFAFA),
        onTertiaryContainer = Color(0xFF1C1C1C),
        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF1C1C1C),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF1C1C1C)
    )

    val minimalDark = darkColorScheme(
        primary = Color(0xFFE0E0E0),
        onPrimary = Color(0xFF212121),
        primaryContainer = Color(0xFF424242),
        onPrimaryContainer = Color(0xFFE0E0E0),
        secondary = Color(0xFFBDBDBD),
        onSecondary = Color(0xFF1C1C1C),
        secondaryContainer = Color(0xFF424242),
        onSecondaryContainer = Color(0xFFF5F5F5),
        tertiary = Color(0xFF9E9E9E),
        onTertiary = Color(0xFF1C1C1C),
        tertiaryContainer = Color(0xFF424242),
        onTertiaryContainer = Color(0xFFFAFAFA),
        background = Color(0xFF121212),
        onBackground = Color(0xFFE0E0E0),
        surface = Color(0xFF121212),
        onSurface = Color(0xFFE0E0E0)
    )

    /**
     * Get the appropriate color scheme based on theme mode and custom theme
     */
    fun getColorScheme(themeMode: ThemeMode, customTheme: CustomTheme, isDarkMode: Boolean): ColorScheme {
        val isDark = when (themeMode) {
            ThemeMode.LIGHT -> false
            ThemeMode.DARK -> true
            ThemeMode.AUTO -> isDarkMode
        }

        return when (customTheme) {
            CustomTheme.DEFAULT -> if (isDark) defaultDark else defaultLight
            CustomTheme.OCEAN -> if (isDark) oceanDark else oceanLight
            CustomTheme.FOREST -> if (isDark) forestDark else forestLight
            CustomTheme.SUNSET -> if (isDark) sunsetDark else sunsetLight
            CustomTheme.PURPLE -> if (isDark) purpleDark else purpleLight
            CustomTheme.MINIMAL -> if (isDark) minimalDark else minimalLight
        }
    }
}

