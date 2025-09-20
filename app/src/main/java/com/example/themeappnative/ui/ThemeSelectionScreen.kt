package com.example.themeappnative.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.themeappnative.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeSelectionScreen(
    themeViewModel: ThemeViewModel = viewModel(),
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit = {}
) {
    val themeState by themeViewModel.themeState.collectAsState()
    
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Theme Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { themeViewModel.resetToDefault() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset to default")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                ThemeModeSection(
                    selectedMode = themeState.themeMode,
                    onModeSelected = { themeViewModel.updateThemeMode(it) }
                )
            }
            
            item {
                CustomThemeSection(
                    selectedTheme = themeState.customTheme,
                    onThemeSelected = { themeViewModel.updateCustomTheme(it) }
                )
            }
            
            item {
                ThemePreviewSection(
                    themeMode = themeState.themeMode,
                    customTheme = themeState.customTheme,
                    isDarkMode = themeState.isDarkMode
                )
            }
        }
    }
}

@Composable
fun ThemeModeSection(
    selectedMode: ThemeMode,
    onModeSelected: (ThemeMode) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Theme Mode",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(ThemeMode.values()) { mode ->
                    ThemeModeCard(
                        mode = mode,
                        isSelected = mode == selectedMode,
                        onClick = { onModeSelected(mode) }
                    )
                }
            }
        }
    }
}

@Composable
fun ThemeModeCard(
    mode: ThemeMode,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val (icon, title, description) = when (mode) {
        ThemeMode.LIGHT -> Triple(Icons.Default.LightMode, "Light", "Always light theme")
        ThemeMode.DARK -> Triple(Icons.Default.DarkMode, "Dark", "Always dark theme")
        ThemeMode.AUTO -> Triple(Icons.Default.Settings, "Auto", "Follow system setting")
    }
    
    Card(
        modifier = Modifier
            .width(120.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        ),
        border = if (isSelected) CardDefaults.outlinedCardBorder().copy(
            brush = null,
            width = 2.dp
        ) else null
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(32.dp),
                tint = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                else MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun CustomThemeSection(
    selectedTheme: CustomTheme,
    onThemeSelected: (CustomTheme) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Custom Themes",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(CustomTheme.values()) { theme ->
                    CustomThemeCard(
                        theme = theme,
                        isSelected = theme == selectedTheme,
                        onClick = { onThemeSelected(theme) }
                    )
                }
            }
        }
    }
}

@Composable
fun CustomThemeCard(
    theme: CustomTheme,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val (title, colors) = when (theme) {
        CustomTheme.DEFAULT -> "Default" to listOf(
            Color(0xFF6750A4),
            Color(0xFF625B71),
            Color(0xFF7D5260)
        )
        CustomTheme.OCEAN -> "Ocean" to listOf(
            Color(0xFF006A6B),
            Color(0xFF4A6363),
            Color(0xFF456179)
        )
        CustomTheme.FOREST -> "Forest" to listOf(
            Color(0xFF2E7D32),
            Color(0xFF54634A),
            Color(0xFF38656A)
        )
        CustomTheme.SUNSET -> "Sunset" to listOf(
            Color(0xFFD84315),
            Color(0xFF775652),
            Color(0xFF6B5B2F)
        )
        CustomTheme.PURPLE -> "Purple" to listOf(
            Color(0xFF7C4DFF),
            Color(0xFF6B5B95),
            Color(0xFF8B5000)
        )
        CustomTheme.MINIMAL -> "Minimal" to listOf(
            Color(0xFF424242),
            Color(0xFF616161),
            Color(0xFF757575)
        )
    }
    
    Card(
        modifier = Modifier
            .width(120.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        ),
        border = if (isSelected) CardDefaults.outlinedCardBorder().copy(
            brush = null,
            width = 2.dp
        ) else null
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Color preview
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                colors.forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(color)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ThemePreviewSection(
    themeMode: ThemeMode,
    customTheme: CustomTheme,
    isDarkMode: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Preview",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            // Preview content
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Sample text
                Text(
                    text = "Sample Text",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "This is how your app will look with the selected theme.",
                    style = MaterialTheme.typography.bodyLarge
                )
                
                // Sample buttons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = {}) {
                        Text("Primary Button")
                    }
                    OutlinedButton(onClick = {}) {
                        Text("Secondary Button")
                    }
                }
                
                // Sample card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Sample Card",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "This card shows how surface colors will appear.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}
