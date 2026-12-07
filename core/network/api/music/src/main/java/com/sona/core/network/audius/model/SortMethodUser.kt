package com.sona.core.network.audius.model

import com.google.gson.annotations.SerializedName

enum class SortMethodUser {
    @SerializedName("relevant")
    RELEVANT,

    @SerializedName("popular")
    POPULAR,

    @SerializedName("recent")
    RECENT,
}
