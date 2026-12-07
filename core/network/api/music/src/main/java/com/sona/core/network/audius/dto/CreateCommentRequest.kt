package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class CreateCommentRequest(
    @SerializedName("message") val message: String,
    @SerializedName("parent_id") val parentId: String? = null,
)
