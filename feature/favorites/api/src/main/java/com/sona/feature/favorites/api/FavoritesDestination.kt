package com.sona.feature.favorites.api

import com.sona.feature.navigation.api.TopLevelDestination
import kotlinx.serialization.Serializable

/** Type-safe destination for the Favorites tab. */
@Serializable
data object FavoritesDestination : TopLevelDestination
