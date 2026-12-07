package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class ArtworkDto(
    @SerializedName("150x150") val small: String? = null,
    @SerializedName("480x480") val medium: String? = null,
    @SerializedName("1000x1000") val large: String? = null,
    @SerializedName("mirrors") val mirrors: List<String>? = null,
)
