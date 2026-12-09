package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

/** Supabase user record returned next to a session. */
data class SupabaseUser(
    @SerializedName("id") val id: String = "",
    @SerializedName("email") val email: String? = null,
    @SerializedName("phone") val phone: String? = null,
    @SerializedName("role") val role: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("updated_at") val updatedAt: String? = null,
    @SerializedName("email_confirmed_at") val emailConfirmedAt: String? = null,
    @SerializedName("last_sign_in_at") val lastSignInAt: String? = null,
    @SerializedName("user_metadata") val userMetadata: Map<String, Any>? = null,
)
