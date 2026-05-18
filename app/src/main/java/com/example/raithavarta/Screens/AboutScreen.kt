package com.raithavarta.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raithavarta.components.TopAppBarWithBack
import com.raithavarta.ui.theme.*

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = { TopAppBarWithBack(title = "About", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Brush.linearGradient(listOf(GradientGreenStart, GradientGreenEnd))),
                contentAlignment = Alignment.Center
            ) {
                Text("🌾", fontSize = 56.sp)
            }

            Text("Raitha-Varta", style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Text("ರೈತ-ವಾರ್ತಾ", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary)

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("About the App", style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold)
                    Text(
                        "Raitha-Varta is a smart farming companion app built for Karnataka farmers. " +
                                "It provides easy-to-understand agricultural guidance through swipeable visual cards, " +
                                "available in both English and Kannada.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("App Info", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    AboutInfoRow("📦 Version", "1.0.0")
                    AboutInfoRow("🏛️ Organization", "Karnataka Dept. of Agriculture")
                    AboutInfoRow("📱 Platform", "Android 8.0+")
                    AboutInfoRow("🌐 Language", "English & ಕನ್ನಡ")
                    AboutInfoRow("💾 Offline", "Full offline support")
                }
            }
        }
    }
}

@Composable
fun AboutInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium)
    }
}