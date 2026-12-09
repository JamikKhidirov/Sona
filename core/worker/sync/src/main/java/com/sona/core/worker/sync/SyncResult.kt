package com.sona.core.worker.sync

/**
 * Outcome of a single background sync task.
 *
 * [retryable] tells the worker whether WorkManager should apply its backoff
 * policy (for example after a network timeout) or leave the task alone.
 */
data class SyncResult(
    val task: String,
    val success: Boolean,
    val items: Int = 0,
    val message: String? = null,
    val retryable: Boolean = false,
) {
    companion object {
        fun success(task: String, items: Int = 0): SyncResult =
            SyncResult(task = task, success = true, items = items)

        fun failure(task: String, message: String?, retryable: Boolean = true): SyncResult =
            SyncResult(task = task, success = false, message = message, retryable = retryable)
    }
}
