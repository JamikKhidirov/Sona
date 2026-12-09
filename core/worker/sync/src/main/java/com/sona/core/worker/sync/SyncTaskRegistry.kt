package com.sona.core.worker.sync

import javax.inject.Inject
import javax.inject.Singleton

/** Thread-safe registry of sync tasks contributed by feature modules. */
@Singleton
class SyncTaskRegistry @Inject constructor() {

    private val lock = Any()
    private val tasks = linkedMapOf<String, SyncTask>()

    fun register(task: SyncTask) {
        synchronized(lock) {
            tasks[task.name] = task
        }
    }

    fun unregister(name: String) {
        synchronized(lock) {
            tasks.remove(name)
        }
    }

    fun snapshot(): List<SyncTask> = synchronized(lock) {
        tasks.values.toList()
    }

    fun clear() {
        synchronized(lock) {
            tasks.clear()
        }
    }
}
