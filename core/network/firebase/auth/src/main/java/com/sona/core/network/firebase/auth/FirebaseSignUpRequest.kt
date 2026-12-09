package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseSignUpRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("returnSecureToken") val returnSecureToken: Boolean = true,
)
