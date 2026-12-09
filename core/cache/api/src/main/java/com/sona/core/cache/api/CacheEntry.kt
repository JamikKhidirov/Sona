package com.sona.core.cache.api

/** A single cache record with its absolute expiration timestamp. */
data class CacheEntry(
    val value: String,
    val storedAt: Long,
    val expiresAt: Long,
) {
    fun isExpired(now: Long): Boolean = expiresAt > 0 && now >= expiresAt

    companion object {
        /** Builds an entry; [ttlMillis] <= 0 disables expiration. */
        fun create(value: String, now: Long, ttlMillis: Long): CacheEntry = CacheEntry(
            value = value,
            storedAt = now,
            expiresAt = if (ttlMillis > 0) now + ttlMillis else 0L,
        )
    }
}
