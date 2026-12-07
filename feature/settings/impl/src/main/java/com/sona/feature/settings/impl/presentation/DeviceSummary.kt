package com.sona.feature.settings.impl.presentation

data class DeviceSummary(
    val model: String,
    val androidVersion: String,
    val battery: String,
    val network: String,
    val storage: String,
    val apps: String,
    val sensors: String,
    val permissions: String,
)
