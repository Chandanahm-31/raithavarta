package com.raithavarta.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raithavarta.components.*
import com.raithavarta.viewmodel.MainViewModel

@Composable
fun FavoritesScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val prefs by viewModel.userPreferences.collectAsState()
    val favorites by viewModel.favoriteTips.collectAsState()

    Scaffold(
        topBar = {
            TopAppBarWithBack(
                title = if (prefs.isKannada) "ಮೆಚ್ಚಿನ ಸಲಹೆಗಳು" else "Saved Tips",
                onBack = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("⭐", fontSize = 64.sp)
                    Spacer(Modifier.height(16.dp))
                    Text(
                        if (prefs.isKannada) "ಮೆಚ್ಚಿನ ಸಲಹೆಗಳಿಲ್ಲ" else "No saved tips yet",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "Save tips from the Tips screen",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.7f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        "${favorites.size} saved tips",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Medium
                    )
                }
                items(favorites, key = { it.id }) { tip ->
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInHorizontally()
                    ) {
                        CompactTipCard(
                            tip = tip,
                            isKannada = prefs.isKannada,
                            onFavorite = { viewModel.toggleFavorite(it) }
                        )
                    }
                }
            }
        }
    }
}