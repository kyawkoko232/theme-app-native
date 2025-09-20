# Theme Choose App

A modern Android app built with Jetpack Compose, Material 3, and proper state management using ViewModel + StateFlow. This app demonstrates a comprehensive theme system with multiple predefined themes and theme modes.

## Features

### Theme Modes
- **Light Mode**: Always uses light theme
- **Dark Mode**: Always uses dark theme  
- **Auto Mode**: Follows system dark mode setting

### Custom Themes
- **Default**: Material 3 default colors
- **Ocean**: Blue and teal color scheme
- **Forest**: Green and nature-inspired colors
- **Sunset**: Orange and warm colors
- **Purple**: Purple and violet tones
- **Minimal**: Grayscale minimal design

### Architecture
- **ViewModel + StateFlow**: Reactive state management
- **Material 3**: Modern Material Design components
- **Jetpack Compose**: Declarative UI framework
- **ColorScheme**: Dynamic theming system

## Project Structure

```
app/src/main/java/com/example/themeappnative/
├── theme/
│   ├── ThemeMode.kt          # Theme mode enums and data classes
│   ├── ColorSchemes.kt       # Predefined color schemes
│   ├── ThemeViewModel.kt     # State management with StateFlow
│   └── AppTheme.kt          # Compose theme wrapper
├── ui/
│   ├── ThemeSelectionScreen.kt  # Theme selection UI
│   └── DemoScreen.kt           # Demo screen showing theme effects
└── MainActivity.kt             # Main activity with Compose setup
```

## How It Works

### 1. Theme State Management
The `ThemeViewModel` manages the current theme state using StateFlow:

```kotlin
data class ThemeState(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val customTheme: CustomTheme = CustomTheme.DEFAULT,
    val isDarkMode: Boolean = false
)
```

### 2. Color Scheme System
Each custom theme has both light and dark variants defined in `ColorSchemes.kt`:

```kotlin
val oceanLight = lightColorScheme(/* colors */)
val oceanDark = darkColorScheme(/* colors */)
```

### 3. Dynamic Theme Application
The `AppTheme` composable applies the appropriate color scheme based on the current state:

```kotlin
@Composable
fun AppTheme(
    themeViewModel: ThemeViewModel,
    content: @Composable () -> Unit
) {
    val themeState by themeViewModel.themeState.collectAsState()
    val colorScheme = ColorSchemes.getColorScheme(
        themeMode = themeState.themeMode,
        customTheme = themeState.customTheme,
        isDarkMode = themeState.isDarkMode
    )
    
    MaterialTheme(colorScheme = colorScheme, content = content)
}
```

### 4. Theme Selection UI
The app provides an intuitive interface for selecting:
- Theme mode (Light/Dark/Auto)
- Custom theme variant
- Live preview of theme changes

## Usage

### Adding New Themes
1. Add new theme to `CustomTheme` enum
2. Define light and dark color schemes in `ColorSchemes.kt`
3. Update `getColorScheme()` function to include new theme

### Using in Your App
```kotlin
@Composable
fun YourScreen(themeViewModel: ThemeViewModel) {
    AppTheme(themeViewModel = themeViewModel) {
        // Your content here
        // Colors will automatically adapt to selected theme
    }
}
```

### State Management
```kotlin
// Update theme mode
themeViewModel.updateThemeMode(ThemeMode.DARK)

// Update custom theme
themeViewModel.updateCustomTheme(CustomTheme.OCEAN)

// Reset to default
themeViewModel.resetToDefault()
```

## Dependencies

- **Jetpack Compose BOM**: 2024.12.01
- **Material 3**: Latest version
- **Lifecycle ViewModel**: 2.8.7
- **Activity Compose**: 1.9.3

## Building the App

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build and run on device/emulator

## Features Demonstrated

- ✅ Reactive state management with StateFlow
- ✅ Material 3 theming system
- ✅ Dynamic color schemes
- ✅ System dark mode detection
- ✅ Theme persistence
- ✅ Live theme preview
- ✅ Modern Compose UI
- ✅ Clean architecture

This app serves as a complete example of implementing a professional theme system in Android using modern tools and best practices.

