package com.sona.core.network.audius.model

import com.google.gson.annotations.SerializedName

/** Filter used by the AI attributed tracks endpoint. */
enum class FilterTracksLimited {
    @SerializedName("all")
    ALL,

    @SerializedName("public")
    PUBLIC,
}
