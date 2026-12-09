package com.sona.core.worker.sync

/** Aggregated result of one worker run. */
data class SyncSummary(
    val results: List<SyncResult> = emptyList(),
) {
    val failures: Int get() = results.count { !it.success }
    val retryableFailures: Int get() = results.count { !it.success && it.retryable }
    val totalItems: Int get() = results.filter { it.success }.sumOf { it.items }
    val isSuccessful: Boolean get() = results.all { it.success }
}
