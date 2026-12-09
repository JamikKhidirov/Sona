package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

data class SupabasePasswordGrantRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
)
