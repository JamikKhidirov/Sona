package com.sona.core.cache.api

/**
 * Small asynchronous key/value cache used by repositories that want to avoid
 * repeating an expensive network call.
 *
 * Values are stored as strings so the contract does not depend on Android or a
 * concrete JSON library. Typed helpers live in `core:cache:impl`.
 */
interface SonaCache {

    /** Returns the cached value or `null` when the key is missing or expired. */
    suspend fun get(key: String): String?

    /**
     * Stores [value] under [key].
     *
     * @param ttlMillis time-to-live in milliseconds; a non-positive value means
     * "never expires".
     */
    suspend fun put(key: String, value: String, ttlMillis: Long = CacheTtl.MEDIUM)

    suspend fun remove(key: String)

    suspend fun clear()

    /** Keys that are currently stored, including the ones that may be stale. */
    suspend fun keys(): Set<String>
}
