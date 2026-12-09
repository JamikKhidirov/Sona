package com.sona.core.cache.impl

import com.sona.core.cache.api.CacheEntry
import com.sona.core.cache.api.SonaCache
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Process-local cache with TTL and a bounded number of entries.
 *
 * Access order is tracked by a [LinkedHashMap] in access-order mode, so the
 * least recently used record is evicted when [maxEntries] is exceeded.
 *
 * [clock] is injectable to make expiration deterministic in tests.
 */
class InMemorySonaCache(
    private val maxEntries: Int = DEFAULT_MAX_ENTRIES,
    private val clock: () -> Long = { System.currentTimeMillis() },
) : SonaCache {

    private val mutex = Mutex()

    private val entries = object : LinkedHashMap<String, CacheEntry>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, CacheEntry>?): Boolean =
            size > maxEntries
    }

    override suspend fun get(key: String): String? = mutex.withLock {
        val entry = entries[key] ?: return@withLock null
        if (entry.isExpired(clock())) {
            entries.remove(key)
            null
        } else {
            entry.value
        }
    }

    override suspend fun put(key: String, value: String, ttlMillis: Long) = mutex.withLock {
        entries[key] = CacheEntry.create(value = value, now = clock(), ttlMillis = ttlMillis)
    }

    override suspend fun remove(key: String) = mutex.withLock {
        entries.remove(key)
        Unit
    }

    override suspend fun clear() = mutex.withLock {
        entries.clear()
    }

    override suspend fun keys(): Set<String> = mutex.withLock {
        val now = clock()
        entries.entries.removeAll { (_, entry) -> entry.isExpired(now) }
        entries.keys.toSet()
    }

    private companion object {
        const val DEFAULT_MAX_ENTRIES = 256
    }
}
