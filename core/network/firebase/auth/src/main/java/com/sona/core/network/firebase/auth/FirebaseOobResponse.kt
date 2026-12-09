package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseOobResponse(
    @SerializedName("email") val email: String? = null,
)
