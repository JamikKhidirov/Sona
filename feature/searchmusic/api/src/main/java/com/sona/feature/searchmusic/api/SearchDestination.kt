package com.sona.feature.searchmusic.api

import com.sona.feature.navigation.api.TopLevelDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the Search tab. */
@Serializable
data object SearchDestination : TopLevelDestination
