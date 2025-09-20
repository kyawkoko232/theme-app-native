package com.example.themeappnative.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.themeappnative.theme.ThemeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScreen(
    themeViewModel: ThemeViewModel = viewModel(),
    onNavigateToSettings: () -> Unit
) {
    val themeState by themeViewModel.themeState.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Theme Demo") },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Theme Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Demo action */ }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Current Theme",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Mode: ${themeState.themeMode.name}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "Custom Theme: ${themeState.customTheme.name}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "Is Dark: ${themeState.isDarkMode}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            item {
                Text(
                    text = "Sample Content",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            item {
                Text(
                    text = "This is a sample screen to demonstrate how the theme system works. " +
                            "The colors, typography, and overall appearance will change based on " +
                            "your selected theme mode and custom theme variant.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = {}) {
                        Text("Primary Button")
                    }
                    OutlinedButton(onClick = {}) {
                        Text("Secondary Button")
                    }
                    TextButton(onClick = {}) {
                        Text("Text Button")
                    }
                }
            }
            
            item {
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
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "This card demonstrates surface colors and how they adapt to different themes.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            
            item {
                Text(
                    text = "Sample List",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            
            val sampleItems = listOf(
                "Item 1" to Icons.Default.Star,
                "Item 2" to Icons.Default.Favorite,
                "Item 3" to Icons.Default.Share,
                "Item 4" to Icons.Default.Bookmark,
                "Item 5" to Icons.Default.Info
            )
            
            items(sampleItems) { (title, icon) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { /* Handle click */ }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = title,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}
