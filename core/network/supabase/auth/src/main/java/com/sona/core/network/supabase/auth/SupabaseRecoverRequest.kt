package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

data class SupabaseRecoverRequest(
    @SerializedName("email") val email: String,
)
