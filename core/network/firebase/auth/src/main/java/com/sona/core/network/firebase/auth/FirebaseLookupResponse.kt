package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseLookupResponse(
    @SerializedName("users") val users: List<FirebaseUserDto>? = null,
    @SerializedName("kind") val kind: String? = null,
)
