package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class OAuthRevokeRequest(
    @SerializedName("token") val token: String,
    @SerializedName("client_id") val clientId: String? = null,
)
