package com.sona.core.common.auth

import com.sona.core.common.model.Artist

/**
 * Optional Audius OAuth integration. Read scope works with [AudiusOAuthConfig.APP_NAME];
 * write scope requires an Audius API key.
 */
interface AudiusAuthRepository {

    /** Builds the consent URL and remembers the PKCE verifier/state for the callback. */
    suspend fun createAuthorizationUrl(): Result<String>

    /** Exchanges the authorization code for tokens and stores them for the network layer. */
    suspend fun completeAuthorization(code: String, state: String): Result<Unit>

    /** Revokes the refresh token when possible and clears all stored credentials. */
    suspend fun signOut(): Result<Unit>

    /** Loads the signed-in profile via `GET /v1/me`. */
    suspend fun currentProfile(): Result<Artist>
}
