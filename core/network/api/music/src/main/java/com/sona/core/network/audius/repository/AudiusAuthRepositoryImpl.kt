package com.sona.core.network.audius.repository

import android.util.Base64
import com.sona.core.common.auth.AudiusAuthRepository
import com.sona.core.common.auth.AudiusOAuthConfig
import com.sona.core.common.domain.repository.SettingsRepository
import com.sona.core.common.model.Artist
import com.sona.core.network.audius.api.OAuthApi
import com.sona.core.network.audius.dto.OAuthRevokeRequest
import com.sona.core.network.audius.dto.OAuthTokenRequest
import com.sona.core.network.audius.mapper.toDomain
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
import java.security.MessageDigest
import java.security.SecureRandom
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudiusAuthRepositoryImpl @Inject constructor(
    private val oauthApi: OAuthApi,
    private val settingsRepository: SettingsRepository,
) : AudiusAuthRepository {

    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
    private val secureRandom = SecureRandom()

    private var pendingVerifier: String? = null
    private var pendingState: String? = null

    override suspend fun createAuthorizationUrl(): Result<String> = runCatching {
        val verifier = randomToken(64)
        val state = randomToken(24)
        pendingVerifier = verifier
        pendingState = state

        val credentialKey = if (AudiusOAuthConfig.hasApiKey) "api_key" else "app_name"
        val credentialValue = AudiusOAuthConfig.clientId

        "${AudiusOAuthConfig.AUTHORIZE_ENDPOINT}?" + listOf(
            "response_type" to "code",
            "scope" to AudiusOAuthConfig.SCOPE,
            credentialKey to credentialValue,
            "redirect_uri" to AudiusOAuthConfig.REDIRECT_URI,
            "state" to state,
            "code_challenge" to challenge(verifier),
            "code_challenge_method" to "S256",
            "response_mode" to "query",
        ).joinToString("&") { (key, value) -> "$key=${encode(value)}" }
    }

    override suspend fun completeAuthorization(code: String, state: String): Result<Unit> =
        withContext(dispatcher) {
            runCatching {
                val verifier = pendingVerifier ?: error("OAuth session expired, try again")
                val expectedState = pendingState ?: error("OAuth session expired, try again")
                if (state.isNotBlank() && state != expectedState) {
                    error("Security check failed: state mismatch")
                }

                val response = oauthApi.exchangeToken(
                    OAuthTokenRequest(
                        grantType = "authorization_code",
                        code = code,
                        codeVerifier = verifier,
                        clientId = AudiusOAuthConfig.clientId,
                        redirectUri = AudiusOAuthConfig.REDIRECT_URI,
                    ),
                )

                val accessToken = response.accessToken?.takeIf(String::isNotBlank)
                    ?: error(response.errorDescription ?: response.error ?: "Token exchange failed")

                settingsRepository.setApiToken(accessToken)
                settingsRepository.setRefreshToken(response.refreshToken.orEmpty())
                pendingVerifier = null
                pendingState = null
            }
        }

    override suspend fun signOut(): Result<Unit> = withContext(dispatcher) {
        runCatching {
            val refreshToken = settingsRepository.refreshToken()
            if (!refreshToken.isNullOrBlank()) {
                runCatching {
                    oauthApi.revokeToken(
                        OAuthRevokeRequest(
                            token = refreshToken,
                            clientId = AudiusOAuthConfig.clientId,
                        ),
                    )
                }
            }
            settingsRepository.setApiToken("")
            settingsRepository.setRefreshToken("")
        }
    }

    override suspend fun currentProfile(): Result<Artist> = withContext(dispatcher) {
        runCatching { oauthApi.currentUser().toDomain() }
    }

    private fun randomToken(byteCount: Int): String {
        val bytes = ByteArray(byteCount).also(secureRandom::nextBytes)
        return Base64.encodeToString(bytes, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun challenge(verifier: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(verifier.toByteArray(Charsets.US_ASCII))
        return Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun encode(value: String): String = URLEncoder.encode(value, "UTF-8")
}
