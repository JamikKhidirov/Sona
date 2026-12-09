package com.sona.feature.home.api

import com.sona.feature.navigation.api.TopLevelDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the Home tab. */
@Serializable
data object HomeDestination : TopLevelDestination
