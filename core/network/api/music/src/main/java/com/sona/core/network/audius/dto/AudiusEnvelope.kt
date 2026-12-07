package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class AudiusEnvelope<T>(
    @SerializedName("data") val data: T? = null,
)
