package com.sona.core.network.firebase.auth

/** Authentication error with a user-facing message. */
class FirebaseAuthException(
    message: String,
    cause: Throwable? = null,
) : Exception(message, cause)
