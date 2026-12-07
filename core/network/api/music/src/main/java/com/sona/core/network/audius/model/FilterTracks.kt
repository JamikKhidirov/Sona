package com.sona.core.network.audius.model

import com.google.gson.annotations.SerializedName

/** Filter used by the `users/{id}/tracks` endpoint. */
enum class FilterTracks {
    @SerializedName("all")
    ALL,

    @SerializedName("public")
    PUBLIC,

    @SerializedName("unlisted")
    UNLISTED,
}
