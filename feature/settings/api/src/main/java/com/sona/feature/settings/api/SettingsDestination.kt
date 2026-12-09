package com.sona.feature.settings.api

import com.sona.feature.navigation.api.SonaDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the Settings screen. */
@Serializable
data object SettingsDestination : SonaDestination
