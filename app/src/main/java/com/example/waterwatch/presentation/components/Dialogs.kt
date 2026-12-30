package com.example.waterwatch.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.waterwatch.core.common.Constants
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.presentation.theme.WaterWatchDimens

@Composable
fun WaterWatchAlertDialog(
    title: String,
    message: String,
    confirmText: String = "Confirm",
    dismissText: String = "Cancel",
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = title, style = MaterialTheme.typography.titleLarge) },
        text = { Text(text = message, style = MaterialTheme.typography.bodyMedium) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(text = confirmText, style = MaterialTheme.typography.labelLarge)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = dismissText, style = MaterialTheme.typography.labelLarge)
            }
        },
        shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge)
    )
}

@Composable
fun WaterWatchInfoDialog(
    title: String,
    body: String,
    dismissText: String = "Close",
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = title, style = MaterialTheme.typography.titleLarge) },
        text = { Text(text = body, style = MaterialTheme.typography.bodyMedium) },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = dismissText, style = MaterialTheme.typography.labelLarge)
            }
        },
        shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge)
    )
}

@Composable
fun ZoneSelectionDialog(
    currentZone: String,
    onZoneSelected: (String) -> Unit,
    onDismiss: () -> Unit,
    includeAllZones: Boolean = false
) {
    val zones = if (includeAllZones) {
        listOf("All Zones") + Constants.Zones.ALL_ZONES
    } else {
        Constants.Zones.ALL_ZONES
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.padding(WaterWatchDimens.SpaceRegular)
        ) {
            Column(modifier = Modifier.padding(WaterWatchDimens.SpaceLarge)) {
                Text(
                    text = "Select Water Supply Zone",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceRegular))

                LazyColumn(modifier = Modifier.height(280.dp)) {
                    items(zones, key = { it }) { zone ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onZoneSelected(zone)
                                    onDismiss()
                                }
                                .padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (zone == currentZone),
                                onClick = {
                                    onZoneSelected(zone)
                                    onDismiss()
                                }
                            )
                            Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceSmall))
                            Text(
                                text = zone,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceRegular))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.weight(1f))
                    TextButton(onClick = onDismiss) {
                        Text("Cancel", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleDetailDialog(
    schedule: WaterSupplySchedule,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(text = schedule.title, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))
                WaterSupplyStatusBadge(status = schedule.status)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(WaterWatchDimens.SpaceSmall)) {
                DetailRow(label = "Zone", value = schedule.zoneName)
                DetailRow(label = "Date", value = schedule.date)
                DetailRow(label = "Time Window", value = "${schedule.startTime} - ${schedule.endTime}")
                DetailRow(label = "Duration", value = "${schedule.durationHours} hrs")
                DetailRow(label = "Pressure", value = schedule.pressureLevel)
                DetailRow(label = "Reservoir", value = schedule.reservoirSource)
                HorizontalDivider(modifier = Modifier.padding(vertical = WaterWatchDimens.SpaceXSmall))
                Text(
                    text = schedule.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", style = MaterialTheme.typography.labelLarge)
            }
        },
        shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge)
    )
}

@Composable
fun ReportDetailDialog(
    report: WaterReport,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(text = report.issueType, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))
                ReportStatusBadge(status = report.status)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(WaterWatchDimens.SpaceSmall)) {
                DetailRow(label = "Tracking Code", value = report.trackingCode)
                DetailRow(label = "Urgency", value = report.urgencyLevel)
                DetailRow(label = "Zone", value = report.zone)
                DetailRow(label = "Address", value = report.address)
                DetailRow(label = "Submitted", value = report.timestamp)
                HorizontalDivider(modifier = Modifier.padding(vertical = WaterWatchDimens.SpaceXSmall))
                Text(
                    text = "Description",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = report.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!report.responseNotes.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceXSmall))
                    Text(
                        text = "Dispatch Notes",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = report.responseNotes,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", style = MaterialTheme.typography.labelLarge)
            }
        },
        shape = RoundedCornerShape(WaterWatchDimens.RadiusXLarge)
    )
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(WaterWatchDimens.SpaceMedium))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}
