package com.sona.core.network.audius.dto

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class JsonEnvelope(
    @SerializedName("data") val data: JsonElement? = null,
)
