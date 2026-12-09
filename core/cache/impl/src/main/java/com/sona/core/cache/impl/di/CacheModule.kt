package com.sona.core.cache.impl.di

import android.content.Context
import com.google.gson.Gson
import com.sona.core.cache.api.SonaCache
import com.sona.core.cache.impl.FileSonaCache
import com.sona.core.cache.impl.InMemorySonaCache
import com.sona.core.cache.impl.JsonSonaCache
import com.sona.core.cache.impl.TieredSonaCache
import com.sona.core.common.di.ApplicationContext
import dagger.Module
import dagger.Provides
import java.io.File
import javax.inject.Singleton

/** Provides a memory + disk cache under the application cache directory. */
@Module
object CacheModule {

    @Provides
    @Singleton
    fun provideFileCache(
        @ApplicationContext context: Context,
        gson: Gson,
    ): FileSonaCache = FileSonaCache(
        directory = File(context.cacheDir, DIRECTORY_NAME),
        gson = gson,
    )

    @Provides
    @Singleton
    fun provideSonaCache(fileCache: FileSonaCache): SonaCache =
        TieredSonaCache(memory = InMemorySonaCache(), disk = fileCache)

    @Provides
    @Singleton
    fun provideJsonSonaCache(cache: SonaCache, gson: Gson): JsonSonaCache =
        JsonSonaCache(cache = cache, gson = gson)

    private const val DIRECTORY_NAME = "sona-http-cache"
}
