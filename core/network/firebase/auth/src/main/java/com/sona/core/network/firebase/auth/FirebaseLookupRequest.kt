package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseLookupRequest(
    @SerializedName("idToken") val idToken: String,
)
