package com.sona.feature.detailmusic.api

import kotlinx.serialization.Serializable

/** Type-safe destination for a single track. */
@Serializable
data class DetailMusicDestination(
    val trackId: String,
)
