package com.sona.core.worker.sync

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class CacheCleanupTest {

    @get:Rule
    val temporaryFolder = TemporaryFolder()

    private val now = 10_000_000L
    private val maxAge = 1_000L

    @Test
    fun old_files_are_deleted_and_fresh_files_are_kept() {
        val root = temporaryFolder.newFolder("cache")
        val old = File(root, "old.tmp").apply {
            writeText("old")
            setLastModified(now - maxAge - 1)
        }
        val fresh = File(root, "fresh.tmp").apply {
            writeText("fresh")
            setLastModified(now - 10)
        }

        val removed = deleteFilesOlderThan(root, now, maxAge)

        assertEquals(1, removed)
        assertFalse(old.exists())
        assertTrue(fresh.exists())
    }

    @Test
    fun nested_old_files_are_removed_and_empty_directories_disappear() {
        val root = temporaryFolder.newFolder("cache")
        val nested = File(root, "images").apply { mkdirs() }
        val old = File(nested, "cached.jpg").apply {
            writeText("bytes")
            setLastModified(now - maxAge - 5)
        }

        val removed = deleteFilesOlderThan(root, now, maxAge)

        assertEquals(1, removed)
        assertFalse(old.exists())
        assertFalse(nested.exists())
        assertTrue(root.exists())
    }

    @Test
    fun missing_directory_is_safe() {
        assertEquals(0, deleteFilesOlderThan(File(temporaryFolder.root, "absent"), now, maxAge))
        assertEquals(0, deleteFilesOlderThan(null, now, maxAge))
    }

    @Test
    fun summary_aggregates_results() {
        val summary = SyncSummary(
            listOf(
                SyncResult.success("a", items = 3),
                SyncResult.success("b", items = 2),
                SyncResult.failure("c", "offline", retryable = true),
                SyncResult.failure("d", "bad payload", retryable = false),
            ),
        )

        assertEquals(2, summary.failures)
        assertEquals(1, summary.retryableFailures)
        assertEquals(5, summary.totalItems)
        assertFalse(summary.isSuccessful)
        assertTrue(SyncSummary(listOf(SyncResult.success("x"))).isSuccessful)
    }
}
