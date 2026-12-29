package me.carleslc.kotlinextensions.time

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import java.time.Duration
import java.util.concurrent.TimeUnit

class TimingExtensionsKtTest {

    @Test
    fun `millis and nanos`() {
        val before = System.currentTimeMillis()
        val millis = millis()
        assertTrue(millis in before..System.currentTimeMillis())

        val start = nanos()
        assertTrue(nanos() >= start)
    }

    @Test
    fun `durations between two instants`() {
        assertEquals(Duration.ofSeconds(2), Durations.between(1, 3, TimeUnit.SECONDS))
        assertEquals(Duration.ofMinutes(-1), Durations.between(5, 4, TimeUnit.MINUTES))
        assertEquals(Duration.ofNanos(150), Durations.betweenNanos(100, 250))
        assertEquals(Duration.ofMillis(-500), Durations.betweenMillis(1000, 500))
    }

    @Test
    fun `durations between large timestamps preserve the difference`() {
        assertEquals(Duration.ofDays(1), Durations.between(110_000, 110_001, TimeUnit.DAYS))
        assertEquals(Duration.ofSeconds(-1), Durations.between(Long.MAX_VALUE, Long.MAX_VALUE - 1, TimeUnit.SECONDS))
        assertEquals(Duration.ofMillis(Long.MAX_VALUE).plusMillis(1), Durations.betweenMillis(-1, Long.MAX_VALUE))
        assertEquals(Duration.ofNanos(Long.MAX_VALUE).plusNanos(1), Durations.betweenNanos(-1, Long.MAX_VALUE))
    }

    @Test
    fun `durations from an instant until now`() {
        val oneSecondAgo = System.currentTimeMillis() - 1000

        assertTrue(Durations.fromMillis(oneSecondAgo) >= Duration.ofSeconds(1))
        assertTrue(Durations.from(oneSecondAgo, TimeUnit.MILLISECONDS) >= Duration.ofSeconds(1))
        assertTrue(Durations.from(oneSecondAgo / 1000, TimeUnit.SECONDS) >= Duration.ofSeconds(1))
        assertTrue(Durations.fromSystemNanos(nanos()) >= Duration.ZERO)
    }

    @Test
    fun measure() {
        var called = false
        val duration = measure { called = true }

        assertTrue(called)
        assertFalse(duration.isNegative)
    }

    @Test
    fun measureAndReturn() {
        val (duration, result) = measureAndReturn { 42 }

        assertEquals(42, result)
        assertFalse(duration.isNegative)
    }

    @Test
    fun measureAndPrint() {
        val bytes = ByteArrayOutputStream()
        val result = PrintStream(bytes, true, Charsets.UTF_8.name()).use { out ->
            measureAndPrint(limit = TimeUnit.DAYS, transformation = { "took $it" }, outputStream = out) { "done" }
        }

        assertEquals("done", result)
        assertEquals("took 0 days" + System.lineSeparator(), bytes.toString(Charsets.UTF_8.name()))
    }

    @Test
    fun `humanize zero and small durations`() {
        assertEquals("0 nanoseconds", Duration.ZERO.humanize())
        assertEquals("1 nanosecond", Duration.ofNanos(1).humanize())
        assertEquals("1 microsecond 500 nanoseconds", Duration.ofNanos(1500).humanize())
    }

    @Test
    fun `humanize with several units`() {
        assertEquals("1 hour 2 minutes 5 seconds", Duration.ofSeconds(3725).humanize())
        assertEquals("2 days 3 hours 1 millisecond", Duration.ofDays(2).plusHours(3).plusMillis(1).humanize())
    }

