package me.carleslc.kotlinextensions.bytes

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class MemorySizeExtensionsKtTest {

    @Test
    fun `bits and bytes`() {
        assertEquals(8L, 1.byte.toBits)
        assertEquals(1L, 8.bits.toBytes)
        assertEquals(0L, 7.bits.toBytes)
        assertEquals(16L, 2L.bytes.toBits)
        assertEquals(1.bit, 1L.bit)
    }

    @Test
    fun `binary units are powers of 1024`() {
        assertEquals(1024L, 1.KiB.toBytes)
        assertEquals(1024L, 1.MiB.toKibibytes)
        assertEquals(1024L, 1.GiB.toMebibytes)
        assertEquals(1024L, 1.TiB.toGibibytes)
        assertEquals(1024L, 1.PiB.toTebibytes)
        assertEquals(1L shl 50, 1.PiB.toBytes)
    }

    @Test
    fun `decimal units are powers of 1000`() {
        assertEquals(1000L, 1.KB.toBytes)
        assertEquals(1000L, 1.MB.toKiloBytes)
        assertEquals(1000L, 1.GB.toMegaBytes)
        assertEquals(1000L, 1.TB.toGigabytes)
        assertEquals(1000L, 1.PB.toTerabytes)
        assertEquals(1_000_000_000_000_000L, 1L.PB.toBytes)
    }

    @Test
    fun `aliases are equivalent`() {
        assertEquals(2.kibibytes, 2.kibibyte)
        assertEquals(2.kibibytes, 2.KiB)
        assertEquals(2.kilobytes, 2.KB)
        assertEquals(3L.mebibytes, 3.MiB)
        assertEquals(3L.megabytes, 3.MB)
        assertEquals(4L.gibibytes, 4.GiB)
        assertEquals(4L.gigabytes, 4.GB)
        assertEquals(5L.tebibytes, 5.TiB)
        assertEquals(5L.terabytes, 5.TB)
        assertEquals(6L.pebibytes, 6.PiB)
        assertEquals(6L.petabytes, 6.PB)
        assertEquals(7.bytes, 7.B)
    }

    @Test
    fun `short property names match the long ones`() {
        val value = 3.PiB

        assertEquals(value.toBytes, value.B)
        assertEquals(value.toKibibytes, value.KiB)
        assertEquals(value.toKiloBytes, value.KB)
        assertEquals(value.toMebibytes, value.MiB)
        assertEquals(value.toMegaBytes, value.MB)
        assertEquals(value.toGibibytes, value.GiB)
        assertEquals(value.toGigabytes, value.GB)
        assertEquals(value.toTebibytes, value.TiB)
        assertEquals(value.toTerabytes, value.TB)
        assertEquals(value.toPebibytes, value.PiB)
        assertEquals(value.toPetabytes, value.PB)
    }

    @Test
    fun `conversions to bigger units are truncated`() {
        assertEquals(0L, 1023.B.KiB)
        assertEquals(1L, 1500.B.KB)
        assertEquals(1L, 2047.KiB.MiB)
    }

    @Test
    fun operators() {
        assertEquals(1536.B, 1.KiB + 512.B)
        assertEquals(1000.B, 1.KiB - 24.B)
        assertEquals(3.KB, 1.KB * 3)
        assertEquals(1.KB, 3.KB / 3)
        assertEquals(1024L, 1.MiB / 1.KiB)
    }

    @Test
    fun `getMemoryUsage with default format`() {
        val (percent, message) = getMemoryUsage()

        assertTrue(percent in 0..100)
        assertTrue(message.endsWith("MB in use ($percent%)"), message)
    }

    @Test
    fun `getMemoryUsage with custom transform`() {
        val (percent, message) = getMemoryUsage { total, free, max, usage, usagePercent ->
            assertEquals(total - free, usage)
            assertTrue(usage <= max)
            "$usagePercent"
        }

        assertEquals(percent.toString(), message)
    }
}
