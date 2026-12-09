package com.sona.core.worker.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf

/**
 * Periodically runs every registered [SyncTask] and reports the aggregate
 * result back to WorkManager.
 */
class SyncWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val registry = SyncWorkerDependencies.registry ?: return Result.success()
        val results = registry.snapshot().map { task ->
            runCatching { task.sync() }.getOrElse { error ->
                SyncResult.failure(
                    task = task.name,
                    message = error.message ?: "Sync task crashed",
                    retryable = true,
                )
            }
        }
        val summary = SyncSummary(results)

        return if (summary.retryableFailures > 0) {
            Result.retry()
        } else {
            Result.success(
                workDataOf(
                    KEY_FAILURES to summary.failures,
                    KEY_TOTAL_ITEMS to summary.totalItems,
                    KEY_SUCCESS to summary.isSuccessful,
                ),
            )
        }
    }

    companion object {
        const val UNIQUE_WORK_NAME = "sona-periodic-sync"
        const val KEY_FAILURES = "failures"
        const val KEY_TOTAL_ITEMS = "total_items"
        const val KEY_SUCCESS = "success"
    }
}
