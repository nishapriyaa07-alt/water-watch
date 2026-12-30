package com.example.waterwatch.core.common

object Constants {
    const val BASE_URL = "https://api.waterwatch.example.com/v1/"
    const val DATABASE_NAME = "water_watch_db"
    const val PREFS_NAME = "water_watch_preferences"

    object Zones {
        val ALL_ZONES = listOf(
            "Zone 1 - Blue Bay Harbour",
            "Zone 2 - Crystal Hills",
            "Zone 3 - Metro Central",
            "Zone 4 - Riverdale Park",
            "Zone 5 - Highland Crest",
            "Zone 6 - Ocean View Heights"
        )
    }

    object IssueTypes {
        val ALL_ISSUES = listOf(
            "Complete Water Outage",
            "Low Water Pressure",
            "Pipe Burst / Leakage",
            "Contaminated / Dirty Water",
            "Meter Malfunction",
            "Billing Discrepancy"
        )
    }
}
