package com.sona.core.cache.impl

import com.google.gson.Gson
import com.sona.core.cache.api.CacheEntry
import com.sona.core.cache.api.SonaCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest

/**
 * Disk-backed cache that survives process death.
 *
 * Each value is written to its own JSON file named after a SHA-256 hash of the
 * key, so arbitrary keys (URLs, ids, queries) are safe on every filesystem.
 */
class FileSonaCache(
    private val directory: File,
    private val gson: Gson,
    private val clock: () -> Long = { System.currentTimeMillis() },
) : SonaCache {

    private val mutex = Mutex()

    override suspend fun get(key: String): String? = withContext(Dispatchers.IO) {
        mutex.withLock {
            val file = fileFor(key)
            if (!file.exists()) return@withLock null

            val stored = runCatching {
                gson.fromJson(file.readText(), Stored::class.java)
            }.getOrNull()

            if (stored == null || stored.key != key || isExpired(stored)) {
                file.delete()
                null
            } else {
                stored.value
            }
        }
    }

    override suspend fun put(key: String, value: String, ttlMillis: Long) =
        withContext(Dispatchers.IO) {
            mutex.withLock {
                val entry = CacheEntry.create(value = value, now = clock(), ttlMillis = ttlMillis)
                val stored = Stored(
                    key = key,
                    value = entry.value,
                    storedAt = entry.storedAt,
                    expiresAt = entry.expiresAt,
                )
                if (!directory.exists()) directory.mkdirs()
                fileFor(key).writeText(gson.toJson(stored))
            }
        }

    override suspend fun remove(key: String) = withContext(Dispatchers.IO) {
        mutex.withLock {
            fileFor(key).delete()
            Unit
        }
    }

    override suspend fun clear() = withContext(Dispatchers.IO) {
        mutex.withLock {
            directory.listFiles()?.forEach { it.delete() }
            Unit
        }
    }

    override suspend fun keys(): Set<String> = withContext(Dispatchers.IO) {
        mutex.withLock {
            directory.listFiles()
                ?.filter { it.isFile && it.name.endsWith(EXTENSION) }
                ?.mapNotNull { file ->
                    val stored = runCatching {
                        gson.fromJson(file.readText(), Stored::class.java)
                    }.getOrNull()
                    if (stored == null || isExpired(stored)) {
                        file.delete()
                        null
                    } else {
                        stored.key
                    }
                }
                ?.toSet()
                .orEmpty()
        }
    }

    private fun isExpired(stored: Stored): Boolean =
        stored.expiresAt > 0 && clock() >= stored.expiresAt

    private fun fileFor(key: String): File = File(directory, "${sha256(key)}$EXTENSION")

    private fun sha256(value: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(value.toByteArray(Charsets.UTF_8))
            .joinToString(separator = "") { byte -> "%02x".format(byte) }

    private data class Stored(
        val key: String,
        val value: String,
        val storedAt: Long,
        val expiresAt: Long,
    )

    private companion object {
        const val EXTENSION = ".cache"
    }
}
