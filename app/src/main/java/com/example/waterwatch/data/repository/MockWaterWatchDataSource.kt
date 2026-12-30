package com.example.waterwatch.data.repository

import com.example.waterwatch.domain.model.NotificationCategory
import com.example.waterwatch.domain.model.NotificationItem
import com.example.waterwatch.domain.model.ReportStatus
import com.example.waterwatch.domain.model.SupplyStatus
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.model.TankerRequestStatus
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.model.WaterQuality
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.model.WaterUsage

object MockWaterWatchDataSource {

    val mockUser = User(
        id = "usr_1001",
        fullName = "Alex Morgan",
        email = "alex.morgan@waterwatch.org",
        phone = "+1 (555) 234-5678",
        address = "742 Evergreen Terrace, Suite 4B",
        zone = "Zone 1 - Blue Bay Harbour",
        customerId = "WW-892401",
        meterNumber = "MTR-90412",
        profileImageUri = null,
        isNotificationsEnabled = true,
        isDarkMode = false
    )

    val mockSchedules = listOf(
        WaterSupplySchedule(
            id = "sch_1",
            zoneName = "Zone 1 - Blue Bay Harbour",
            title = "Morning High-Pressure Supply",
            startTime = "06:00 AM",
            endTime = "10:30 AM",
            date = "Today",
            status = SupplyStatus.ACTIVE,
            pressureLevel = "3.8 Bar (High)",
            reservoirSource = "Blue Bay Main Reservoir",
            durationHours = 4.5,
            description = "Main residential pipeline supply operating at full capacity."
        ),
        WaterSupplySchedule(
            id = "sch_2",
            zoneName = "Zone 1 - Blue Bay Harbour",
            title = "Evening Regular Supply",
            startTime = "05:00 PM",
            endTime = "09:00 PM",
            date = "Today",
            status = SupplyStatus.UPCOMING,
            pressureLevel = "3.5 Bar (Normal)",
            reservoirSource = "Blue Bay Main Reservoir",
            durationHours = 4.0,
            description = "Standard evening residential water distribution window."
        ),
        WaterSupplySchedule(
            id = "sch_3",
            zoneName = "Zone 2 - Crystal Hills",
            title = "Crystal Hills Midday Boost",
            startTime = "11:00 AM",
            endTime = "03:00 PM",
            date = "Today",
            status = SupplyStatus.ACTIVE,
            pressureLevel = "3.2 Bar (Normal)",
            reservoirSource = "Crystal Hills Tank 2",
            durationHours = 4.0,
            description = "High altitude pressure boost for Crystal Hills sector."
        ),
        WaterSupplySchedule(
            id = "sch_4",
            zoneName = "Zone 3 - Metro Central",
            title = "Pumping Station Inspection",
            startTime = "01:00 PM",
            endTime = "04:00 PM",
            date = "Today",
            status = SupplyStatus.MAINTENANCE,
            pressureLevel = "0.0 Bar (Off)",
            reservoirSource = "Metro Pumping Hub",
            durationHours = 3.0,
            description = "Scheduled valve replacement and filter flushing."
        ),
        WaterSupplySchedule(
            id = "sch_5",
            zoneName = "Zone 1 - Blue Bay Harbour",
            title = "Morning Dawn Supply",
            startTime = "06:00 AM",
            endTime = "10:00 AM",
            date = "Tomorrow",
            status = SupplyStatus.UPCOMING,
            pressureLevel = "3.6 Bar (Normal)",
            reservoirSource = "Blue Bay Main Reservoir",
            durationHours = 4.0,
            description = "Scheduled morning supply cycle for tomorrow."
        ),
        WaterSupplySchedule(
            id = "sch_6",
            zoneName = "Zone 4 - Riverdale Park",
            title = "Riverdale Overnight Cycle",
            startTime = "10:00 PM",
            endTime = "02:00 AM",
            date = "Yesterday",
            status = SupplyStatus.COMPLETED,
            pressureLevel = "3.4 Bar",
            reservoirSource = "Riverdale Storage Unit A",
            durationHours = 4.0,
            description = "Nightly refill and supply cycle successfully completed."
        )
    )

