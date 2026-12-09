package com.sona.core.network.supabase.auth

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Supabase Auth (GoTrue) REST endpoints.
 *
 * Every call sends the project anon key in the `apikey` header, and calls that
 * operate on a session also send `Authorization`.
 */
interface SupabaseAuthApi {

    @POST("token")
    suspend fun signInWithPassword(
        @Header("apikey") anonKey: String,
        @Query("grant_type") grantType: String,
        @Body body: SupabasePasswordGrantRequest,
    ): SupabaseSession

    @POST("signup")
    suspend fun signUp(
        @Header("apikey") anonKey: String,
        @Body body: SupabaseSignUpRequest,
    ): SupabaseSignUpResponse

    @POST("token")
    suspend fun refreshToken(
        @Header("apikey") anonKey: String,
        @Query("grant_type") grantType: String,
        @Body body: SupabaseRefreshTokenRequest,
    ): SupabaseSession

    @POST("recover")
    suspend fun recover(
        @Header("apikey") anonKey: String,
        @Body body: SupabaseRecoverRequest,
    ): Response<ResponseBody>

    @GET("user")
    suspend fun getUser(
        @Header("apikey") anonKey: String,
        @Header("Authorization") bearer: String,
    ): SupabaseUser

    @POST("logout")
    suspend fun signOut(
        @Header("apikey") anonKey: String,
        @Header("Authorization") bearer: String,
    ): Response<ResponseBody>
}
