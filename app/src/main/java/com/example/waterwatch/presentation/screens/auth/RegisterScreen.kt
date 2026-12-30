package com.example.waterwatch.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.waterwatch.presentation.components.PrimaryWaterButton
import com.example.waterwatch.presentation.components.WaterTextField
import com.example.waterwatch.presentation.components.ZoneSelectionDialog
import com.example.waterwatch.presentation.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val registerState by viewModel.registerState.collectAsState()
    var showZoneDialog by remember { mutableStateOf(false) }

    LaunchedEffect(registerState.isSuccess) {
        if (registerState.isSuccess) {
            onNavigateToHome()
        }
    }

    if (showZoneDialog) {
        ZoneSelectionDialog(
            currentZone = registerState.zone,
            onZoneSelected = { viewModel.onRegisterZoneChanged(it) },
            onDismiss = { showZoneDialog = false }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Create Account",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Register to receive water supply notifications & support",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            WaterTextField(
                value = registerState.fullName,
                onValueChange = { viewModel.onRegisterNameChanged(it) },
                label = "Full Name",
                hint = "Alex Morgan",
                leadingIcon = Icons.Filled.Person,
                errorText = registerState.fullNameError
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.email,
                onValueChange = { viewModel.onRegisterEmailChanged(it) },
                label = "Email Address",
                hint = "alex.morgan@example.com",
                leadingIcon = Icons.Filled.Email,
                errorText = registerState.emailError
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.phone,
                onValueChange = { viewModel.onRegisterPhoneChanged(it) },
                label = "Phone Number",
                hint = "+1 (555) 234-5678",
                leadingIcon = Icons.Filled.Phone,
                errorText = registerState.phoneError
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.zone,
                onValueChange = {},
                label = "Water Supply Zone",
                leadingIcon = Icons.Filled.LocationOn,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = "Select Zone"
                    )
                },
                readOnly = true,
                onClick = { showZoneDialog = true }
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.address,
                onValueChange = { viewModel.onRegisterAddressChanged(it) },
                label = "Street Address / Building",
                hint = "742 Evergreen Terrace, Suite 4B",
                leadingIcon = Icons.Filled.Home,
                errorText = registerState.addressError
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.password,
                onValueChange = { viewModel.onRegisterPasswordChanged(it) },
                label = "Password",
                hint = "At least 6 characters",
                leadingIcon = Icons.Filled.Lock,
                isPassword = true,
                errorText = registerState.passwordError
            )

            Spacer(modifier = Modifier.height(14.dp))

            WaterTextField(
                value = registerState.confirmPassword,
                onValueChange = { viewModel.onRegisterConfirmPasswordChanged(it) },
                label = "Confirm Password",
                hint = "Re-enter password",
                leadingIcon = Icons.Filled.Lock,
                isPassword = true,
                errorText = registerState.confirmPasswordError
            )

            if (!registerState.errorMessage.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = registerState.errorMessage!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            PrimaryWaterButton(
                text = "Register Account",
                onClick = { viewModel.register() },
                isLoading = registerState.isLoading
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Already registered? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Sign In",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
