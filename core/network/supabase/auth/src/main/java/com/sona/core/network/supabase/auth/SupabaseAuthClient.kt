package com.sona.core.network.supabase.auth

import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.HttpException
import retrofit2.Response

/**
 * Small coroutine facade over [SupabaseAuthApi].
 *
 * Successful calls return plain session models, failures always carry a
 * [SupabaseAuthException] with a message that can be shown directly in the UI.
 */
class SupabaseAuthClient(
    private val api: SupabaseAuthApi,
    private val config: SupabaseAuthConfig,
    private val gson: Gson = Gson(),
) {

    suspend fun signIn(email: String, password: String): Result<SupabaseSession> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.signInWithPassword(
                    anonKey = config.anonKey,
                    grantType = GRANT_PASSWORD,
                    body = SupabasePasswordGrantRequest(email = email.trim(), password = password),
                )
            }.orSupabaseError()
        }

    suspend fun signUp(
        email: String,
        password: String,
        data: Map<String, Any>? = null,
    ): Result<SupabaseSession> = withContext(Dispatchers.IO) {
        runCatching {
            api.signUp(
                anonKey = config.anonKey,
                body = SupabaseSignUpRequest(email = email.trim(), password = password, data = data),
            ).toSession()
        }.orSupabaseError()
    }

    suspend fun refreshSession(refreshToken: String): Result<SupabaseSession> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.refreshToken(
                    anonKey = config.anonKey,
                    grantType = GRANT_REFRESH,
                    body = SupabaseRefreshTokenRequest(refreshToken = refreshToken),
                )
            }.orSupabaseError()
        }

    suspend fun recoverPassword(email: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            api.recover(
                anonKey = config.anonKey,
                body = SupabaseRecoverRequest(email = email.trim()),
            ).requireSuccess()
        }.orSupabaseError()
    }

    suspend fun currentUser(accessToken: String): Result<SupabaseUser> =
        withContext(Dispatchers.IO) {
            runCatching {
                api.getUser(
                    anonKey = config.anonKey,
                    bearer = accessToken.asBearer(),
                )
            }.orSupabaseError()
        }

    suspend fun signOut(accessToken: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            api.signOut(
                anonKey = config.anonKey,
                bearer = accessToken.asBearer(),
            ).requireSuccess()
        }.orSupabaseError()
    }

    private fun Response<ResponseBody>.requireSuccess() {
        if (isSuccessful) return
        throw SupabaseAuthException(errorMessage(errorBody()?.string()))
    }

    private fun <T> Result<T>.orSupabaseError(): Result<T> {
        val error = exceptionOrNull() ?: return this
        return Result.failure(SupabaseAuthException(error.toSupabaseMessage(), error))
    }

    private fun Throwable.toSupabaseMessage(): String {
        if (this is SupabaseAuthException) {
            return message ?: "Не удалось выполнить запрос к Supabase"
        }
        if (this is HttpException) {
            return errorMessage(runCatching { response()?.errorBody()?.string() }.getOrNull())
        }
        return message ?: "Не удалось выполнить запрос к Supabase"
    }

    private fun errorMessage(raw: String?): String {
        val parsed = raw
            ?.takeIf { it.isNotBlank() }
            ?.let { body -> runCatching { gson.fromJson(body, SupabaseErrorResponse::class.java) }.getOrNull() }
        return supabaseErrorMessage(
            code = parsed?.code ?: parsed?.error,
            description = parsed?.errorDescription ?: parsed?.msg ?: parsed?.message,
        )
    }

    private fun String.asBearer(): String =
        if (startsWith("Bearer ", ignoreCase = true)) this else "Bearer $this"

    private companion object {
        const val GRANT_PASSWORD = "password"
        const val GRANT_REFRESH = "refresh_token"
    }
}
