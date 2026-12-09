package com.sona.core.network.firebase.auth

/** Authenticated Firebase session returned to the app layer. */
data class FirebaseSession(
    val localId: String,
    val email: String,
    val idToken: String,
    val refreshToken: String,
    val expiresInSeconds: Long,
    val displayName: String? = null,
) {
    val isSignedIn: Boolean get() = idToken.isNotBlank()
}
