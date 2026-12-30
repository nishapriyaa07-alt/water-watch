package com.example.waterwatch.presentation.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.presentation.components.PrimaryWaterButton
import com.example.waterwatch.presentation.components.WaterTextField
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ProfileViewModel

@Composable
fun EditProfileScreen(
    viewModel: ProfileViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val user = uiState.user

    var fullName by remember(user) { mutableStateOf(user?.fullName ?: "") }
    var phone by remember(user) { mutableStateOf(user?.phone ?: "") }
    var address by remember(user) { mutableStateOf(user?.address ?: "") }

    LaunchedEffect(uiState.isProfileSaved) {
        if (uiState.isProfileSaved) {
            viewModel.clearProfileSavedFlag()
            onBackClick()
        }
    }

    Scaffold(
        topBar = {
            WaterWatchTopBar(
                title = "Edit Profile Information",
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(WaterWatchDimens.SpaceLarge)
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                WaterTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = "Full Name",
                    leadingIcon = Icons.Filled.Person
                )

                Spacer(modifier = Modifier.height(14.dp))

                WaterTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = "Phone Number",
                    leadingIcon = Icons.Filled.Phone
                )

                Spacer(modifier = Modifier.height(14.dp))

                WaterTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = "Street Address / Building",
                    leadingIcon = Icons.Filled.Home
                )

                if (!uiState.errorMessage.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                    Text(
                        text = uiState.errorMessage!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                PrimaryWaterButton(
                    text = "Save Profile Changes",
                    onClick = { viewModel.updateProfile(fullName, phone, address) }
                )
            }
        }
    }
}
