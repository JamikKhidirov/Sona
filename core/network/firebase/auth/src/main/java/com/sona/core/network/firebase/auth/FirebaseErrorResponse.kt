package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseErrorResponse(
    @SerializedName("error") val error: FirebaseErrorDto? = null,
)

data class FirebaseErrorDto(
    @SerializedName("code") val code: Int? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("status") val status: String? = null,
)
