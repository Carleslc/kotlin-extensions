@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.number

import com.google.common.math.BigIntegerMath
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import java.math.RoundingMode
import java.util.*
import kotlin.math.ln

/** Natural logarithm of 2. */
val LOG2 by lazy { ln(2.0) }

/** The number 2 as a [BigInteger]. */
val TWO_BIG: BigInteger by lazy { BigInteger.valueOf(2) }

/** Converts this number to a [BigInteger]. */
inline fun Long.toBigInteger() = BigInteger(toString())

/** Converts this number to a [BigInteger], dropping the decimals. */
inline fun Number.toBigInteger() = toLong().toBigInteger()

/**
 * Converts this number to a [BigDecimal] with its exact binary value, rounded with [mathContext].
 *
 * Unlike the `toBigDecimal()` of the standard library, which it replaces while this package is imported,
 * it does not use the decimal representation of the number, so `0.1.toBigDecimal()` is
 * `0.1000000000000000055511151231257827021181583404541015625`.
 *
 * @param mathContext precision and rounding mode, unlimited by default.
 */
inline fun Double.toBigDecimal(mathContext: MathContext = MathContext.UNLIMITED) = BigDecimal(this, mathContext)

/**
 * Converts this number to a [BigDecimal], through its [Double] value, rounded with [mathContext].
 *
 * @param mathContext precision and rounding mode, unlimited by default.
 */
inline fun Number.toBigDecimal(mathContext: MathContext = MathContext.UNLIMITED) = toDouble().toBigDecimal(mathContext)

/** Returns `true` if this number is even. */
inline fun BigInteger.even() = mod(2L.toBigInteger()) == BigInteger.ZERO

/** Returns `true` if this number is odd. */
inline fun BigInteger.odd() = !even()

/** Returns `true` if this number is between [Long.MIN_VALUE] and [Long.MAX_VALUE]. */
inline fun BigInteger.fitsInLong(): Boolean = this in (Long.MIN_VALUE.toBigInteger()..Long.MAX_VALUE.toBigInteger())

/** Returns `true` if this number is between [Int.MIN_VALUE] and [Int.MAX_VALUE]. */
inline fun BigInteger.fitsInInt(): Boolean = this in (Int.MIN_VALUE.toBigInteger()..Int.MAX_VALUE.toBigInteger())

/**
 * Returns `true` if this number is between `-Double.MAX_VALUE` and [Double.MAX_VALUE].
 * Its decimals may still lose precision as a [Double].
 */
inline fun BigDecimal.fitsInDouble(): Boolean = this in (-Double.MAX_VALUE.toBigDecimal()..Double.MAX_VALUE.toBigDecimal())

/**
 * Returns `true` if this number is between `-Float.MAX_VALUE` and [Float.MAX_VALUE].
 * Its decimals may still lose precision as a [Float].
 */
inline fun BigDecimal.fitsInFloat(): Boolean = this in (-Float.MAX_VALUE.toBigDecimal()..Float.MAX_VALUE.toBigDecimal())

/** Greatest common divisor of [a] and [b], always positive or zero. */
inline fun gcd(a: BigInteger, b: BigInteger): BigInteger = a.gcd(b)

/**
 * Least common multiple of [a] and [b].
 *
 * @throws ArithmeticException if both numbers are zero.
 */
inline fun lcm(a: BigInteger, b: BigInteger) = a * b / gcd(a, b)

/**
 * Rounds this number to a [precision] of significant digits.
 *
 * ```kotlin
 * BigDecimal("123.456").round(4) // 123.5
 * BigDecimal("123.456").round(2) // 1.2E+2
 * ```
 *
 * @param precision the number of significant digits, not of decimals.
 * @param roundingMode how to round, half up by default.
 */
inline fun BigDecimal.round(precision: Int = 1, roundingMode: RoundingMode = RoundingMode.HALF_UP): BigDecimal = round(MathContext(precision, roundingMode))

/** Rounds [n] with the precision and rounding mode of this context. */
inline fun MathContext.round(n: BigDecimal): BigDecimal = run(n::round)

/** Returns a function that rounds a [BigDecimal] with the precision and rounding mode of this context. */
inline fun MathContext.roundFunctionBigDecimal(): (BigDecimal) -> BigDecimal = { round(it) }

/**
 * Rounds this number with the precision and rounding mode of [mathContext], by default to 1 significant digit.
 */
inline fun Double.round(mathContext: MathContext = MathContext(1)): BigDecimal = run(mathContext::round)

/**
 * Rounds this number with the precision and rounding mode of [mathContext], by default to 1 significant digit.
 */
inline fun Float.round(mathContext: MathContext = MathContext(1)): BigDecimal = run(mathContext::round)

/**
 * Rounds this number to a [precision] of significant digits.
 *
 * ```kotlin
 * 123.456.round(precision = 4) // 123.5 (BigDecimal)
 * ```
 *
 * Call it with the `precision` name or with a [roundingMode], because `round(4)` rounds to 4 decimals instead.
 *
 * @param precision the number of significant digits, not of decimals.
 * @param roundingMode how to round, half up by default.
 */
inline fun Double.round(precision: Int = 1, roundingMode: RoundingMode = RoundingMode.HALF_UP): BigDecimal = round(MathContext(precision, roundingMode))

/**
 * Rounds this number to a [precision] of significant digits.
 *
 * Call it with the `precision` name or with a [roundingMode], because `round(4)` rounds to 4 decimals instead.
 *
 * @param precision the number of significant digits, not of decimals.
 * @param roundingMode how to round, half up by default.
 */
inline fun Float.round(precision: Int = 1, roundingMode: RoundingMode = RoundingMode.HALF_UP): BigDecimal = round(MathContext(precision, roundingMode))

