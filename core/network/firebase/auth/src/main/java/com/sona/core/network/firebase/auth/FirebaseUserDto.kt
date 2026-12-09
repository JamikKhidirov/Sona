package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseUserDto(
    @SerializedName("localId") val localId: String? = null,
    @SerializedName("email") val email: String? = null,
    @SerializedName("displayName") val displayName: String? = null,
    @SerializedName("photoUrl") val photoUrl: String? = null,
    @SerializedName("emailVerified") val emailVerified: Boolean? = null,
    @SerializedName("disabled") val disabled: Boolean? = null,
    @SerializedName("createdAt") val createdAt: String? = null,
    @SerializedName("lastLoginAt") val lastLoginAt: String? = null,
)
