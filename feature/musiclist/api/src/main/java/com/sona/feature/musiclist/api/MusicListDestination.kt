package com.sona.feature.musiclist.api

import com.sona.feature.navigation.api.SonaDestination
import kotlinx.serialization.Serializable

/**
 * Type-safe destination for a collection of tracks.
 *
 * [source] is one of: trending, genre, artist, playlist.
 */
@Serializable
data class MusicListDestination(
    val source: String = "trending",
    val id: String = "all",
    val title: String = "Collection",
) : SonaDestination
