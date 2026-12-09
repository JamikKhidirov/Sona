package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

/**
 * Sign-up can return either a full session or a bare user when email
 * confirmation is enabled, so both shapes are normalized here.
 */
data class SupabaseSignUpResponse(
    @SerializedName("access_token") val accessToken: String? = null,
    @SerializedName("refresh_token") val refreshToken: String? = null,
    @SerializedName("token_type") val tokenType: String? = null,
    @SerializedName("expires_in") val expiresIn: Long = 0,
    @SerializedName("expires_at") val expiresAt: Long = 0,
    @SerializedName("user") val user: SupabaseUser? = null,
    @SerializedName("id") val id: String? = null,
    @SerializedName("email") val email: String? = null,
    @SerializedName("phone") val phone: String? = null,
    @SerializedName("role") val role: String? = null,
)

fun SupabaseSignUpResponse.toSession(): SupabaseSession = SupabaseSession(
    accessToken = accessToken,
    refreshToken = refreshToken,
    tokenType = tokenType,
    expiresIn = expiresIn,
    expiresAt = expiresAt,
    user = user ?: id?.let { userId ->
        SupabaseUser(
            id = userId,
            email = email,
            phone = phone,
            role = role,
        )
    },
)
