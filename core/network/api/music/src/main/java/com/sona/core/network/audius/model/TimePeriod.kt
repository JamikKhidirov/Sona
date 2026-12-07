package com.sona.core.network.audius.model

import com.google.gson.annotations.SerializedName

/** Time window for trend endpoints. */
enum class TimePeriod {
    @SerializedName("week")
    WEEK,

    @SerializedName("month")
    MONTH,

    @SerializedName("year")
    YEAR,

    @SerializedName("allTime")
    ALL_TIME,
}
