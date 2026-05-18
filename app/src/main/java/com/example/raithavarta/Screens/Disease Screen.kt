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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.raithavarta.components.*
import com.raithavarta.repository.CropDiseaseItem
import com.raithavarta.repository.TipDataSource
import com.raithavarta.ui.theme.*
import com.raithavarta.viewmodel.MainViewModel
import kotlinx.coroutines.delay

@Composable
fun DiseaseScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val prefs by viewModel.userPreferences.collectAsState()
    var isAnalyzing by remember { mutableStateOf(false) }
    var analysisComplete by remember { mutableStateOf(false) }
    var selectedDisease by remember { mutableStateOf<CropDiseaseItem?>(null) }
    val diseases = TipDataSource.getMockDiseases()

    val progress by animateFloatAsState(
        targetValue = if (isAnalyzing) 1f else 0f,
        animationSpec = tween(2500, easing = LinearEasing),
        label = "progress"
    )

    LaunchedEffect(isAnalyzing) {
        if (isAnalyzing) {
            delay(2600)
            selectedDisease = diseases.random()
            isAnalyzing = false
            analysisComplete = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBarWithBack(
                title = if (prefs.isKannada) "ರೋಗ ಸಹಾಯಕ" else "Disease Assistant",
                onBack = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Upload Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(GradientGreenStart.copy(alpha = 0.3f), GreenMid.copy(alpha = 0.1f))
                        )
                    )
                    .border(
                        2.dp,
                        MaterialTheme.colorScheme.primary.copy(0.4f),
                        RoundedCornerShape(24.dp)
                    )
                    .clickable {
                        if (!isAnalyzing) {
                            isAnalyzing = true
                            analysisComplete = false
                            selectedDisease = null
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = isAnalyzing,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "upload_content"
                ) { analyzing ->
                    if (analyzing) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            CircularProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.size(64.dp),
                                color = MaterialTheme.colorScheme.primary,
                                strokeWidth = 4.dp
                            )
                            Text(
                                "🔬 Analyzing crop image...",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                "AI is identifying disease patterns",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("📸", fontSize = 48.sp)
                            Text(
                                if (prefs.isKannada) "ಬೆಳೆ ಫೋಟೊ ಅಪ್ಲೋಡ್ ಮಾಡಿ" else "Upload Crop Photo",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                "Tap to simulate AI disease detection",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Disease Result
            AnimatedVisibility(
                visible = analysisComplete && selectedDisease != null,
                enter = fadeIn() + expandVertically()
            ) {
                selectedDisease?.let { disease ->
                    DiseaseResultCard(disease = disease, isKannada = prefs.isKannada)
                }
            }

            // Common Diseases List
            Text(
                text = if (prefs.isKannada) "ಸಾಮಾನ್ಯ ರೋಗಗಳು" else "Common Diseases",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            diseases.forEachIndexed { index, disease ->
                var itemVisible by remember { mutableStateOf(false) }
                LaunchedEffect(disease.name) {
                    delay(index * 100L)
                    itemVisible = true
                }
                AnimatedVisibility(
                    visible = itemVisible,
                    enter = fadeIn() + slideInHorizontally { 60 }
                ) {
                    DiseaseListCard(
                        disease = disease,
                        isKannada = prefs.isKannada,
                        onClick = { selectedDisease = disease; analysisComplete = true }
                    )
                }
            }
        }
    }
}

@Composable
fun DiseaseResultCard(disease: CropDiseaseItem, isKannada: Boolean) {
    val severityColor = when (disease.severity) {
        "HIGH" -> Color(0xFFE05A5A)
        "MEDIUM" -> Color(0xFFE8834A)
        else -> Color(0xFF6FCF97)
    }

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(disease.emoji, fontSize = 32.sp)
                    Column {
                        Text(
                            text = if (isKannada) disease.nameKannada else disease.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text("Disease Detected", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(severityColor.copy(0.15f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(disease.severity, color = severityColor, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(0.2f))

            DiseaseInfoRow("🦠", "Cause", if (isKannada) disease.causeKannada else disease.cause)
            DiseaseInfoRow("🛡️", "Prevention", if (isKannada) disease.preventionKannada else disease.prevention)
            DiseaseInfoRow("💊", "Pesticide", if (isKannada) disease.pesticideKannada else disease.pesticide)
        }
    }
}

@Composable
fun DiseaseInfoRow(icon: String, label: String, value: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(icon, fontSize = 20.sp)
        Column {
            Text(label, style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Text(value, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun DiseaseListCard(disease: CropDiseaseItem, isKannada: Boolean, onClick: () -> Unit) {
    val severityColor = when (disease.severity) {
        "HIGH" -> Color(0xFFE05A5A)
        "MEDIUM" -> Color(0xFFE8834A)
        else -> Color(0xFF6FCF97)
    }

    PremiumCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(disease.emoji, fontSize = 32.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    if (isKannada) disease.nameKannada else disease.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    if (isKannada) disease.causeKannada else disease.cause,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(severityColor.copy(0.15f))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(disease.severity, color = severityColor,
                    style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            }
        }
    }
}