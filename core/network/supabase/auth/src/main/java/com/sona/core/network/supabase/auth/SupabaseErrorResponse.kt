package com.sona.core.network.supabase.auth

import com.google.gson.annotations.SerializedName

data class SupabaseErrorResponse(
    @SerializedName("code") val code: String? = null,
    @SerializedName("error") val error: String? = null,
    @SerializedName("error_description") val errorDescription: String? = null,
    @SerializedName("msg") val msg: String? = null,
    @SerializedName("message") val message: String? = null,
)
