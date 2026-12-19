package me.carleslc.kotlinextensions.conversions

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ConversionExtensionsKtTest {

    @Test
    fun `numbers to boolean`() {
        assertEquals(false, 0L.toBoolean())
        assertEquals(true, 5L.toBoolean())
        assertEquals(true, (-1L).toBoolean())

        assertEquals(false, 0.toBoolean())
        assertEquals(true, 42.toBoolean())

        assertEquals(false, 0.toByte().toBoolean())
        assertEquals(true, 1.toByte().toBoolean())

        assertEquals(false, 0.toShort().toBoolean())
        assertEquals(true, 1.toShort().toBoolean())

        assertEquals(false, 0.0.toBoolean())
        assertEquals(true, 0.5.toBoolean())

        assertEquals(false, 0f.toBoolean())
        assertEquals(true, (-0.5f).toBoolean())
    }

    @Test
    fun `boolean to numbers sets all bits for true`() {
        assertEquals(0L, false.toLong())
        assertEquals(-1L, true.toLong())
        assertEquals(false.toLong(), true.toLong().inv())

        assertEquals(0, false.toInt())
        assertEquals(-1, true.toInt())

        assertEquals(0.toByte(), false.toByte())
        assertEquals((-1).toByte(), true.toByte())

        assertEquals(0.toShort(), false.toShort())
        assertEquals((-1).toShort(), true.toShort())

        assertEquals(0.0, false.toDouble())
        assertEquals(-1.0, true.toDouble())

        assertEquals(0f, false.toFloat())
        assertEquals(-1f, true.toFloat())
    }

    @Test
    fun `boolean round trip`() {
        for (value in listOf(true, false)) {
            assertEquals(value, value.toLong().toBoolean())
            assertEquals(value, value.toInt().toBoolean())
            assertEquals(value, value.toShort().toBoolean())
            assertEquals(value, value.toByte().toBoolean())
            assertEquals(value, value.toDouble().toBoolean())
            assertEquals(value, value.toFloat().toBoolean())
        }
    }

    @Test
    fun toBits() {
        assertEquals(java.lang.Double.doubleToRawLongBits(1.5), 1.5.toBits())
        assertEquals(java.lang.Float.floatToRawIntBits(1.5f), 1.5f.toBits())
    }

    @Test
    fun toBinaryString() {
        assertEquals("101", 5.toBinaryString())
        assertEquals("101", 5L.toBinaryString())
        assertEquals("1".repeat(32), (-1).toBinaryString())
        assertEquals("1".repeat(64), (-1L).toBinaryString())
        assertEquals("111111100000000000000000000000", 1f.toBinaryString())
        assertEquals("11111111110000" + "0".repeat(48), 1.0.toBinaryString())
    }

    @Test
    fun `parse or null`() {
        assertEquals(12.toByte(), "12".toByteOrNull())
        assertNull("300".toByteOrNull())
        assertEquals(300.toShort(), "300".toShortOrNull())
        assertNull("40000".toShortOrNull())
        assertEquals(-42, "-42".toIntOrNull())
        assertNull("4.2".toIntOrNull())
        assertEquals(Long.MAX_VALUE, Long.MAX_VALUE.toString().toLongOrNull())
        assertNull("abc".toLongOrNull())
        assertEquals(1.5f, "1.5".toFloatOrNull())
        assertNull("one".toFloatOrNull())
        assertEquals(1000.0, "1e3".toDoubleOrNull())
        assertNull("".toDoubleOrNull())
        assertEquals(true, "TRUE".toBooleanOrNull())
        assertEquals(false, "False".toBooleanOrNull())
        assertNull("yes".toBooleanOrNull())
    }

    @Test
    fun `parse or default`() {
        assertEquals(0.toByte(), "x".toByteOrDefault())
        assertEquals(3.toByte(), "x".toByteOrDefault(3))
        assertEquals(0.toShort(), "x".toShortOrDefault())
        assertEquals(0, "x".toIntOrDefault())
        assertEquals(7, "x".toIntOrDefault(7))
        assertEquals(8, "8".toIntOrDefault(7))
        assertEquals(0L, "x".toLongOrDefault())
        assertEquals(0f, "x".toFloatOrDefault())
        assertEquals(0.0, "x".toDoubleOrDefault())
        assertEquals(2.5, "x".toDoubleOrDefault(2.5))
        assertEquals(false, "x".toBooleanOrDefault())
        assertEquals(true, "x".toBooleanOrDefault(true))
    }

    @Test
    fun `parse or run`() {
        assertEquals(3, "abc".toIntOrRun { it.length })
        assertEquals(5, "5".toIntOrRun { error("Not called") })
        assertEquals(1.toByte(), "a".toByteOrRun { it.length.toByte() })
        assertEquals(1.toShort(), "a".toShortOrRun { it.length.toShort() })
        assertEquals(1L, "a".toLongOrRun { it.length.toLong() })
        assertEquals(1f, "a".toFloatOrRun { it.length.toFloat() })
        assertEquals(1.0, "a".toDoubleOrRun { it.length.toDouble() })
        assertEquals(true, "a".toBooleanOrRun { it.isNotEmpty() })
    }

    @Test
    fun `parse or throw`() {
        val error = assertThrows(IllegalStateException::class.java) {
            "abc".toIntOrThrow { IllegalStateException("Invalid number: $this") }
        }
        assertEquals("Invalid number: abc", error.message)

        val exception = UnsupportedOperationException()
        assertSame(exception, assertThrows(UnsupportedOperationException::class.java) { "abc".toLongOrThrow(exception) })

        assertEquals(1.toByte(), "1".toByteOrThrow(exception))
        assertEquals(1.toShort(), "1".toShortOrThrow(exception))
        assertEquals(1, "1".toIntOrThrow(exception))
        assertEquals(1f, "1".toFloatOrThrow(exception))
        assertEquals(1.0, "1".toDoubleOrThrow(exception))
        assertEquals(true, "true".toBooleanOrThrow(exception))
        assertThrows(UnsupportedOperationException::class.java) { "x".toBooleanOrThrow(exception) }
    }

    @Test
    fun `any to numbers`() {
        val nothing: Any? = null
        val number: Any? = 4.7
        val text: Any? = "42"
        val decimalText: Any? = "3.9"
        val invalid: Any? = "abc"

        assertEquals(0, nothing.toInt())
        assertEquals(4, number.toInt())
        assertEquals(42, text.toInt())
        assertEquals(3, decimalText.toInt())
        assertEquals(0, invalid.toInt())

        assertEquals(0L, nothing.toLong())
        assertEquals(4L, number.toLong())
        assertEquals(42L, text.toLong())
        assertEquals(0L, invalid.toLong())

        assertEquals(0.toByte(), nothing.toByte())
        assertEquals(42.toByte(), text.toByte())
        assertEquals(0.toShort(), nothing.toShort())
        assertEquals(42.toShort(), text.toShort())

        assertEquals(0f, nothing.toFloat())
        assertEquals(3.9f, decimalText.toFloat())
        assertEquals(0.0, nothing.toDouble())
        assertEquals(4.7, number.toDouble())
        assertEquals(3.9, decimalText.toDouble())
    }

    @Test
    fun `any to boolean`() {
        val values: List<Pair<Any?, Boolean>> = listOf(
            null to false,
            true to true,
            false to false,
            0.0 to false,
            1.5f to true,
            0 to false,
            2L to true,
            "true" to true,
            "nope" to false,
        )

        values.forEach { (value, expected) -> assertEquals(expected, value.toBoolean(), "$value") }
    }
}
