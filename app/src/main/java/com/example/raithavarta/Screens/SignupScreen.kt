package com.raithavarta.screens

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.raithavarta.components.*
import com.raithavarta.ui.theme.*
import com.raithavarta.viewmodel.MainViewModel
import kotlinx.coroutines.delay

@Composable
fun SignupScreen(
    viewModel: MainViewModel,
    onSignupSuccess: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var contentVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(100); contentVisible = true }

    val contentAlpha by animateFloatAsState(
        targetValue = if (contentVisible) 1f else 0f,
        animationSpec = tween(500), label = "alpha"
    )

    fun validate(): Boolean {
        nameError = if (name.isBlank()) "Name is required" else null
        phoneError = if (phone.length < 10) "Enter valid mobile number" else null
        return nameError == null && phoneError == null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(GradientGreenStart, GreenMid)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🌱", style = MaterialTheme.typography.displayMedium)
            Spacer(Modifier.height(8.dp))
            Text(
                "Join Raitha-Varta",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = EarthCream
            )
            Text("Create your farming account",
                style = MaterialTheme.typography.bodyMedium,
                color = GreenSoft.copy(0.8f))
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            Spacer(Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .alpha(contentAlpha)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    PremiumTextField(
                        value = name,
                        onValueChange = { name = it; nameError = null },
                        label = "Full Name",
                        leadingIcon = Icons.Default.Person,
                        imeAction = ImeAction.Next,
                        errorMessage = nameError
                    )
                    PremiumTextField(
                        value = phone,
                        onValueChange = { phone = it; phoneError = null },
                        label = "Mobile Number",
                        leadingIcon = Icons.Default.Phone,
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Next,
                        errorMessage = phoneError
                    )
                    PremiumTextField(
                        value = district,
                        onValueChange = { district = it },
                        label = "District (optional)",
                        leadingIcon = Icons.Default.LocationOn,
                        imeAction = ImeAction.Next
                    )
                    PremiumTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = "Set Password",
                        leadingIcon = Icons.Default.Lock,
                        isPassword = true,
                        passwordVisible = passwordVisible,
                        onPasswordToggle = { passwordVisible = !passwordVisible },
                        imeAction = ImeAction.Done
                    )
                    Spacer(Modifier.height(8.dp))
                    PremiumButton(
                        text = "Create Account",
                        onClick = {
                            if (validate()) {
                                isLoading = true
                                viewModel.login(name)
                                onSignupSuccess()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        isLoading = isLoading,
                        icon = Icons.Default.HowToReg
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Already registered? ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        TextButton(onClick = onNavigateBack) {
                            Text("Sign In", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}