package com.sona.core.network.firebase.auth

/**
 * Identity Toolkit endpoints used by Sona.
 *
 * The module deliberately talks to the public REST API instead of pulling the
 * full Firebase SDK: email/password auth is the only capability needed here.
 */
interface FirebaseAuthApi {

    @retrofit2.http.POST("v1/accounts:signInWithPassword")
    suspend fun signInWithPassword(
        @retrofit2.http.Query("key") apiKey: String,
        @retrofit2.http.Body body: FirebasePasswordSignInRequest,
    ): FirebaseAuthResponse

    @retrofit2.http.POST("v1/accounts:signUp")
    suspend fun signUp(
        @retrofit2.http.Query("key") apiKey: String,
        @retrofit2.http.Body body: FirebaseSignUpRequest,
    ): FirebaseAuthResponse

    @retrofit2.http.POST("v1/token")
    suspend fun refreshToken(
        @retrofit2.http.Query("key") apiKey: String,
        @retrofit2.http.Body body: FirebaseRefreshTokenRequest,
    ): FirebaseAuthResponse

    @retrofit2.http.POST("v1/accounts:sendOobCode")
    suspend fun sendPasswordReset(
        @retrofit2.http.Query("key") apiKey: String,
        @retrofit2.http.Body body: FirebasePasswordResetRequest,
    ): FirebaseOobResponse

    @retrofit2.http.POST("v1/accounts:lookup")
    suspend fun lookup(
        @retrofit2.http.Query("key") apiKey: String,
        @retrofit2.http.Body body: FirebaseLookupRequest,
    ): FirebaseLookupResponse
}
