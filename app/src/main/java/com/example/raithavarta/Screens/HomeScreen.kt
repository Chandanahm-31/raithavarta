package com.raithavarta.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.raithavarta.components.*
import com.raithavarta.model.FarmingTip
import com.raithavarta.navigation.Screen
import com.raithavarta.ui.theme.*
import com.raithavarta.viewmodel.MainViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    navController: NavHostController
) {
    val prefs by viewModel.userPreferences.collectAsState()
    val allTips by viewModel.allTips.collectAsState()
    val weather by viewModel.weatherData.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()

    var contentVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(100); contentVisible = true }

    val categories = listOf("All", "Paddy", "Tomato", "Coconut", "Onion", "Ragi")
    val categoryEmojis = mapOf(
        "All" to "🌾", "Paddy" to "🌾", "Tomato" to "🍅",
        "Coconut" to "🥥", "Onion" to "🧅", "Ragi" to "🌱"
    )
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val filteredTips by viewModel.filteredTips.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        },
        containerColor = Color.Transparent
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Header
            item {
                AnimatedVisibility(
                    visible = contentVisible,
                    enter = fadeIn() + slideInVertically { -40 }
                ) {
                    HomeHeader(
                        userName = prefs.userName.ifBlank { "Farmer" },
                        onVoiceClick = { navController.navigate(Screen.Voice.route) },
                        onNotificationClick = {}
                    )
                }
            }

            // Search Bar
            item {
                AnimatedVisibility(
                    visible = contentVisible,
                    enter = fadeIn(initialAlpha = 0f) + expandVertically()
                ) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = viewModel::setSearchQuery,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
            }

            // Search Results
            if (searchQuery.isNotBlank() && searchResults.isNotEmpty()) {
                item {
                    Text(
                        "Search Results",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
                items(searchResults, key = { it.id }) { tip ->
                    CompactTipCard(
                        tip = tip,
                        isKannada = prefs.isKannada,
                        onFavorite = { viewModel.toggleFavorite(it) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            } else {
                // Weather Card
                item {
                    AnimatedVisibility(visible = contentVisible, enter = fadeIn() + slideInVertically { 40 }) {
                        WeatherSummaryCard(
                            weather = weather,
                            isKannada = prefs.isKannada,
                            onClick = { navController.navigate(Screen.Weather.route) },
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }
                }

                // Quick Actions
                item {
                    AnimatedVisibility(visible = contentVisible, enter = fadeIn() + slideInVertically { 60 }) {
                        QuickActionsRow(
                            onTipsClick = { navController.navigate(Screen.Tips.route) },
                            onDiseaseClick = { navController.navigate(Screen.Disease.route) },
                            onFavoritesClick = { navController.navigate(Screen.Favorites.route) },
                            onWeatherClick = { navController.navigate(Screen.Weather.route) }
                        )
                    }
                }

                // Categories
                item {
                    SectionHeader(
                        title = if (prefs.isKannada) "ಬೆಳೆ ವಿಭಾಗಗಳು" else "Crop Categories",
                        onSeeAll = { navController.navigate(Screen.Tips.route) }
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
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
                    Spacer(Modifier.height(8.dp))
                }

                // Tips for selected category
                item {
                    SectionHeader(
                        title = if (prefs.isKannada) "ಇಂದಿನ ಸಲಹೆಗಳು" else "Today's Tips",
                        onSeeAll = { navController.navigate(Screen.Tips.route) }
                    )
                }

                items(filteredTips.take(4), key = { it.id }) { tip ->
                    var itemVisible by remember { mutableStateOf(false) }
                    LaunchedEffect(tip.id) { delay(100); itemVisible = true }
                    AnimatedVisibility(
                        visible = itemVisible,
                        enter = fadeIn() + slideInHorizontally { 60 }
                    ) {
                        CompactTipCard(
                            tip = tip,
                            isKannada = prefs.isKannada,
                            onFavorite = { viewModel.toggleFavorite(it) },
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                }

                if (filteredTips.size > 4) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            OutlinedButton(
                                onClick = { navController.navigate(Screen.Tips.route) },
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("View All Tips")
                                Spacer(Modifier.width(8.dp))
                                Icon(Icons.Default.ArrowForward, contentDescription = null, Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeHeader(
    userName: String,
    onVoiceClick: () -> Unit,
    onNotificationClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GradientGreenStart, MaterialTheme.colorScheme.background),
                    startY = 0f,
                    endY = Float.POSITIVE_INFINITY
                )
            )
            .padding(20.dp)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ನಮಸ್ಕಾರ 🙏",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GreenSoft.copy(0.9f)
                )
                Text(
                    text = userName,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = EarthCream
                )
                Text(
                    text = "What's growing today?",
                    style = MaterialTheme.typography.bodySmall,
                    color = GreenSoft.copy(0.7f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = onVoiceClick,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(GreenMid.copy(0.5f))
                ) {
                    Icon(Icons.Default.Mic, "Voice", tint = EarthCream)
                }
                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(GreenMid.copy(0.5f))
                ) {
                    Icon(Icons.Default.Notifications, "Notifications", tint = EarthCream)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = {
            Text(
                "Search crops, tips, diseases...",
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.6f)
            )
        },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant)
        },
        trailingIcon = if (query.isNotEmpty()) {
            {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Default.Clear, "Clear")
                }
            }
        } else null,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        singleLine = true
    )
}

@Composable
fun WeatherSummaryCard(
    weather: com.raithavarta.model.WeatherData,
    isKannada: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(GradientSkyStart, GradientSkyEnd)
                    )
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = if (isKannada) "ಇಂದಿನ ಹವಾಮಾನ" else "Today's Weather",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(0.8f)
                    )
                    Text(
                        text = "${weather.temperature}°C",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = if (isKannada) weather.conditionKannada else weather.condition,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(0.9f)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        WeatherStat("💧", "${weather.humidity}%")
                        WeatherStat("🌬️", "${weather.windSpeed}km/h")
                        WeatherStat("🌧️", "${weather.rainProbability}%")
                    }
                }
                Text(text = weather.weatherIcon, fontSize = 64.sp)
            }
        }
    }
}