/** Rounds [n] with the precision and rounding mode of this context. */
inline fun MathContext.round(n: Double): BigDecimal = run(n.toBigDecimal()::round)

/** Rounds [n] with the precision and rounding mode of this context. */
inline fun MathContext.round(n: Float): BigDecimal = run(n.toBigDecimal()::round)

/** Returns a function that rounds a [Double] with the precision and rounding mode of this context. */
inline fun MathContext.roundFunctionDouble(): (Double) -> BigDecimal = { round(it) }

/** Returns a function that rounds a [Float] with the precision and rounding mode of this context. */
inline fun MathContext.roundFunctionFloat(): (Float) -> BigDecimal = { round(it) }

/**
 * Divides this number by [y], rounding the result with [mathContext].
 *
 * ```kotlin
 * 10.roundDiv(3, MathContext(3)) // 3.33
 * ```
 *
 * @throws ArithmeticException if [y] is zero.
 */
inline fun Number.roundDiv(y: Number, mathContext: MathContext): BigDecimal = toBigDecimal().divide(y.toBigDecimal(), mathContext)

/**
 * Integer square root of this number.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is negative.
 * @throws ArithmeticException if [roundingMode] is [RoundingMode.UNNECESSARY] and this number is not a perfect square.
 */
inline fun BigInteger.sqrt(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): BigInteger = BigIntegerMath.sqrt(this, roundingMode)

/**
 * Integer square root of the integer part of this number.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun BigDecimal.sqrt(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): BigInteger = toBigInteger().sqrt(roundingMode)

/** Returns `true` if this number is a power of two. Zero and negative numbers are not. */
inline fun BigInteger.isPowerOfTwo() = run(BigIntegerMath::isPowerOfTwo)

/** Returns `true` if the integer part of this number is a power of two. */
inline fun BigDecimal.isPowerOfTwo() = toBigInteger().isPowerOfTwo()

/**
 * Base 10 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive.
 */
inline fun BigInteger.log10(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = BigIntegerMath.log10(this, roundingMode)

/**
 * Base 2 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive.
 */
inline fun BigInteger.log2(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = BigIntegerMath.log2(this, roundingMode)

/** Natural logarithm of this number, even if it is too big for a [Double]. The same as [log]. */
inline fun BigInteger.ln(): Double = log()

/** Natural logarithm of this number, even if it is too big for a [Double]. */
inline fun BigInteger.log(): Double {
    var ref = this
    val blex = bitLength() - 1022 // any value in 60..1023 is ok
    if (blex > 0) ref = shiftRight(blex)
    val res = ref.toDouble().log()
    return if (blex > 0) res + blex * LOG2 else res
}

/**
 * Factorial of this number.
 *
 * ```kotlin
 * 5.factorial() // 120
 * ```
 *
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun Int.factorial(): BigInteger = run(BigIntegerMath::factorial)

/**
 * Factorial of the integer value of this number.
 *
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun Number.factorial(): BigInteger = toInt().factorial()

/**
 * Binomial coefficient of this number and [k], the number of ways to choose [k] elements from this number of elements.
 *
 * ```kotlin
 * 5 binomial 2 // 10
 * ```
 *
 * @throws IllegalArgumentException if [k] is negative or greater than this number.
 */
inline infix fun Int.binomial(k: Int): BigInteger = BigIntegerMath.binomial(this, k)

/**
 * Binomial coefficient of the integer value of this number and [k].
 *
 * @throws IllegalArgumentException if [k] is negative or greater than this number.
 */
inline infix fun Number.binomial(k: Int): BigInteger = toInt() binomial k

/**
 * Fibonacci number in the position of the integer value of this number, starting with `0.fibonacci() == 0`.
 *
 * ```kotlin
 * 10.fibonacci() // 55
 * ```
 *
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun Number.fibonacci(): BigInteger = toBigInteger().fibonacci()

/**
 * Fibonacci number in the position of this number, starting with `0.fibonacci() == 0`.
 * It is fast even for big positions.
 *
 * @throws IllegalArgumentException if this number is negative.
 */
fun BigInteger.fibonacci(): BigInteger {
    require(this >= BigInteger.ZERO) { "Cannot compute fibonacci for negative numbers" }
    fun fib(n: BigInteger): Pair<BigInteger, BigInteger> {
        if (n == BigInteger.ZERO) return BigInteger.ZERO to BigInteger.ONE
        val (a, b) = fib(n / TWO_BIG)
        val c = a * (b * TWO_BIG - a)
        val d = a * a + b * b
        return if (n % TWO_BIG == BigInteger.ZERO) c to d else d to c + d
    }
    return fib(this).first
}

/**
 * Returns a random positive number with a length of [bits] that is prime with a probability of 1 - 2^-100.
 *
 * @param random source of randomness.
 * @throws ArithmeticException if [bits] is less than 2.
 */
inline fun probablePrime(bits: Int, random: Random = Random()) = BigInteger.probablePrime(bits, random)

/**
 * Returns `true` if this number is prime.
 *
 * @param certainty a probable prime is prime with a probability of 1 - 2^-[certainty].
 * @param precise whether to confirm a probable prime dividing by all the odd numbers up to its square root,
 * which is slow for big numbers.
 */
inline fun BigInteger.isPrime(certainty: Int = 5, precise: Boolean = false): Boolean {
    if (!isProbablePrime(certainty)) return false else if (!precise) return true

    if (TWO_BIG != this && mod(TWO_BIG) == BigInteger.ZERO) return false

    var index = BigInteger.ONE
    val indices = generateSequence { index += TWO_BIG; if (index.multiply(index) <= this) index else null }
    indices.forEach {
        if (mod(it) == BigInteger.ZERO) return false
    }
    return true;
}
