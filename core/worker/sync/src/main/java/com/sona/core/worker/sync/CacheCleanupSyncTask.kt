package com.sona.core.worker.sync

import android.content.Context
import com.sona.core.common.di.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

/**
 * Real, self-contained sync task: removes stale entries from the application
 * cache so it does not grow forever.
 *
 * Only files older than [maxAgeMillis] are touched, which keeps active caches
 * used by the current session safe.
 */
class CacheCleanupSyncTask @Inject constructor(
    @ApplicationContext private val context: Context,
) : SyncTask {

    private val maxAgeMillis: Long = DEFAULT_MAX_AGE_MILLIS

    override val name: String = NAME

    override suspend fun sync(): SyncResult = withContext(Dispatchers.IO) {
        val removed = deleteFilesOlderThan(
            root = context.cacheDir,
            now = System.currentTimeMillis(),
            maxAgeMillis = maxAgeMillis,
        )
        SyncResult.success(task = name, items = removed)
    }

    companion object {
        const val NAME = "cache-cleanup"
        const val DEFAULT_MAX_AGE_MILLIS = 7L * 24 * 60 * 60 * 1_000
    }
}

/**
 * Deletes files under [root] whose last modification is older than
 * [maxAgeMillis] and then removes directories that became empty.
 */
internal fun deleteFilesOlderThan(
    root: File?,
    now: Long,
    maxAgeMillis: Long,
): Int {
    if (root == null || !root.exists()) return 0

    var removed = 0
    root.walkBottomUp().forEach { file ->
        when {
            file == root -> Unit
            file.isFile && now - file.lastModified() > maxAgeMillis -> {
                if (file.delete()) removed++
            }
            file.isDirectory && file.list()?.isEmpty() == true -> file.delete()
        }
    }
    return removed
}