@Composable
fun WeatherStat(icon: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(icon, fontSize = 14.sp)
        Spacer(Modifier.width(4.dp))
        Text(value, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(0.9f))
    }
}

@Composable
fun QuickActionsRow(
    onTipsClick: () -> Unit,
    onDiseaseClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onWeatherClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        QuickActionCard("🌱", "Tips", onTipsClick, Modifier.weight(1f))
        QuickActionCard("🔬", "Disease", onDiseaseClick, Modifier.weight(1f))
        QuickActionCard("⭐", "Favorites", onFavoritesClick, Modifier.weight(1f))
        QuickActionCard("☁️", "Weather", onWeatherClick, Modifier.weight(1f))
    }
}

@Composable
fun QuickActionCard(
    emoji: String,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(
        modifier = modifier,
        onClick = onClick,
        cornerRadius = 16.dp
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(emoji, fontSize = 28.sp)
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun CompactTipCard(
    tip: FarmingTip,
    isKannada: Boolean,
    onFavorite: (FarmingTip) -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 16.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Emoji/Color indicator
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(tip.gradientStart),
                                Color(tip.gradientEnd)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(tip.imageEmoji, fontSize = 28.sp)
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isKannada) tip.cropNameKannada else tip.cropName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isKannada) tip.tipTitleKannada else tip.tipTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2
                )
                Text(
                    text = if (isKannada) tip.tipContentKannada else tip.tipContent,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }

            IconButton(onClick = { onFavorite(tip) }) {
                Icon(
                    imageVector = if (tip.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (tip.isFavorite) Color(0xFFE05A5A) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun BottomNavBar(navController: NavHostController) {
    val currentRoute = navController.currentBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        listOf(
            Triple(Screen.Home.route, Icons.Default.Home, "Home"),
            Triple(Screen.Tips.route, Icons.Default.Lightbulb, "Tips"),
            Triple(Screen.Favorites.route, Icons.Default.Favorite, "Saved"),
            Triple(Screen.Settings.route, Icons.Default.Settings, "Settings")
        ).forEach { (route, icon, label) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = {
                    navController.navigate(route) {
                        popUpTo(Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}