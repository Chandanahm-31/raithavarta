package com.raithavarta.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.raithavarta.components.*
import com.raithavarta.model.WeatherData
import com.raithavarta.ui.theme.*
import com.raithavarta.viewmodel.MainViewModel

@Composable
fun WeatherScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val prefs by viewModel.userPreferences.collectAsState()
    val weather by viewModel.weatherData.collectAsState()

    Scaffold(
        topBar = {
            TopAppBarWithBack(
                title = if (prefs.isKannada) "ಹವಾಮಾನ" else "Weather",
                onBack = onBack
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(GradientSkyStart, Color(0xFF1A3A5C), MaterialTheme.colorScheme.background)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Main Weather Display
                WeatherMainCard(weather = weather, isKannada = prefs.isKannada)

                // Stats Grid
                WeatherStatsGrid(weather = weather, isKannada = prefs.isKannada)

                // Farming Advice
                FarmingAdviceCard(weather = weather, isKannada = prefs.isKannada)

                // Daily Forecast Mock
                DailyForecastCard(isKannada = prefs.isKannada)
            }
        }
    }
}

@Composable
fun WeatherMainCard(weather: WeatherData, isKannada: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = weather.location,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White.copy(0.8f)
        )
        Text(
            text = weather.weatherIcon,
            fontSize = 80.sp
        )
        Text(
            text = "${weather.temperature}°C",
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = if (isKannada) weather.conditionKannada else weather.condition,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White.copy(0.9f)
        )
        Text(
            text = "Feels like ${weather.feelsLike}°C",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(0.7f)
        )
    }
}

@Composable
fun WeatherStatsGrid(weather: WeatherData, isKannada: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        WeatherStatCard("💧", if (isKannada) "ಆರ್ದ್ರತೆ" else "Humidity",
            "${weather.humidity}%", Modifier.weight(1f))
        WeatherStatCard("🌬️", if (isKannada) "ಗಾಳಿ" else "Wind",
            "${weather.windSpeed} km/h", Modifier.weight(1f))
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        WeatherStatCard("🌧️", if (isKannada) "ಮಳೆ ಸಾಧ್ಯತೆ" else "Rain Chance",
            "${weather.rainProbability}%", Modifier.weight(1f))
        WeatherStatCard("☀️", if (isKannada) "UV ಸೂಚ್ಯಂಕ" else "UV Index",
            "Moderate", Modifier.weight(1f))
    }
}

@Composable
fun WeatherStatCard(icon: String, label: String, value: String, modifier: Modifier = Modifier) {
    PremiumCard(modifier = modifier, cornerRadius = 16.dp) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White.copy(0.08f))
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(icon, fontSize = 24.sp)
                Text(value, style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(label, style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun FarmingAdviceCard(weather: WeatherData, isKannada: Boolean) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(GreenDark.copy(0.6f), GreenMid.copy(0.4f))))
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🌾", fontSize = 24.sp)
                    Text(
                        if (isKannada) "ಕೃಷಿ ಸಲಹೆ" else "Farming Advice",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    if (isKannada) weather.farmingAdviceKannada else weather.farmingAdvice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(0.9f)
                )
            }
        }
    }
}

@Composable
fun DailyForecastCard(isKannada: Boolean) {
    val forecast = listOf(
        Triple("Mon", "🌤️", "32°C"),
        Triple("Tue", "🌧️", "27°C"),
        Triple("Wed", "⛅", "29°C"),
        Triple("Thu", "☀️", "34°C"),
        Triple("Fri", "🌦️", "26°C"),
        Triple("Sat", "☀️", "35°C"),
        Triple("Sun", "⛅", "30°C")
    )

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                if (isKannada) "7-ದಿನ ಮುನ್ಸೂಚನೆ" else "7-Day Forecast",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                forecast.forEach { (day, icon, temp) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(day, style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(icon, fontSize = 22.sp)
                        Text(temp, style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}