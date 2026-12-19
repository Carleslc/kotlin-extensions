package me.carleslc.kotlinextensions.ranges

import me.carleslc.kotlinextensions.number.fitsInLong
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.math.BigInteger

class RangesExtensionsKtTest {

    @Test
    fun `CharRange size`() {
        assertEquals(26, ('a'..'z').size)
        assertEquals(1, ('a'..'a').size)
        assertEquals(65536, (Char.MIN_VALUE..Char.MAX_VALUE).size)
        assertEquals(0, ('z'..'a').size)
    }

    @Test
    fun `IntRange size`() {
        assertEquals(10L, (1..10).size)
        assertEquals(10L, (0 until 10).size)
        assertEquals(1L shl 32, (Int.MIN_VALUE..Int.MAX_VALUE).size)
        assertEquals(0L, (1..0).size)
        assertEquals(0L, (5..1).size)
    }

    @Test
    fun `UIntRange size`() {
        assertEquals(10L, (1u..10u).size)
        assertEquals(1L shl 32, (0u..UInt.MAX_VALUE).size)
        assertEquals(0L, (5u..1u).size)
    }

    @Test
    fun `LongRange size`() {
        assertEquals(BigInteger.TEN, (1L..10L).size)
        assertEquals(BigInteger.ZERO, (5L..1L).size)
    }

    @Test
    fun `LongRange size does not overflow`() {
        val size = (Long.MIN_VALUE..Long.MAX_VALUE).size

        assertEquals(BigInteger.valueOf(2).pow(64), size)
        assertFalse(size.fitsInLong())
    }

    @Test
    fun `ULongRange size`() {
        assertEquals(BigInteger.TEN, (1uL..10uL).size)
        assertEquals(BigInteger.valueOf(2).pow(64), (0uL..ULong.MAX_VALUE).size)
        assertEquals(BigInteger.ZERO, (5uL..1uL).size)
    }
}
