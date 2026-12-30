package com.example.waterwatch.presentation.screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.presentation.components.EmptyStateView
import com.example.waterwatch.presentation.components.ErrorStateView
import com.example.waterwatch.presentation.components.LoadingStateView
import com.example.waterwatch.presentation.components.NotificationCard
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.NotificationsViewModel

@Composable
fun NotificationsScreen(
    viewModel: NotificationsViewModel,
    currentRoute: String?,
    onBottomNavItemSelected: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val hasUnread = uiState.notifications.any { !it.isRead }

    Scaffold(
        topBar = {
            WaterWatchTopBar(
                title = "Water Alerts & Notices",
                actions = {
                    TextButton(
                        onClick = viewModel::markAllAsRead,
                        enabled = hasUnread
                    ) {
                        Text("Mark all read", style = MaterialTheme.typography.labelMedium)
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
            when {
                uiState.isLoading -> LoadingStateView()
                uiState.errorMessage != null && uiState.notifications.isEmpty() -> {
                    ErrorStateView(
                        message = uiState.errorMessage!!,
                        onRetry = viewModel::loadNotifications
                    )
                }
                uiState.notifications.isEmpty() -> {
                    EmptyStateView(
                        title = "No Notifications",
                        description = "You don't have any water alerts or notices at the moment."
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(
                                horizontal = WaterWatchDimens.SpaceLarge,
                                vertical = WaterWatchDimens.SpaceMedium
                            )
                    ) {
                        items(uiState.notifications, key = { it.id }) { item ->
                            NotificationCard(
                                item = item,
                                onClick = { viewModel.markAsRead(item.id) },
                                modifier = Modifier.padding(bottom = WaterWatchDimens.SpaceMedium)
                            )
                        }
                    }
                }
            }
        }
    }
}
