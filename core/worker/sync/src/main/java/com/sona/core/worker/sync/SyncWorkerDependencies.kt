package com.sona.core.worker.sync

/**
 * Bridge between Dagger-managed dependencies and WorkManager-instantiated
 * workers.
 *
 * WorkManager creates [SyncWorker] reflectively, so the application installs
 * the same [SyncTaskRegistry] instance that Dagger provides during startup.
 */
object SyncWorkerDependencies {

    @Volatile
    var registry: SyncTaskRegistry? = null
        private set

    fun install(registry: SyncTaskRegistry) {
        this.registry = registry
    }

    fun reset() {
        registry = null
    }
}
