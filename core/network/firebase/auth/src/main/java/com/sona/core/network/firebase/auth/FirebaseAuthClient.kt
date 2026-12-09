package com.sona.core.network.firebase.auth

import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

/**
 * Thin, testable wrapper around [FirebaseAuthApi].
 *
 * Every method returns a [Result] and never leaks Retrofit exceptions: raw
 * Identity Toolkit error codes are translated into readable messages.
 */
class FirebaseAuthClient(
    private val api: FirebaseAuthApi,
    private val config: FirebaseAuthConfig,
    private val gson: Gson = Gson(),
) {

    suspend fun signIn(email: String, password: String): Result<FirebaseSession> =
        authCall {
            api.signInWithPassword(
                apiKey = config.apiKey,
                body = FirebasePasswordSignInRequest(email = email.trim(), password = password),
            )
        }

    suspend fun signUp(email: String, password: String): Result<FirebaseSession> =
        authCall {
            api.signUp(
                apiKey = config.apiKey,
                body = FirebaseSignUpRequest(email = email.trim(), password = password),
            )
        }

    suspend fun refreshSession(refreshToken: String): Result<FirebaseSession> =
        authCall {
            api.refreshToken(
                apiKey = config.apiKey,
                body = FirebaseRefreshTokenRequest(refreshToken = refreshToken),
            )
        }

    suspend fun sendPasswordReset(email: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            api.sendPasswordReset(
                apiKey = config.apiKey,
                body = FirebasePasswordResetRequest(email = email.trim()),
            )
            Unit
        }.orFirebaseError()
    }

    suspend fun lookupUser(idToken: String): Result<FirebaseUserDto?> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.lookup(
                    apiKey = config.apiKey,
                    body = FirebaseLookupRequest(idToken = idToken),
                ).users?.firstOrNull()
            }.orFirebaseError()
        }

    private suspend fun authCall(
        block: suspend () -> FirebaseAuthResponse,
    ): Result<FirebaseSession> = withContext(Dispatchers.IO) {
        runCatching { block().toSession() }.orFirebaseError()
    }

    private fun <T> Result<T>.orFirebaseError(): Result<T> {
        val error = exceptionOrNull() ?: return this
        return Result.failure(FirebaseAuthException(error.toFirebaseMessage(), error))
    }

    private fun Throwable.toFirebaseMessage(): String {
        if (this is HttpException) {
            val raw = runCatching { response()?.errorBody()?.string() }.getOrNull()
            val code = raw
                ?.let { body -> runCatching { gson.fromJson(body, FirebaseErrorResponse::class.java) }.getOrNull() }
                ?.error
                ?.message
            return firebaseErrorMessage(code)
        }
        return message ?: "Не удалось выполнить запрос к Firebase"
    }
}
