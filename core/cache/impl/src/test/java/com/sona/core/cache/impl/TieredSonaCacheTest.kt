package com.sona.core.cache.impl

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TieredSonaCacheTest {

    private val memory = InMemorySonaCache()
    private val disk = InMemorySonaCache()
    private val cache = TieredSonaCache(memory = memory, disk = disk)

    @Test
    fun disk_hit_is_promoted_into_memory() = runTest {
        disk.put("key", "from-disk")

        assertEquals("from-disk", cache.get("key"))
        assertEquals("from-disk", memory.get("key"))
    }

    @Test
    fun writes_and_removals_reach_both_layers() = runTest {
        cache.put("key", "value")

        assertEquals("value", memory.get("key"))
        assertEquals("value", disk.get("key"))

        cache.remove("key")
        assertNull(memory.get("key"))
        assertNull(disk.get("key"))
    }

    @Test
    fun keys_are_the_union_of_both_layers() = runTest {
        memory.put("memory", "1")
        disk.put("disk", "2")

        assertEquals(setOf("memory", "disk"), cache.keys())
    }

    @Test
    fun clear_empties_both_layers() = runTest {
        memory.put("memory", "1")
        disk.put("disk", "2")

        cache.clear()

        assertEquals(emptySet<String>(), cache.keys())
    }
}
