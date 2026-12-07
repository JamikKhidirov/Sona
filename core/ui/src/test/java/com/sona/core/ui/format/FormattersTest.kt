package com.sona.core.ui.format

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FormattersTest {

    @Test
    fun duration_formats_minutes_and_hours() {
        assertEquals("0:00", formatDuration(0))
        assertEquals("0:59", formatDuration(59))
        assertEquals("1:00", formatDuration(60))
        assertEquals("3:25", formatDuration(205))
        assertEquals("59:59", formatDuration(3_599))
        assertEquals("1:00:00", formatDuration(3_600))
        assertEquals("1:01:01", formatDuration(3_661))
        assertEquals("23:59:59", formatDuration(86_399))
    }

    @Test
    fun duration_never_returns_negative_values() {
        assertEquals("0:00", formatDuration(-1))
        assertEquals("0:00", formatDuration(-3_600))
    }

    @Test
    fun count_uses_short_suffixes() {
        assertEquals("0", formatCount(0))
        assertEquals("999", formatCount(999))
        assertEquals("1K", formatCount(1_000))
        assertEquals("1.5K", formatCount(1_500))
        assertEquals("1.5K", formatCount(1_499))
        assertEquals("2M", formatCount(2_000_000))
        assertEquals("1.1M", formatCount(1_050_000))
        assertEquals("1B", formatCount(1_000_000_000))
        assertEquals("2.5B", formatCount(2_500_000_000))
    }

    @Test
    fun count_rounds_to_one_decimal_and_drops_trailing_zero() {
        assertEquals("1K", formatCount(1_000))
        assertEquals("1.2K", formatCount(1_240))
        assertEquals("1.3K", formatCount(1_250))
    }

    @Test
    fun greeting_maps_every_hour_bucket() {
        assertEquals("Звуки поздней ночи", greetingForHour(0))
        assertEquals("Звуки поздней ночи", greetingForHour(4))
        assertEquals("Доброе утро", greetingForHour(5))
        assertEquals("Доброе утро", greetingForHour(11))
        assertEquals("Добрый день", greetingForHour(12))
        assertEquals("Добрый день", greetingForHour(17))
        assertEquals("Добрый вечер", greetingForHour(18))
        assertEquals("Добрый вечер", greetingForHour(22))
        assertEquals("Звуки поздней ночи", greetingForHour(23))
    }

    @Test
    fun greeting_for_now_is_one_of_the_known_buckets() {
        val greeting = greetingForNow()

        assertTrue(
            greeting in setOf(
                "Доброе утро",
                "Добрый день",
                "Добрый вечер",
                "Звуки поздней ночи",
            ),
        )
    }
}
