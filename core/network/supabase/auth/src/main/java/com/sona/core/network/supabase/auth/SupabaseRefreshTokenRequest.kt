package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

data class SupabaseRefreshTokenRequest(
    @SerializedName("refresh_token") val refreshToken: String,
)
