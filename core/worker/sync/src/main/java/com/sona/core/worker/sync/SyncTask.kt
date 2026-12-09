package com.sona.core.worker.sync

/**
 * A unit of background work executed by [SyncWorker].
 *
 * Feature modules register their own tasks in [SyncTaskRegistry] instead of
 * hard-coding every sync operation inside the worker.
 */
interface SyncTask {
    val name: String

    suspend fun sync(): SyncResult
}
