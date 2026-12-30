package com.example.waterwatch.presentation.screens.dashboard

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.presentation.components.ErrorStateView
import com.example.waterwatch.presentation.components.LoadingStateView
import com.example.waterwatch.presentation.components.NotificationCard
import com.example.waterwatch.presentation.components.QuickActionCard
import com.example.waterwatch.presentation.components.WaterQualityCard
import com.example.waterwatch.presentation.components.WaterSupplyStatusBadge
import com.example.waterwatch.presentation.components.WaterUsageGaugeCard
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    currentRoute: String?,
    onNavigateToSchedule: () -> Unit,
    onNavigateToReportOutage: () -> Unit,
    onNavigateToRequestTanker: () -> Unit,
    onNavigateToReportHistory: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onBottomNavItemSelected: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            WaterWatchBottomNavBar(
                currentRoute = currentRoute,
                onItemSelected = { item -> onBottomNavItemSelected(item.route) }
            )
        }
    ) { innerPadding ->
        when {
            uiState.isLoading -> {
                LoadingStateView(modifier = Modifier.padding(innerPadding))
            }
            uiState.errorMessage != null && uiState.user == null -> {
                ErrorStateView(
                    message = uiState.errorMessage!!,
                    onRetry = viewModel::loadDashboardData,
                    modifier = Modifier.padding(innerPadding)
                )
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(MaterialTheme.colorScheme.background)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Header Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(
                                RoundedCornerShape(
                                    bottomStart = WaterWatchDimens.RadiusBanner,
                                    bottomEnd = WaterWatchDimens.RadiusBanner
                                )
                            )
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(WaterWatchDimens.SpaceLarge)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(WaterWatchDimens.RadiusMedium))
                                        .clickable(role = Role.Button, onClick = onNavigateToProfile)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(Color.White.copy(alpha = 0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Person,
                                            contentDescription = "Open Profile",
                                            tint = Color.White,
                                            modifier = Modifier.size(WaterWatchDimens.IconRegular)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceMedium))
                                    Column {
                                        Text(
                                            text = "Hello, ${uiState.user?.fullName ?: "Guest"}",
                                            style = MaterialTheme.typography.headlineSmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Filled.LocationOn,
                                                contentDescription = null,
                                                tint = Color.White.copy(alpha = 0.85f),
                                                modifier = Modifier.size(WaterWatchDimens.IconSmall)
                                            )
                                            Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceXSmall))
                                            Text(
                                                text = uiState.user?.zone ?: "Select your zone",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color.White.copy(alpha = 0.9f)
                                            )
                                        }
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = viewModel::refresh,
                                        enabled = !uiState.isRefreshing
                                    ) {
                                        if (uiState.isRefreshing) {
                                            CircularProgressIndicator(
                                                color = Color.White,
                                                strokeWidth = 2.dp,
                                                modifier = Modifier.size(WaterWatchDimens.IconMedium)
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.Filled.Refresh,
                                                contentDescription = "Refresh Supply Data",
                                                tint = Color.White
                                            )
                                        }
                                    }
                                    Box {
                                        IconButton(
                                            onClick = onNavigateToNotifications,
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .background(Color.White.copy(alpha = 0.2f))
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Notifications,
                                                contentDescription = "Notifications",
                                                tint = Color.White
                                            )
                                        }
                                        if (uiState.unreadNotificationsCount > 0) {
                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .clip(CircleShape)
                                                    .background(MaterialTheme.colorScheme.error)
                                                    .align(Alignment.TopEnd)
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                            // Current Supply Banner Card inside Header
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(WaterWatchDimens.RadiusLarge),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Column(modifier = Modifier.padding(WaterWatchDimens.SpaceRegular)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Current Supply Status",
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        uiState.activeSchedule?.let { schedule ->
                                            WaterSupplyStatusBadge(status = schedule.status)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))
                                    uiState.activeSchedule?.let { schedule ->
                                        Text(
                                            text = schedule.title,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))
                                        Text(
                                            text = "Active Window: ${schedule.startTime} - ${schedule.endTime}",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))
                                        Text(
                                            text = "Pressure: ${schedule.pressureLevel} • Source: ${schedule.reservoirSource}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } ?: Text(
                                        text = "No active water supply currently running in your zone.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                    Column(modifier = Modifier.padding(horizontal = WaterWatchDimens.SpaceLarge)) {
                        uiState.waterUsage?.let { usage ->
                            WaterUsageGaugeCard(usage = usage)
                            Spacer(modifier = Modifier.height(14.dp))
                            WaterQualityCard(quality = usage.quality)
                        }

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))

                        Text(
                            text = "Quick Actions",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

                        QuickActionCard(
                            title = "Report Outage / Issue",
                            subtitle = "Log low pressure, leaks, or dirty water",
                            icon = Icons.Filled.ReportProblem,
                            iconBgColor = MaterialTheme.colorScheme.error,
                            onClick = onNavigateToReportOutage
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        QuickActionCard(
                            title = "Request Emergency Tanker",
                            subtitle = "Order water tanker delivery to your address",
                            icon = Icons.Filled.LocalShipping,
                            iconBgColor = MaterialTheme.colorScheme.primary,
                            onClick = onNavigateToRequestTanker
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        QuickActionCard(
                            title = "View Supply Schedule",
                            subtitle = "Check upcoming water supply timings",
                            icon = Icons.Filled.CalendarMonth,
                            iconBgColor = MaterialTheme.colorScheme.secondary,
                            onClick = onNavigateToSchedule
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        QuickActionCard(
                            title = "Track My Reports & Requests",
                            subtitle = "View resolution progress on submitted tickets",
                            icon = Icons.Filled.History,
                            iconBgColor = MaterialTheme.colorScheme.tertiary,
                            onClick = onNavigateToReportHistory
                        )

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Recent Alerts",
                                style = MaterialTheme.typography.titleLarge
                            )
                            TextButton(onClick = onNavigateToNotifications) {
                                Text("View All", style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceSmall))

                        uiState.recentNotifications.forEach { item ->
                            NotificationCard(
                                item = item,
                                onClick = onNavigateToNotifications,
                                modifier = Modifier.padding(bottom = 10.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))
                    }
                }
            }
        }
    }
}
