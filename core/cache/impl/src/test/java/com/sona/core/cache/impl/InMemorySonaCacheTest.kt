package com.sona.core.cache.impl

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InMemorySonaCacheTest {

    private var now = 1_000L
    private val cache = InMemorySonaCache(clock = { now })

    @Test
    fun put_and_get_round_trips_value() = runTest {
        cache.put("track:1", "value")

        assertEquals("value", cache.get("track:1"))
        assertNull(cache.get("missing"))
    }

    @Test
    fun expired_entry_is_not_returned_and_is_removed() = runTest {
        cache.put("short", "value", ttlMillis = 100)

        now += 99
        assertEquals("value", cache.get("short"))

        now += 1
        assertNull(cache.get("short"))
        assertTrue(cache.keys().isEmpty())
    }

    @Test
    fun non_positive_ttl_never_expires() = runTest {
        cache.put("forever", "value", ttlMillis = 0)

        now += 10_000_000
        assertEquals("value", cache.get("forever"))
    }

    @Test
    fun remove_and_clear_drop_entries() = runTest {
        cache.put("a", "1")
        cache.put("b", "2")

        cache.remove("a")
        assertNull(cache.get("a"))
        assertEquals(setOf("b"), cache.keys())

        cache.clear()
        assertTrue(cache.keys().isEmpty())
    }

    @Test
    fun keys_prune_expired_records() = runTest {
        cache.put("one", "1", ttlMillis = 50)
        cache.put("two", "2", ttlMillis = 0)

        now += 50

        assertEquals(setOf("two"), cache.keys())
    }

    @Test
    fun least_recently_used_entry_is_evicted() = runTest {
        val small = InMemorySonaCache(maxEntries = 2, clock = { now })
        small.put("a", "1")
        small.put("b", "2")
        small.get("a")
        small.put("c", "3")

        assertEquals(setOf("a", "c"), small.keys())
        assertNull(small.get("b"))
    }
}
