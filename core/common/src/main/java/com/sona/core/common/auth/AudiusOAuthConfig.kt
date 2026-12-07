package com.sona.core.common.auth

/**
 * Configuration for Audius OAuth 2.0 (Authorization Code + PKCE).
 *
 * [API_KEY] is optional. Leave it blank to use the read-only `app_name` flow,
 * which does not require a developer API key. Register [REDIRECT_URI] in the
 * Audius developer app before signing in.
 */
object AudiusOAuthConfig {
    const val API_KEY: String = ""
    const val APP_NAME: String = "Sona"
    const val REDIRECT_URI: String = "sona://oauth/callback"
    const val SCOPE: String = "read"
    const val AUTHORIZE_ENDPOINT: String = "https://api.audius.co/v1/oauth/authorize"

    val hasApiKey: Boolean get() = API_KEY.isNotBlank()
    val clientId: String get() = API_KEY.ifBlank { APP_NAME }
}
