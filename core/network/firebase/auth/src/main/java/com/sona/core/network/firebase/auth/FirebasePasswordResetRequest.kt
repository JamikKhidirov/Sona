package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebasePasswordResetRequest(
    @SerializedName("requestType") val requestType: String = "PASSWORD_RESET",
    @SerializedName("email") val email: String,
)
