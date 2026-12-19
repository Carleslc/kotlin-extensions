package me.carleslc.kotlinextensions.number

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import java.math.RoundingMode
import java.util.Random
import kotlin.math.ln

class BigNumberExtensionsKtTest {

    private val Int.big: BigInteger get() = BigInteger.valueOf(toLong())

    private fun assertBigDecimalEquals(expected: String, actual: BigDecimal) {
        assertEquals(0, BigDecimal(expected).compareTo(actual), "expected $expected but was $actual")
    }

    @Test
    fun constants() {
        assertEquals(BigInteger.valueOf(2), TWO_BIG)
        assertEquals(ln(2.0), LOG2)
    }

    @Test
    fun toBigInteger() {
        assertEquals(BigInteger.valueOf(5), 5L.toBigInteger())
        assertEquals(BigInteger.valueOf(Long.MIN_VALUE), Long.MIN_VALUE.toBigInteger())
        assertEquals(BigInteger.valueOf(7), (7.9 as Number).toBigInteger())
    }

    @Test
    fun `toBigDecimal keeps the exact binary value`() {
        assertEquals(BigDecimal(0.1), 0.1.toBigDecimal())
        assertBigDecimalEquals("0.5", 0.5.toBigDecimal())
        assertBigDecimalEquals("3", (3 as Number).toBigDecimal())
        assertBigDecimalEquals("0.3", 0.25.toBigDecimal(MathContext(1)))
    }

    @Test
    fun `even and odd`() {
        assertTrue(10.big.even())
        assertFalse(10.big.odd())
        assertTrue((-7).big.odd())
        assertTrue(BigInteger.ZERO.even())
    }

    @Test
    fun fitsIn() {
        val maxLong = Long.MAX_VALUE.toBigInteger()
        val maxInt = Int.MAX_VALUE.toLong().toBigInteger()

        assertTrue(maxLong.fitsInLong())
        assertFalse((maxLong + BigInteger.ONE).fitsInLong())
        assertTrue(Long.MIN_VALUE.toBigInteger().fitsInLong())
        assertTrue(maxInt.fitsInInt())
        assertFalse((maxInt + BigInteger.ONE).fitsInInt())

        assertTrue(BigDecimal("1E308").fitsInDouble())
        assertFalse(BigDecimal("1E309").fitsInDouble())
        assertFalse(BigDecimal("-1E309").fitsInDouble())
        assertTrue(BigDecimal("1E38").fitsInFloat())
        assertFalse(BigDecimal("1E39").fitsInFloat())
    }

    @Test
    fun `gcd and lcm`() {
        assertEquals(6.big, gcd(12.big, 18.big))
        assertEquals(5.big, gcd(0.big, 5.big))
        assertEquals(36.big, lcm(12.big, 18.big))
    }

    @Test
    fun `gcd and lcm of numbers bigger than a Long`() {
        val a = TWO_BIG.pow(70)
        val b = TWO_BIG.pow(65) * 3.big

        assertEquals(TWO_BIG.pow(65), gcd(a, b))
        assertEquals(TWO_BIG.pow(70) * 3.big, lcm(a, b))
        assertEquals(BigInteger.ONE, gcd(TWO_BIG.pow(100), TWO_BIG.pow(100) + BigInteger.ONE))
    }

    @Test
    fun rounding() {
        assertBigDecimalEquals("123.5", BigDecimal("123.456").round(4))
        assertBigDecimalEquals("123.4", BigDecimal("123.456").round(4, RoundingMode.DOWN))
        assertBigDecimalEquals("3", 2.5.round(1, RoundingMode.HALF_UP))
        assertBigDecimalEquals("2", 2.5.round(1, RoundingMode.HALF_EVEN))
        assertBigDecimalEquals("1.3", 1.25f.round(2, RoundingMode.HALF_UP))
        assertBigDecimalEquals("1E+2", 123.4.round(MathContext(1)))
        assertBigDecimalEquals("3", 2.5f.round(MathContext(1)))
    }

