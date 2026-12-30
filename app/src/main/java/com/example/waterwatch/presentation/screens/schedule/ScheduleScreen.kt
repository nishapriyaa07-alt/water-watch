package com.example.waterwatch.presentation.screens.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.presentation.components.EmptyStateView
import com.example.waterwatch.presentation.components.ErrorStateView
import com.example.waterwatch.presentation.components.LoadingStateView
import com.example.waterwatch.presentation.components.ScheduleDetailDialog
import com.example.waterwatch.presentation.components.ScheduleItemCard
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.components.ZoneSelectionDialog
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ScheduleViewModel

@Composable
fun ScheduleScreen(
    viewModel: ScheduleViewModel,
    currentRoute: String?,
    onBottomNavItemSelected: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showZoneDialog by remember { mutableStateOf(false) }
    var selectedSchedule by remember { mutableStateOf<WaterSupplySchedule?>(null) }

    if (showZoneDialog) {
        ZoneSelectionDialog(
            currentZone = uiState.selectedZone,
            onZoneSelected = viewModel::onZoneSelected,
            onDismiss = { showZoneDialog = false },
            includeAllZones = true
        )
    }

    selectedSchedule?.let { schedule ->
        ScheduleDetailDialog(
            schedule = schedule,
            onDismiss = { selectedSchedule = null }
        )
    }

    Scaffold(
        topBar = {
            WaterWatchTopBar(
                title = "Water Supply Schedule",
                actions = {
                    IconButton(
                        onClick = viewModel::refresh,
                        enabled = !uiState.isRefreshing
                    ) {
                        if (uiState.isRefreshing) {
                            CircularProgressIndicator(
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(WaterWatchDimens.IconMedium)
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Refresh Schedules"
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            WaterWatchBottomNavBar(
                currentRoute = currentRoute,
                onItemSelected = { item -> onBottomNavItemSelected(item.route) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = WaterWatchDimens.SpaceLarge, vertical = WaterWatchDimens.SpaceMedium)
                    .clickable { showZoneDialog = true },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = WaterWatchDimens.SpaceRegular, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.FilterList,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceMedium))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Filter Zone",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                        Text(
                            text = uiState.selectedZone,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = "Choose Zone",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            when {
                uiState.isLoading -> LoadingStateView()
                uiState.errorMessage != null && uiState.schedules.isEmpty() -> {
                    ErrorStateView(
                        message = uiState.errorMessage!!,
                        onRetry = viewModel::retry
                    )
                }
                uiState.schedules.isEmpty() -> {
                    EmptyStateView(
                        title = "No Schedules Found",
                        description = "There are currently no active or upcoming schedules for ${uiState.selectedZone}.",
                        actionText = "Show All Zones",
                        onActionClick = { viewModel.onZoneSelected("All Zones") }
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = WaterWatchDimens.SpaceLarge)
                    ) {
                        items(uiState.schedules, key = { it.id }) { schedule ->
                            ScheduleItemCard(
                                schedule = schedule,
                                onClick = { selectedSchedule = schedule },
                                modifier = Modifier.padding(bottom = WaterWatchDimens.SpaceMedium)
                            )
                        }
                    }
                }
            }
        }
    }
}
