package com.sona.core.network.supabase.auth

/**
 * Configuration for Supabase Auth (GoTrue) REST endpoints.
 *
 * [url] is the project URL, for example `https://abcdefgh.supabase.co`.
 */
data class SupabaseAuthConfig(
    val url: String,
    val anonKey: String,
) {
    init {
        require(url.isNotBlank()) { "Supabase URL can't be blank" }
        require(anonKey.isNotBlank()) { "Supabase anon key can't be blank" }
    }

    /** Retrofit base URL; every API path is relative to `auth/v1/`. */
    val authBaseUrl: String
        get() = url.trimEnd('/') + "/" + AUTH_PATH

    companion object {
        const val AUTH_PATH = "auth/v1/"
    }
}
