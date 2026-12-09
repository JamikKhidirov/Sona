package com.sona.core.network.firebase.auth

/**
 * Configuration for the Firebase Identity Toolkit REST API.
 *
 * [apiKey] is the Web API key from the Firebase console, not a service account
 * key. [baseUrl] must end with a slash because it is used by Retrofit.
 */
data class FirebaseAuthConfig(
    val apiKey: String,
    val baseUrl: String = DEFAULT_BASE_URL,
) {
    init {
        require(apiKey.isNotBlank()) { "Firebase API key can't be blank" }
        require(baseUrl.endsWith("/")) { "Firebase base URL must end with '/'" }
    }

    companion object {
        const val DEFAULT_BASE_URL = "https://identitytoolkit.googleapis.com/"
    }
}
