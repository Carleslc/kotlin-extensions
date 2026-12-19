package me.carleslc.kotlinextensions.number

import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.math.RoundingMode
import java.util.Locale

class NumberExtensionsKtTest {

    companion object {
        private lateinit var defaultLocale: Locale

        @BeforeAll
        @JvmStatic
        fun setStandardLocaleFormat() {
            defaultLocale = Locale.getDefault(Locale.Category.FORMAT)
            Locale.setDefault(Locale.Category.FORMAT, Locale.ENGLISH)
        }

        @AfterAll
        @JvmStatic
        fun restoreLocaleFormat() {
            Locale.setDefault(Locale.Category.FORMAT, defaultLocale)
        }
    }

    @Test
    fun `even and odd`() {
        assertTrue(4L.even())
        assertFalse(3L.even())
        assertTrue(3L.odd())
        assertTrue(0.even())
        assertTrue((-2).even())
        assertTrue((-3).odd())
        assertTrue(7.toShort().odd())
    }

    @Test
    fun isInteger() {
        assertTrue(2.0.isInteger())
        assertFalse(2.5.isInteger())
        assertTrue(3f.isInteger())
        assertFalse(3.1f.isInteger())
        assertFalse(Double.NaN.isInteger())
        assertTrue(BigDecimal("2.000").isInteger())
        assertTrue(BigDecimal("1E+3").isInteger())
        assertTrue(BigDecimal("0.00").isInteger())
        assertFalse(BigDecimal("2.5").isInteger())
        assertTrue(5.isInteger())
        assertTrue(5L.isInteger())
    }

    @Test
    fun `floor and ceil`() {
        assertEquals(2L, 2.7.floor())
        assertEquals(-3L, (-2.3).floor())
        assertEquals(3L, 2.1.ceil())
        assertEquals(-2L, (-2.3).ceil())
        assertEquals(2L, 2.5f.floor())
        assertEquals(3L, 2.5f.ceil())
    }

    @Test
    fun clamp() {
        assertEquals(3.0, 5.0.clamp(0.0, 3.0))
        assertEquals(0.5f, 0.5f.clamp(0f, 1f))
        assertEquals(1L, (-5L).clamp(1L, 3L))
        assertEquals(10, 15.clamp(0, 10))
        assertEquals(2.toShort(), 1.toShort().clamp(2, 4))
        assertEquals(4.toByte(), 9.toByte().clamp(2, 4))
        assertEquals(5L, (7 as Number).clamp(0, 5))
    }

    @Test
    fun pow() {
        assertEquals(1024.0, 2.0 pow 10.0)
        assertEquals(8.0, 2f pow 3f)
        assertEquals(27L, 3L pow 3)
        assertEquals(1024L, 2 pow 10)
        assertEquals(16L, 2.toShort() pow 4.toShort())
        assertEquals(9L, 3.toByte() pow 2.toByte())
        assertEquals(1L, 5 pow 0)
    }

    @Test
    fun abs() {
        assertEquals(2.5, (-2.5).abs())
        assertEquals(3L, (-3L).abs())
        assertEquals(3, (-3).abs())
        assertEquals(3, (-3).toShort().abs())
    }

    @Test
    fun `gcd and lcm`() {
        assertEquals(6L, gcd(12L, 18L))
        assertEquals(6, gcd(12, 18))
        assertEquals(6.toShort(), gcd(12.toShort(), 18.toShort()))
        assertEquals(6.toByte(), gcd(12.toByte(), 18.toByte()))
        assertEquals(5, gcd(0, 5))
        assertEquals(1, gcd(7, 13))

        assertEquals(12L, lcm(4L, 6L))
        assertEquals(12, lcm(4, 6))
        assertEquals(12.toShort(), lcm(4.toShort(), 6.toShort()))
        assertEquals(12.toByte(), lcm(4.toByte(), 6.toByte()))
    }

    @Test
    fun rounding() {
        assertEquals(3L, 2.5.roundToLong())
        assertEquals(-2L, (-2.5).roundToLong())
        assertEquals(2, 2.4f.roundToInt())
    }

    @Test
    fun divisions() {
        assertEquals(0.5f, 1 fdiv 2)
        assertEquals(0.25, 1 ddiv 4)
        assertEquals(4L, 7 roundDiv 2)
        assertEquals(2L, 5 roundDiv 3)
    }

    @Test
    fun sqrt() {
        assertEquals(4.0, 16.0.sqrt())
        assertEquals(4.0, 16.sqrt())
        assertEquals(4L, 16L.sqrt())
        assertEquals(3L, 10L.sqrt(RoundingMode.FLOOR))
        assertEquals(4L, 10L.sqrt(RoundingMode.CEILING))
        assertEquals(4L, 17.sqrt(RoundingMode.FLOOR))
    }

