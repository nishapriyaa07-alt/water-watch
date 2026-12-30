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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.core.common.Constants
import com.example.waterwatch.presentation.components.PrimaryWaterButton
import com.example.waterwatch.presentation.components.SecondaryWaterButton
import com.example.waterwatch.presentation.components.WaterTextField
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.components.ZoneSelectionDialog
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ReportViewModel

@Composable
fun ReportOutageScreen(
    viewModel: ReportViewModel,
    currentRoute: String?,
    onNavigateToHistory: () -> Unit,
    onBottomNavItemSelected: (String) -> Unit
) {
    val formState by viewModel.reportFormState.collectAsStateWithLifecycle()
    var showZoneDialog by remember { mutableStateOf(false) }

    if (showZoneDialog) {
        ZoneSelectionDialog(
            currentZone = formState.zone,
            onZoneSelected = viewModel::onZoneChanged,
            onDismiss = { showZoneDialog = false }
        )
    }

    Scaffold(
        topBar = {
            WaterWatchTopBar(title = "Report Outage / Issue")
        },
        bottomBar = {
            WaterWatchBottomNavBar(
                currentRoute = currentRoute,
                onItemSelected = { item -> onBottomNavItemSelected(item.route) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (formState.isSubmitted && formState.submittedReport != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(WaterWatchDimens.SpaceXLarge),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(40.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Report Submitted",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))
                    Text(
                        text = "Report Submitted Successfully!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))
                    Text(
                        text = "Tracking Code: ${formState.submittedReport!!.trackingCode}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                    Text(
                        text = "Our field maintenance team has been notified. You can track status updates under Report History.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXXLarge))
                    PrimaryWaterButton(
                        text = "View Report History",
                        onClick = onNavigateToHistory
                    )
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                    SecondaryWaterButton(
                        text = "Submit Another Report",
                        onClick = viewModel::resetReportForm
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
                        text = "Select Issue Category",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Constants.IssueTypes.ALL_ISSUES.forEach { issue ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.onIssueTypeChanged(issue) }
                                .padding(vertical = WaterWatchDimens.SpaceXSmall),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (formState.issueType == issue),
                                onClick = { viewModel.onIssueTypeChanged(issue) }
                            )
                            Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceSmall))
                            Text(text = issue, style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceRegular))

                    WaterTextField(
                        value = formState.zone,
                        onValueChange = {},
                        label = "Affected Zone",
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
                        value = formState.address,
                        onValueChange = viewModel::onAddressChanged,
                        label = "Incident Location / Street Address",
                        hint = "e.g. 742 Evergreen Terrace",
                        leadingIcon = Icons.Filled.Home
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(text = "Issue Description", style = MaterialTheme.typography.titleSmall)
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = formState.description,
                        onValueChange = viewModel::onDescriptionChanged,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        placeholder = {
                            Text("Describe the problem details (e.g. water pressure level, duration, color)")
                        },
                        shape = RoundedCornerShape(WaterWatchDimens.RadiusMedium),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceRegular))

                    Text(text = "Urgency Level", style = MaterialTheme.typography.titleSmall)
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(WaterWatchDimens.SpaceSmall)
                    ) {
                        listOf("Low", "Medium", "High", "Critical").forEach { level ->
                            val isSelected = formState.urgencyLevel == level
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.onUrgencyChanged(level) },
                                shape = RoundedCornerShape(WaterWatchDimens.RadiusSmall),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    }
                                )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = level,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                            }
                        }
                    }

                    if (!formState.errorMessage.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))
                        Text(
                            text = formState.errorMessage!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))

                    PrimaryWaterButton(
                        text = "Submit Report",
                        onClick = viewModel::submitReport,
                        isLoading = formState.isLoading
                    )

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))
                }
            }
        }
    }
}
