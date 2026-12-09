package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseRefreshTokenRequest(
    @SerializedName("grant_type") val grantType: String = "refresh_token",
    @SerializedName("refresh_token") val refreshToken: String,
)
