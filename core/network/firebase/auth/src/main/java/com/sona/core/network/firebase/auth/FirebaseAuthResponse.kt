package com.sona.core.network.firebase.auth

import com.google.gson.annotations.SerializedName

data class FirebaseAuthResponse(
    @SerializedName("localId") val localId: String? = null,
    @SerializedName("email") val email: String? = null,
    @SerializedName("displayName") val displayName: String? = null,
    @SerializedName("idToken") val idToken: String? = null,
    @SerializedName("refreshToken") val refreshToken: String? = null,
    @SerializedName("expiresIn") val expiresIn: String? = null,
    @SerializedName("registered") val registered: Boolean? = null,
)

/** Converts a raw REST payload into the stable app-facing session model. */
fun FirebaseAuthResponse.toSession(): FirebaseSession {
    val token = idToken?.takeIf { it.isNotBlank() }
        ?: error("Firebase response did not contain an idToken")
    return FirebaseSession(
        localId = localId.orEmpty(),
        email = email.orEmpty(),
        idToken = token,
        refreshToken = refreshToken.orEmpty(),
        expiresInSeconds = expiresIn?.toLongOrNull() ?: DEFAULT_EXPIRES_IN_SECONDS,
        displayName = displayName,
    )
}

private const val DEFAULT_EXPIRES_IN_SECONDS = 3_600L