    @Test
    fun `humanize exact units`() {
        assertEquals("1 day", Duration.ofDays(1).humanize())
        assertEquals("1 hour", Duration.ofHours(1).humanize())
        assertEquals("1 minute", Duration.ofMinutes(1).humanize())
        assertEquals("1 second", Duration.ofSeconds(1).humanize())
        assertEquals("1 millisecond", Duration.ofMillis(1).humanize())
        assertEquals("1 microsecond", Duration.ofNanos(1000).humanize())
        assertEquals("1 day 1 hour", Duration.ofDays(1).plusHours(1).humanize())
    }

    @Test
    fun `humanize ignores the sign`() {
        assertEquals("5 seconds", Duration.ofSeconds(-5).humanize())
    }

    @Test
    fun `humanize rounds the last unit`() {
        assertEquals("2 seconds", Duration.ofMillis(1500).humanize(limit = TimeUnit.SECONDS))
        assertEquals("1 minute 1 second", Duration.ofMillis(60_999).humanize(limit = TimeUnit.SECONDS))
        assertEquals("1 minute", Duration.ofMillis(60_001).humanize(limit = TimeUnit.SECONDS))
        assertEquals("1 minute 1 second", Duration.ofSeconds(61).humanize(limit = TimeUnit.SECONDS))
        assertEquals("2 minutes", Duration.ofSeconds(90).humanize(limit = TimeUnit.MINUTES))
        assertEquals("2 days", Duration.ofHours(36).humanize(limit = TimeUnit.DAYS))
        assertEquals("1 hour 5 minutes", Duration.ofMinutes(65).plusSeconds(10).humanize(limit = TimeUnit.MINUTES))
    }

    @Test
    fun `humanize with the short formatter`() {
        val formatter = TimeUnitFormatter.SHORT

        assertEquals("1d 2h 3m 4s", Duration.ofDays(1).plusHours(2).plusMinutes(3).plusSeconds(4).humanize(formatter = formatter))
        assertEquals("5ms 6us 7ns", Duration.ofNanos(5_006_007).humanize(formatter = formatter))
    }

    @Test
    fun `humanize with a transformation`() {
        assertEquals("took 1 second", Duration.ofSeconds(1).humanize(transformation = { "took $it" }))
    }

    @Test
    fun `TimeUnitFormatter singular and plural`() {
        val long = TimeUnitFormatter.LONG
        val short = TimeUnitFormatter.SHORT

        val units = mapOf(
            TimeUnit.DAYS to Triple("day", "days", "d"),
            TimeUnit.HOURS to Triple("hour", "hours", "h"),
            TimeUnit.MINUTES to Triple("minute", "minutes", "m"),
            TimeUnit.SECONDS to Triple("second", "seconds", "s"),
            TimeUnit.MILLISECONDS to Triple("millisecond", "milliseconds", "ms"),
            TimeUnit.MICROSECONDS to Triple("microsecond", "microseconds", "us"),
            TimeUnit.NANOSECONDS to Triple("nanosecond", "nanoseconds", "ns"),
        )

        units.forEach { (unit, names) ->
            val (singular, plural, shortName) = names
            assertEquals("1 $singular ", long.format(1, unit))
            assertEquals("-1 $singular ", long.format(-1, unit))
            assertEquals("2 $plural ", long.format(2, unit))
            assertEquals("0 $plural ", long.formatLast(0.0, unit))
            assertEquals("1$shortName ", short.format(1, unit))
            assertEquals("2$shortName ", short.format(2, unit))
            assertEquals("-1$shortName ", short.format(-1, unit))
        }
    }

    @Test
    fun `TimeUnitFormatter with other names and separator`() {
        val spanish = object : TimeUnitFormatter("día", "días", "hora", "horas", "minuto", "minutos", "segundo", "segundos",
            "milisegundo", "milisegundos", "microsegundo", "microsegundos", "nanosegundo", "nanosegundos", separator = "\u00A0") {}

        assertEquals("1\u00A0día 2\u00A0horas 1\u00A0minuto", Duration.ofDays(1).plusHours(2).plusMinutes(1).humanize(formatter = spanish))
    }
}
