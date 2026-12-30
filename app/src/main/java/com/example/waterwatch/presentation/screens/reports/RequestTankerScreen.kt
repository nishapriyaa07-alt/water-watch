package com.example.waterwatch.presentation.screens.reports

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.presentation.components.PrimaryWaterButton
import com.example.waterwatch.presentation.components.WaterTextField
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ReportViewModel

@Composable
fun RequestTankerScreen(
    viewModel: ReportViewModel,
    onBackClick: () -> Unit,
    onNavigateToHistory: () -> Unit
) {
    val tankerState by viewModel.tankerFormState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            WaterWatchTopBar(
                title = "Request Water Tanker",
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
            if (tankerState.isSuccess && tankerState.confirmedRequest != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(WaterWatchDimens.SpaceXLarge),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(40.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Request Confirmed",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))
                    Text(
                        text = "Tanker Request Confirmed!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))
                    Text(
                        text = "Capacity: ${tankerState.confirmedRequest!!.capacityLiters} Liters",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                    Text(
                        text = "Estimated Arrival: ${tankerState.confirmedRequest!!.estimatedArrival}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))
                    Text(
                        text = "Driver Contact: ${tankerState.confirmedRequest!!.driverContact}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXXLarge))
                    PrimaryWaterButton(
                        text = "Track Delivery Status",
                        onClick = onNavigateToHistory
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(WaterWatchDimens.SpaceLarge)
                ) {
                    Text(
                        text = "Select Tanker Capacity",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(WaterWatchDimens.SpaceSmall)
                    ) {
                        listOf(2000, 5000, 10000).forEach { capacity ->
                            val isSelected = tankerState.capacityLiters == capacity
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.onTankerCapacityChanged(capacity) },
                                shape = RoundedCornerShape(WaterWatchDimens.RadiusMedium),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surface
                                    }
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = WaterWatchDimens.ElevationCard)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LocalShipping,
                                        contentDescription = null,
                                        tint = if (isSelected) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.primary
                                        }
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "$capacity L",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                    WaterTextField(
                        value = tankerState.deliveryAddress,
                        onValueChange = viewModel::onTankerAddressChanged,
                        label = "Delivery Street Address",
                        hint = "e.g. 742 Evergreen Terrace, Suite 4B",
                        leadingIcon = Icons.Filled.Home
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    WaterTextField(
                        value = tankerState.contactPhone,
                        onValueChange = viewModel::onTankerPhoneChanged,
                        label = "Contact Phone Number",
                        hint = "+1 (555) 234-5678",
                        leadingIcon = Icons.Filled.Phone
                    )

                    if (!tankerState.errorMessage.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                        Text(
                            text = tankerState.errorMessage!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    PrimaryWaterButton(
                        text = "Confirm Tanker Order",
                        onClick = viewModel::submitTankerRequest,
                        isLoading = tankerState.isLoading
                    )
                }
            }
        }
    }
}
