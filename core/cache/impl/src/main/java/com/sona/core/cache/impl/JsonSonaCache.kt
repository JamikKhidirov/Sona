package com.sona.core.cache.impl

import com.google.gson.Gson
import com.sona.core.cache.api.CacheTtl
import com.sona.core.cache.api.SonaCache

/** Typed facade over [SonaCache] that serializes values with Gson. */
class JsonSonaCache(
    private val cache: SonaCache,
    private val gson: Gson,
) {

    suspend fun <T> get(key: String, type: Class<T>): T? {
        val raw = cache.get(key) ?: return null
        return runCatching { gson.fromJson(raw, type) }.getOrNull()
    }

    suspend fun put(key: String, value: Any, ttlMillis: Long = CacheTtl.MEDIUM) {
        cache.put(key, gson.toJson(value), ttlMillis)
    }

    suspend fun remove(key: String) = cache.remove(key)

    suspend fun clear() = cache.clear()
}
