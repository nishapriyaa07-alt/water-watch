package com.example.waterwatch.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.waterwatch.domain.model.ReportStatus
import com.example.waterwatch.domain.model.SupplyStatus
import com.example.waterwatch.domain.model.TankerRequestStatus
import com.example.waterwatch.presentation.theme.StatusActive
import com.example.waterwatch.presentation.theme.StatusActiveContainer
import com.example.waterwatch.presentation.theme.StatusActiveOnContainer
import com.example.waterwatch.presentation.theme.StatusCompleted
import com.example.waterwatch.presentation.theme.StatusCompletedContainer
import com.example.waterwatch.presentation.theme.StatusCompletedOnContainer
import com.example.waterwatch.presentation.theme.StatusMaintenance
import com.example.waterwatch.presentation.theme.StatusMaintenanceContainer
import com.example.waterwatch.presentation.theme.StatusMaintenanceOnContainer
import com.example.waterwatch.presentation.theme.StatusOutage
import com.example.waterwatch.presentation.theme.StatusOutageContainer
import com.example.waterwatch.presentation.theme.StatusOutageOnContainer
import com.example.waterwatch.presentation.theme.StatusUpcoming
import com.example.waterwatch.presentation.theme.StatusUpcomingContainer
import com.example.waterwatch.presentation.theme.StatusUpcomingOnContainer

@Composable
fun WaterSupplyStatusBadge(
    status: SupplyStatus,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, dotColor, text) = when (status) {
        SupplyStatus.ACTIVE -> Quadruple(StatusActiveContainer, StatusActiveOnContainer, StatusActive, "ACTIVE SUPPLY")
        SupplyStatus.UPCOMING -> Quadruple(StatusUpcomingContainer, StatusUpcomingOnContainer, StatusUpcoming, "SCHEDULED")
        SupplyStatus.COMPLETED -> Quadruple(StatusCompletedContainer, StatusCompletedOnContainer, StatusCompleted, "COMPLETED")
        SupplyStatus.MAINTENANCE -> Quadruple(StatusMaintenanceContainer, StatusMaintenanceOnContainer, StatusMaintenance, "MAINTENANCE")
        SupplyStatus.DISRUPTED -> Quadruple(StatusOutageContainer, StatusOutageOnContainer, StatusOutage, "DISRUPTED")
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = textColor
            )
        }
    }
}

@Composable
fun ReportStatusBadge(
    status: ReportStatus,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, text) = when (status) {
        ReportStatus.SUBMITTED -> Triple(StatusUpcomingContainer, StatusUpcomingOnContainer, "Submitted")
        ReportStatus.UNDER_INVESTIGATION -> Triple(StatusMaintenanceContainer, StatusMaintenanceOnContainer, "Investigating")
        ReportStatus.WORK_IN_PROGRESS -> Triple(StatusUpcomingContainer, StatusUpcomingOnContainer, "In Progress")
        ReportStatus.RESOLVED -> Triple(StatusActiveContainer, StatusActiveOnContainer, "Resolved")
        ReportStatus.REJECTED -> Triple(StatusOutageContainer, StatusOutageOnContainer, "Rejected")
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor
        )
    }
}

@Composable
fun TankerStatusBadge(
    status: TankerRequestStatus,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, text) = when (status) {
        TankerRequestStatus.CONFIRMED -> Triple(StatusUpcomingContainer, StatusUpcomingOnContainer, "Confirmed")
        TankerRequestStatus.DISPATCHED -> Triple(StatusActiveContainer, StatusActiveOnContainer, "Dispatched")
        TankerRequestStatus.DELIVERED -> Triple(StatusCompletedContainer, StatusCompletedOnContainer, "Delivered")
        TankerRequestStatus.CANCELLED -> Triple(StatusOutageContainer, StatusOutageOnContainer, "Cancelled")
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor
        )
    }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
