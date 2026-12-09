package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

data class SupabaseSignUpRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("data") val data: Map<String, Any>? = null,
)
