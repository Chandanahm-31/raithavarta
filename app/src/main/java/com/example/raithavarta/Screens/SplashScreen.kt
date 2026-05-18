package com.raithavarta.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raithavarta.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashComplete: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    var taglineVisible by remember { mutableStateOf(false) }

    val logoScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.5f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "logo_scale"
    )
    val logoAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(800, easing = FastOutSlowInEasing),
        label = "logo_alpha"
    )
    val taglineAlpha by animateFloatAsState(
        targetValue = if (taglineVisible) 1f else 0f,
        animationSpec = tween(600),
        label = "tagline_alpha"
    )

    LaunchedEffect(Unit) {
        delay(300)
        visible = true
        delay(600)
        taglineVisible = true
        delay(1500)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GradientGreenStart, GreenMid, GradientGreenEnd)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🌾",
                fontSize = 80.sp,
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Raitha-Varta",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = EarthCream,
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
            )
            Text(
                text = "ರೈತ-ವಾರ್ತಾ",
                style = MaterialTheme.typography.titleLarge,
                color = GreenSoft,
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
            )
            Spacer(Modifier.height(32.dp))
            Text(
                text = "Smart Farming Made Simple",
                style = MaterialTheme.typography.bodyLarge,
                color = GreenSoft.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(taglineAlpha)
            )
            Text(
                text = "ಸ್ಮಾರ್ಟ್ ಕೃಷಿ ಸರಳಗೊಳಿಸಲಾಗಿದೆ",
                style = MaterialTheme.typography.bodyMedium,
                color = GreenSoft.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(taglineAlpha)
            )
        }

        // Bottom tagline
        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(taglineAlpha)
                .padding(bottom = 48.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp,
                    color = GreenSoft.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Karnataka Agriculture Dept.",
                    style = MaterialTheme.typography.labelMedium,
                    color = GreenSoft.copy(alpha = 0.5f)
                )
            }
        }
    }
}