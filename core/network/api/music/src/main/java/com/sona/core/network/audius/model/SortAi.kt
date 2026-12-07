package com.sona.core.network.audius.model

import com.google.gson.annotations.SerializedName

/** Sort option for AI attributed tracks. */
enum class SortAi {
    @SerializedName("date")
    DATE,

    @SerializedName("plays")
    PLAYS,
}