    val mockNotifications = listOf(
        NotificationItem(
            id = "notif_1",
            title = "Water Supply Active",
            message = "Morning supply for Zone 1 - Blue Bay Harbour is currently active with 3.8 Bar pressure.",
            timestamp = "10 mins ago",
            category = NotificationCategory.REMINDER,
            isRead = false,
            isUrgent = false,
            zone = "Zone 1 - Blue Bay Harbour"
        ),
        NotificationItem(
            id = "notif_2",
            title = "Scheduled Maintenance Notice",
            message = "Valve maintenance scheduled in Zone 3 - Metro Central today from 01:00 PM to 04:00 PM.",
            timestamp = "1 hour ago",
            category = NotificationCategory.MAINTENANCE,
            isRead = false,
            isUrgent = true,
            zone = "Zone 3 - Metro Central"
        ),
        NotificationItem(
            id = "notif_3",
            title = "Water Quality Index Approved",
            message = "Weekly water safety inspection complete. pH 7.2, Turbidity 0.4 NTU. 100% Safe to Drink.",
            timestamp = "Yesterday, 04:30 PM",
            category = NotificationCategory.ANNOUNCEMENT,
            isRead = true,
            isUrgent = false,
            zone = "All Zones"
        ),
        NotificationItem(
            id = "notif_4",
            title = "Emergency Tanker Available",
            message = "Water tanker dispatch services are available for areas experiencing maintenance delays.",
            timestamp = "2 days ago",
            category = NotificationCategory.SYSTEM,
            isRead = true,
            isUrgent = false,
            zone = null
        )
    )

    val mockReports = listOf(
        WaterReport(
            id = "rep_101",
            userId = "usr_1001",
            issueType = "Low Water Pressure",
            description = "Morning water pressure dropped below 1.5 Bar between 07:30 AM and 08:30 AM.",
            zone = "Zone 1 - Blue Bay Harbour",
            address = "742 Evergreen Terrace, Suite 4B",
            status = ReportStatus.UNDER_INVESTIGATION,
            timestamp = "Oct 24, 2025 • 08:45 AM",
            urgencyLevel = "Medium",
            trackingCode = "WR-89421",
            photoUrl = null,
            responseNotes = "Field technician dispatched to inspect local pressure regulating valve."
        ),
        WaterReport(
            id = "rep_102",
            userId = "usr_1001",
            issueType = "Pipe Leakage",
            description = "Minor water seepage observed near street meter junction.",
            zone = "Zone 1 - Blue Bay Harbour",
            address = "Evergreen Terrace & 4th Street Crossing",
            status = ReportStatus.RESOLVED,
            timestamp = "Oct 18, 2025 • 02:15 PM",
            urgencyLevel = "High",
            trackingCode = "WR-87103",
            photoUrl = null,
            responseNotes = "Leak sealed and meter gasket replaced by maintenance team."
        )
    )

    val mockTankerRequests = listOf(
        TankerRequest(
            id = "tnk_501",
            userId = "usr_1001",
            capacityLiters = 5000,
            deliveryAddress = "742 Evergreen Terrace, Suite 4B",
            zone = "Zone 1 - Blue Bay Harbour",
            scheduledDate = "Today",
            timeSlot = "02:00 PM - 04:00 PM",
            contactPhone = "+1 (555) 234-5678",
            status = TankerRequestStatus.DISPATCHED,
            driverContact = "+1 (555) 987-6543 (Driver John)",
            estimatedArrival = "25 mins"
        )
    )

    val mockWaterUsage = WaterUsage(
        todayLiters = 240,
        weeklyAverageLiters = 280,
        monthlyTotalLiters = 7420,
        targetLimitLiters = 350,
        quality = WaterQuality(
            phLevel = 7.2,
            turbidityNtu = 0.4,
            chlorineMgL = 1.2,
            statusText = "Excellent Quality",
            isSafeToDrink = true
        )
    )
}
