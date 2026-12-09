package com.sona.core.cache.api

/** Ready-made time-to-live values for common repository caching needs. */
object CacheTtl {
    const val SHORT: Long = 30_000L
    const val MEDIUM: Long = 5 * 60_000L
    const val LONG: Long = 60 * 60_000L
    const val DAY: Long = 24 * 60 * 60_000L

    /** Disables expiration for the entry. */
    const val FOREVER: Long = 0L
}
