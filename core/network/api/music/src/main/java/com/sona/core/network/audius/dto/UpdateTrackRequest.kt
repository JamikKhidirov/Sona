package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class UpdateTrackRequest(
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("genre") val genre: String? = null,
    @SerializedName("mood") val mood: String? = null,
    @SerializedName("tags") val tags: String? = null,
    @SerializedName("is_unlisted") val isUnlisted: Boolean? = null,
    @SerializedName("is_streamable") val isStreamable: Boolean? = null,
)
