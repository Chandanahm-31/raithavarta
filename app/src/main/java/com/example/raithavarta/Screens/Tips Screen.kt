package com.raithavarta.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.*
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.raithavarta.components.*
import com.raithavarta.model.FarmingTip
import com.raithavarta.ui.theme.*
import com.raithavarta.viewmodel.MainViewModel
import kotlin.math.abs

@Composable
fun TipsScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val prefs by viewModel.userPreferences.collectAsState()
    val filteredTips by viewModel.filteredTips.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val isSpeaking by viewModel.isSpeaking.collectAsState()

    val categories = listOf("All", "Paddy", "Tomato", "Coconut", "Onion", "Ragi")
    val categoryEmojis = mapOf(
        "All" to "🌾", "Paddy" to "🌾", "Tomato" to "🍅",
        "Coconut" to "🥥", "Onion" to "🧅", "Ragi" to "🌱"
    )

    var currentIndex by remember { mutableStateOf(0) }

    LaunchedEffect(filteredTips) { currentIndex = 0 }

    Scaffold(
        topBar = {
            TopAppBarWithBack(
                title = if (prefs.isKannada) "ಕೃಷಿ ಸಲಹೆಗಳು" else "Farming Tips",
                onBack = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Category Filter
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { cat ->
                    CategoryChip(
                        label = cat,
                        isSelected = selectedCategory == cat,
                        onClick = { viewModel.setCategory(cat) },
                        emoji = categoryEmojis[cat] ?: ""
                    )
                }
            }

            if (filteredTips.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🌿", fontSize = 64.sp)
                        Spacer(Modifier.height(16.dp))
                        Text(
                            "No tips available",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                // Counter
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${currentIndex + 1} / ${filteredTips.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        if (prefs.isKannada) "← ಸ್ವೈಪ್ ಮಾಡಿ →" else "← Swipe to explore →",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.7f)
                    )
                }

                // Swipeable Card Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Stack peek (next card behind)
                    if (currentIndex + 1 < filteredTips.size) {
                        TipCard(
                            tip = filteredTips[currentIndex + 1],
                            isKannada = prefs.isKannada,
                            isSpeaking = false,
                            onFavorite = {},
                            onSpeak = {},
                            onShare = {},
                            modifier = Modifier
                                .fillMaxSize()
                                .scale(0.93f)
                                .alpha(0.5f)
                                .offset(y = 20.dp)
                        )
                    }

                    // Main card
                    val tip = filteredTips[currentIndex]
                    SwipeableTipCard(
                        tip = tip,
                        isKannada = prefs.isKannada,
                        isSpeaking = isSpeaking,
                        onFavorite = { viewModel.toggleFavorite(it) },
                        onSpeak = {
                            val text = if (prefs.isKannada) tip.tipContentKannada else tip.tipContent
                            viewModel.speakText(text, prefs.isKannada)
                        },
                        onShare = {},
                        onSwipeLeft = {
                            if (currentIndex < filteredTips.size - 1) currentIndex++
                        },
                        onSwipeRight = {
                            if (currentIndex > 0) currentIndex--
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Navigation Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FilledTonalButton(
                        onClick = { if (currentIndex > 0) currentIndex-- },
                        enabled = currentIndex > 0,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.ArrowBack, null)
                        Spacer(Modifier.width(4.dp))
                        Text("Prev")
                    }
                    FilledTonalButton(
                        onClick = { if (currentIndex < filteredTips.size - 1) currentIndex++ },
                        enabled = currentIndex < filteredTips.size - 1,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Next")
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.Default.ArrowForward, null)
                    }
                }
            }
        }
    }
}

@Composable
fun SwipeableTipCard(
    tip: FarmingTip,
    isKannada: Boolean,
    isSpeaking: Boolean,
    onFavorite: (FarmingTip) -> Unit,
    onSpeak: () -> Unit,
    onShare: () -> Unit,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    modifier: Modifier = Modifier
) {
    var offsetX by remember { mutableStateOf(0f) }
    val animatedOffset by animateFloatAsState(
        targetValue = offsetX,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "swipe_offset"
    )

    TipCard(
        tip = tip,
        isKannada = isKannada,
        isSpeaking = isSpeaking,
        onFavorite = onFavorite,
        onSpeak = onSpeak,
        onShare = onShare,
        modifier = modifier
            .offset(x = animatedOffset.dp)
            .rotate(animatedOffset * 0.02f)
            .pointerInput(tip.id) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        when {
                            offsetX < -80f -> { onSwipeLeft(); offsetX = 0f }
                            offsetX > 80f -> { onSwipeRight(); offsetX = 0f }
                            else -> offsetX = 0f
                        }
                    },
                    onHorizontalDrag = { _, dragAmount -> offsetX += dragAmount * 0.3f }
                )
            }
    )
}

@Composable
fun TipCard(
    tip: FarmingTip,
    isKannada: Boolean,
    isSpeaking: Boolean,
    onFavorite: (FarmingTip) -> Unit,
    onSpeak: () -> Unit,
    onShare: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(tip.gradientStart), Color(tip.gradientEnd))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top section
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(0.2f))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (isKannada) tip.cropNameKannada else tip.cropName,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = tip.season,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(0.7f)
                    )
                }

                Text(
                    text = tip.imageEmoji,
                    fontSize = 72.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            // Middle — Content
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isKannada) tip.tipTitleKannada else tip.tipTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                HorizontalDivider(color = Color.White.copy(0.3f), thickness = 1.dp)
                Text(
                    text = if (isKannada) tip.tipContentKannada else tip.tipContent,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(0.92f),
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp
                )
            }

            // Bottom actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TipActionButton(
                    icon = if (tip.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    label = if (tip.isFavorite) "Saved" else "Save",
                    tint = if (tip.isFavorite) Color(0xFFFF6B6B) else Color.White,
                    onClick = { onFavorite(tip) }
                )
                TipActionButton(
                    icon = if (isSpeaking) Icons.Default.StopCircle else Icons.Default.VolumeUp,
                    label = if (isSpeaking) "Stop" else "Listen",
                    tint = if (isSpeaking) Color(0xFFFFD93D) else Color.White,
                    onClick = onSpeak
                )
                TipActionButton(
                    icon = Icons.Default.Share,
                    label = "Share",
                    tint = Color.White,
                    onClick = onShare
                )
            }
        }
    }
}

@Composable
fun TipActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(0.2f))
                .size(48.dp)
        ) {
            Icon(icon, contentDescription = label, tint = tint)
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(0.8f))
    }
}