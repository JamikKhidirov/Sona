package com.sona.core.network.audius.api

import com.sona.core.network.audius.dto.MeDto
import com.sona.core.network.audius.dto.OAuthRevokeRequest
import com.sona.core.network.audius.dto.OAuthTokenDto
import com.sona.core.network.audius.dto.OAuthTokenRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Audius OAuth 2.0 Authorization Code + PKCE endpoints.
 * Docs: https://docs.audius.co/developers/guides/log-in-with-audius
 */
interface OAuthApi {

    @POST("oauth/token")
    suspend fun exchangeToken(@Body body: OAuthTokenRequest): OAuthTokenDto

    @POST("oauth/revoke")
    suspend fun revokeToken(@Body body: OAuthRevokeRequest): Response<Unit>

    @GET("me")
    suspend fun currentUser(): MeDto
}
