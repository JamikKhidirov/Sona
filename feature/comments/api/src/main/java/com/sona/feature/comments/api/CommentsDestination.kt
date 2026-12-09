package com.sona.feature.comments.api

import com.sona.feature.navigation.api.SonaDestination
import kotlinx.serialization.Serializable

/**
 * Type-safe destination for the full comment list of a single track.
 *
 * [trackTitle] is only used as a screen header before the first network
 * response arrives; it is intentionally optional so callers can navigate with
 * just a track id.
 */
@Serializable
data class CommentsDestination(
    val trackId: String,
    val trackTitle: String = "",
) : SonaDestination
