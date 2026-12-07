package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class TrackIdDto(
    @SerializedName("track_id") val trackId: String? = null,
)
