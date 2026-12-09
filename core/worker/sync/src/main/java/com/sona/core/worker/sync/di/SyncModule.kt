package com.sona.core.worker.sync.di

import android.content.Context
import com.sona.core.common.di.ApplicationContext
import com.sona.core.worker.sync.CacheCleanupSyncTask
import com.sona.core.worker.sync.SyncScheduler
import com.sona.core.worker.sync.SyncTaskRegistry
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

/** Provides the sync registry, built-in tasks and the scheduler. */
@Module
object SyncModule {

    @Provides
    @Singleton
    fun provideSyncTaskRegistry(cacheCleanupTask: CacheCleanupSyncTask): SyncTaskRegistry =
        SyncTaskRegistry().also { registry -> registry.register(cacheCleanupTask) }

    @Provides
    @Singleton
    fun provideSyncScheduler(
        @ApplicationContext context: Context,
        registry: SyncTaskRegistry,
    ): SyncScheduler = SyncScheduler(context)
}
