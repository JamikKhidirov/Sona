package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

/** Access + refresh token pair returned by GoTrue. */
data class SupabaseSession(
    @SerializedName("access_token") val accessToken: String? = null,
    @SerializedName("refresh_token") val refreshToken: String? = null,
    @SerializedName("token_type") val tokenType: String? = null,
    @SerializedName("expires_in") val expiresIn: Long = 0,
    @SerializedName("expires_at") val expiresAt: Long = 0,
    @SerializedName("user") val user: SupabaseUser? = null,
) {
    val isSignedIn: Boolean get() = !accessToken.isNullOrBlank()

    /** Header value ready for `Authorization`. */
    val bearerToken: String
        get() = "${tokenType?.takeIf { it.isNotBlank() } ?: "Bearer"} ${accessToken.orEmpty()}"
}