    @Test
    fun `MathContext rounding functions`() {
        val twoDigits = MathContext(2)

        assertBigDecimalEquals("1.2", twoDigits.round(BigDecimal("1.234")))
        assertBigDecimalEquals("1.2", twoDigits.round(1.234))
        assertBigDecimalEquals("1.3", twoDigits.round(1.25f))
        assertBigDecimalEquals("9.9", twoDigits.roundFunctionBigDecimal()(BigDecimal("9.87")))
        assertBigDecimalEquals("9.9", twoDigits.roundFunctionDouble()(9.87))
        assertBigDecimalEquals("9.5", twoDigits.roundFunctionFloat()(9.5f))
    }

    @Test
    fun roundDiv() {
        assertBigDecimalEquals("0.333", 1.roundDiv(3, MathContext(3)))
        assertBigDecimalEquals("0.67", 2.roundDiv(3, MathContext(2)))
    }

    @Test
    fun sqrt() {
        assertEquals(4.big, 17.big.sqrt(RoundingMode.FLOOR))
        assertEquals(5.big, 17.big.sqrt(RoundingMode.CEILING))
        assertEquals(TWO_BIG.pow(50), TWO_BIG.pow(100).sqrt(RoundingMode.UNNECESSARY))
        assertEquals(4.big, BigDecimal("16.9").sqrt(RoundingMode.FLOOR))
    }

    @Test
    fun isPowerOfTwo() {
        assertTrue(1024.big.isPowerOfTwo())
        assertFalse(1000.big.isPowerOfTwo())
        assertTrue(TWO_BIG.pow(200).isPowerOfTwo())
        assertTrue(BigDecimal("64").isPowerOfTwo())
    }

    @Test
    fun logarithms() {
        assertEquals(20, BigInteger.TEN.pow(20).log10())
        assertEquals(1, 15.big.log10(RoundingMode.FLOOR))
        assertEquals(100, TWO_BIG.pow(100).log2())
        assertEquals(3, 10.big.log2(RoundingMode.FLOOR))
        assertEquals(0.0, BigInteger.ONE.ln())
        assertEquals(ln(1000.0), 1000.big.log(), 1e-12)
    }

    @Test
    fun `natural logarithm of numbers bigger than a Double`() {
        val huge = BigInteger.TEN.pow(400)

        assertEquals(Double.POSITIVE_INFINITY, huge.toDouble())
        assertEquals(400 * ln(10.0), huge.ln(), 1e-9)
    }

    @Test
    fun factorial() {
        assertEquals(BigInteger.ONE, 0.factorial())
        assertEquals(120.big, 5.factorial())
        assertEquals(BigInteger("2432902008176640000"), 20L.factorial())
        assertEquals(BigInteger("15511210043330985984000000"), 25.factorial())
    }

    @Test
    fun binomial() {
        assertEquals(10.big, 5 binomial 2)
        assertEquals(2598960.big, 52 binomial 5)
        assertEquals(BigInteger.ONE, 10L binomial 0)
    }

    @Test
    fun fibonacci() {
        val expected = listOf(0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55)

        expected.forEachIndexed { n, fib -> assertEquals(fib.big, n.fibonacci(), "fibonacci($n)") }
        assertEquals(BigInteger("2880067194370816120"), 90.fibonacci())
        assertEquals(BigInteger("354224848179261915075"), 100.big.fibonacci())
    }

    @Test
    fun `fibonacci of a negative number fails`() {
        assertThrows(IllegalArgumentException::class.java) { (-1).fibonacci() }
    }

    @Test
    fun probablePrime() {
        val prime = probablePrime(16, Random(1))

        assertEquals(16, prime.bitLength())
        assertTrue(prime.isProbablePrime(50))
    }

    @Test
    fun isPrime() {
        assertTrue(2.big.isPrime())
        assertTrue(97.big.isPrime())
        assertFalse(100.big.isPrime())
        assertFalse(BigInteger.ONE.isPrime())

        assertTrue(2.big.isPrime(precise = true))
        assertTrue(7919.big.isPrime(precise = true))
        assertFalse(7917.big.isPrime(precise = true))
        assertTrue((TWO_BIG.pow(89) - BigInteger.ONE).isPrime(certainty = 50))
    }
}
