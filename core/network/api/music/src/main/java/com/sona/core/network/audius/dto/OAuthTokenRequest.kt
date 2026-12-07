package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class OAuthTokenRequest(
    @SerializedName("grant_type") val grantType: String,
    @SerializedName("code") val code: String? = null,
    @SerializedName("code_verifier") val codeVerifier: String? = null,
    @SerializedName("client_id") val clientId: String? = null,
    @SerializedName("redirect_uri") val redirectUri: String? = null,
    @SerializedName("refresh_token") val refreshToken: String? = null,
)
