package com.sona.core.cache.impl

import com.sona.core.cache.api.CacheTtl
import com.sona.core.cache.api.SonaCache

/**
 * Two-level cache: a fast in-memory layer in front of a persistent one.
 *
 * Reads promote disk hits into memory; writes go to both layers. Promotion uses
 * [CacheTtl.MEDIUM] because the base [SonaCache] contract does not expose the
 * remaining lifetime of an entry.
 */
class TieredSonaCache(
    private val memory: SonaCache,
    private val disk: SonaCache,
) : SonaCache {

    override suspend fun get(key: String): String? {
        memory.get(key)?.let { return it }
        val fromDisk = disk.get(key) ?: return null
        memory.put(key, fromDisk, CacheTtl.MEDIUM)
        return fromDisk
    }

    override suspend fun put(key: String, value: String, ttlMillis: Long) {
        memory.put(key, value, ttlMillis)
        disk.put(key, value, ttlMillis)
    }

    override suspend fun remove(key: String) {
        memory.remove(key)
        disk.remove(key)
    }

    override suspend fun clear() {
        memory.clear()
        disk.clear()
    }

    override suspend fun keys(): Set<String> = memory.keys() + disk.keys()
}
