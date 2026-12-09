package com.sona.feature.player.api

import com.sona.feature.navigation.api.SonaDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the full-screen player. */
@Serializable
data object PlayerDestination : SonaDestination
