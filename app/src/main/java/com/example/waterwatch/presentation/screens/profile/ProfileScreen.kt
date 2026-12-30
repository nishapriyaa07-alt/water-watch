package com.example.waterwatch.presentation.screens.profile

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
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.BuildConfig
import com.example.waterwatch.presentation.components.LoadingStateView
import com.example.waterwatch.presentation.components.WaterWatchAlertDialog
import com.example.waterwatch.presentation.components.WaterWatchBottomNavBar
import com.example.waterwatch.presentation.components.WaterWatchInfoDialog
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.components.ZoneSelectionDialog
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    currentRoute: String?,
    onNavigateToEditProfile: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onBottomNavItemSelected: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showZoneDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.isLoggedOut) {
        if (uiState.isLoggedOut) {
            onNavigateToLogin()
        }
    }

    if (showLogoutDialog) {
        WaterWatchAlertDialog(
            title = "Confirm Logout",
            message = "Are you sure you want to sign out of Water Watch?",
            confirmText = "Logout",
            onConfirm = {
                showLogoutDialog = false
                viewModel.logout()
            },
            onDismiss = { showLogoutDialog = false }
        )
    }

    if (showZoneDialog && uiState.user != null) {
        ZoneSelectionDialog(
            currentZone = uiState.user!!.zone,
            onZoneSelected = viewModel::updateZone,
            onDismiss = { showZoneDialog = false }
        )
    }

    if (showHelpDialog) {
        WaterWatchInfoDialog(
            title = "Help & Support",
            body = "24/7 Water Utility Helpline: +1 (800) 555-0199\n" +
                "Email: support@waterwatch.org\n\n" +
                "For urgent pipe bursts or contaminated water reports, use the Report Issue tab with Critical urgency.",
            onDismiss = { showHelpDialog = false }
        )
    }

    if (showAboutDialog) {
        WaterWatchInfoDialog(
            title = "About Water Watch",
            body = "Water Watch – Water Supply Tracker\n" +
                "Version ${BuildConfig.VERSION_NAME}\n\n" +
                "Track live water supply windows, receive maintenance alerts, report outages, and request emergency water tankers.",
            onDismiss = { showAboutDialog = false }
        )
    }

    Scaffold(
        topBar = {
            WaterWatchTopBar(title = "User Profile & Settings")
        },
        bottomBar = {
            WaterWatchBottomNavBar(
                currentRoute = currentRoute,
                onItemSelected = { item -> onBottomNavItemSelected(item.route) }
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            LoadingStateView(modifier = Modifier.padding(innerPadding))
        } else {
            val user = uiState.user
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState())
                    .padding(WaterWatchDimens.SpaceLarge),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Profile Header Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = WaterWatchDimens.ElevationCard)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(WaterWatchDimens.SpaceLarge),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = "User Avatar",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(48.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = user?.fullName ?: "Guest User",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))

                        Text(
                            text = user?.email ?: "",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

                        Row(
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "Customer ID",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = user?.customerId ?: "—",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "Meter Number",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = user?.meterNumber ?: "—",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                Text(
                    text = "Account Settings",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

                ProfileSettingItem(
                    title = "Edit Profile Info",
                    subtitle = "Update name, phone number & street address",
                    icon = Icons.Filled.Edit,
                    onClick = onNavigateToEditProfile
                )

                Spacer(modifier = Modifier.height(10.dp))

                ProfileSettingItem(
                    title = "Primary Zone",
                    subtitle = user?.zone ?: "Zone 1 - Blue Bay Harbour",
                    icon = Icons.Filled.LocationOn,
                    onClick = { showZoneDialog = true }
                )

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                Text(
                    text = "Preferences",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(WaterWatchDimens.RadiusLarge),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = WaterWatchDimens.ElevationCard)
                ) {
                    Column(modifier = Modifier.padding(WaterWatchDimens.SpaceRegular)) {
                        PreferenceSwitchRow(
                            title = "Supply Push Alerts",
                            subtitle = "Get notified before water flow starts",
                            icon = Icons.Filled.Notifications,
                            checked = user?.isNotificationsEnabled ?: true,
                            onCheckedChange = viewModel::toggleNotifications
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = WaterWatchDimens.SpaceMedium))
                        PreferenceSwitchRow(
                            title = "Dark Theme",
                            subtitle = "Switch between light and dark appearance",
                            icon = Icons.Filled.DarkMode,
                            checked = user?.isDarkMode ?: false,
                            onCheckedChange = viewModel::toggleDarkMode
                        )
                    }
                }

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                Text(
                    text = "Support",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

                ProfileSettingItem(
                    title = "Help & Support",
                    subtitle = "24/7 helpline and reporting guidance",
                    icon = Icons.AutoMirrored.Filled.HelpOutline,
                    onClick = { showHelpDialog = true }
                )

                Spacer(modifier = Modifier.height(10.dp))

                ProfileSettingItem(
                    title = "About Water Watch",
                    subtitle = "Version ${BuildConfig.VERSION_NAME}",
                    icon = Icons.Filled.Info,
                    onClick = { showAboutDialog = true }
                )

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceLarge))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showLogoutDialog = true },
                    shape = RoundedCornerShape(WaterWatchDimens.RadiusLarge),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(WaterWatchDimens.SpaceRegular),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Logout,
                            contentDescription = "Sign Out",
                            tint = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Sign Out of Water Watch",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXLarge))
            }
        }
    }
}

@Composable
private fun PreferenceSwitchRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceMedium))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceSmall))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun ProfileSettingItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(WaterWatchDimens.RadiusLarge),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WaterWatchDimens.ElevationCard)
    ) {
        Row(
            modifier = Modifier.padding(WaterWatchDimens.SpaceRegular),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceMedium))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
