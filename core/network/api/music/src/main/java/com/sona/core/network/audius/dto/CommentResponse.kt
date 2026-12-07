package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class CommentResponse(
    @SerializedName("data") val data: CommentDto? = null,
)
