package com.sona.core.network.supabase.auth

/** Authentication error with a user-facing message. */
class SupabaseAuthException(
    message: String,
    cause: Throwable? = null,
) : Exception(message, cause)