    @Test
    fun isPowerOfTwo() {
        assertTrue(1L.isPowerOfTwo())
        assertTrue(8L.isPowerOfTwo())
        assertFalse(6L.isPowerOfTwo())
        assertFalse(0.isPowerOfTwo())
        assertTrue(1024.isPowerOfTwo())
    }

    @Test
    fun isPrime() {
        assertTrue(2.isPrime())
        assertTrue(97.isPrime())
        assertTrue(7919L.isPrime())
        assertFalse(1.isPrime())
        assertFalse(9.isPrime())
        assertFalse(100.isPrime())
    }

    @Test
    fun `round to string with digits`() {
        assertEquals("3.14", 3.14159.round(2))
        assertEquals("3.142", 3.14159.round(3))
        assertEquals("2.5", 2.5.round(2))
        assertEquals("1.3", 1.25f.round(1))
    }

    @Test
    fun `round to string does not leave a trailing separator`() {
        assertEquals("2", 2.0.round(2))
        assertEquals("100", 99.999.round(2))
        assertEquals("0", 0.0.round(3))
    }

    @Test
    fun `round to string with zero digits keeps integer zeros`() {
        assertEquals("10", 10.0.round(0))
        assertEquals("100", 100.4.round(0))
    }

    @Test
    fun `logarithms`() {
        assertEquals(0.0, 1.0.log())
        assertEquals(1.0, Math.E.ln(), 1e-15)
        assertEquals(1f, Math.E.toFloat().ln(), 1e-6f)
        assertEquals(2.0, 100.0.log10())
        assertEquals(2.0, 100.log10())
        assertEquals(3, 1000L.log10())
        assertEquals(2, 150L.log10(RoundingMode.FLOOR))
        assertEquals(3, 8L.log2())
        assertEquals(3, 10L.log2(RoundingMode.FLOOR))
        assertEquals(4, 10L.log2(RoundingMode.CEILING))
        assertEquals(3, 8.0.log2())
        assertEquals(3, 8.log2())
        assertEquals(0.0, 1.ln())
    }

    @Test
    fun `math wrappers delegate to java Math`() {
        val x = 0.5
        val f = 0.5f

        assertEquals(Math.sin(x), x.sin())
        assertEquals(Math.cos(x), x.cos())
        assertEquals(Math.tan(x), x.tan())
        assertEquals(Math.asin(x), x.asin())
        assertEquals(Math.acos(x), x.acos())
        assertEquals(Math.atan(x), x.atan())
        assertEquals(Math.atan2(x, 2.0), x.atan2(2.0))
        assertEquals(Math.sinh(x), x.sinh())
        assertEquals(Math.cosh(x), x.cosh())
        assertEquals(Math.tanh(x), x.tanh())
        assertEquals(Math.exp(x), x.exp())
        assertEquals(Math.expm1(x), x.expm1())
        assertEquals(Math.log1p(x), x.log1p())
        assertEquals(Math.cbrt(27.0), 27.0.cbrt())
        assertEquals(Math.IEEEremainder(5.0, 3.0), 5.0 IEEEremainder 3.0)
        assertEquals(Math.rint(2.5), 2.5.rint())
        assertEquals(Math.ulp(x), x.ulp())
        assertEquals(-1.0, (-3.0).signum())
        assertEquals(-2.0, 2.0 copySign -1.0)
        assertEquals(Math.getExponent(1024.0), 1024.0.exponent())
        assertEquals(Math.nextUp(x), x.next())
        assertEquals(Math.nextDown(x), x.next(Double.NEGATIVE_INFINITY))
        assertEquals(Math.nextUp(x), x.nextUp())
        assertEquals(Math.nextDown(x), x.nextDown())
        assertEquals(12.0, 3.0 scalb 2)

        assertEquals(Math.sin(f.toDouble()).toFloat(), f.sin())
        assertEquals(Math.cos(f.toDouble()).toFloat(), f.cos())
        assertEquals(Math.tan(f.toDouble()).toFloat(), f.tan())
        assertEquals(Math.cbrt(8.0).toFloat(), 8f.cbrt())
        assertEquals(Math.nextUp(f), f.nextUp())
        assertEquals(Math.nextDown(f), f.nextDown())
        assertEquals(-1f, (-3f).signum())
        assertEquals(-2f, 2f copySign -1f)
        assertEquals(12f, 3f scalb 2)
        assertEquals(Math.getExponent(1024f), 1024f.exponent())
    }

    @Test
    fun `angle conversions`() {
        assertEquals(Math.PI, 180.0.toRadians(), 1e-15)
        assertEquals(180.0, Math.PI.toDegrees(), 1e-12)
        assertEquals(Math.PI.toFloat(), 180f.toRadians(), 1e-6f)
        assertEquals(180f, Math.PI.toFloat().toDegrees(), 1e-4f)
    }
}
