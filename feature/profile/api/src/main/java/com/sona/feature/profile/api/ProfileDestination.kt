package com.sona.feature.profile.api

import com.sona.feature.navigation.api.TopLevelDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the Profile tab. */
@Serializable
data object ProfileDestination : TopLevelDestination
