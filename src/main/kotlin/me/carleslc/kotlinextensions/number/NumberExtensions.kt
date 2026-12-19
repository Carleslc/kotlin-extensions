@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.number

import com.google.common.math.DoubleMath
import com.google.common.math.LongMath
import me.carleslc.kotlinextensions.strings.toFixed
import java.math.BigDecimal
import java.math.RoundingMode

/** Returns `true` if this number is even. */
inline fun Long.even() = this % 2L == 0L

/** Returns `true` if the integer value of this number is even. */
inline fun Number.even() = toLong().even()

/** Returns `true` if this number is odd. */
inline fun Long.odd() = !even()

/** Returns `true` if the integer value of this number is odd. */
inline fun Number.odd() = toLong().odd()

/**
 * Returns `true` if this number has no decimals, like `2.0`. Integer types are always integers.
 *
 * ```kotlin
 * 2.0.isInteger() // true
 * 2.5.isInteger() // false
 * ```
 */
inline fun Number.isInteger() = when (this) {
    is Double -> DoubleMath.isMathematicalInteger(this)
    is Float -> DoubleMath.isMathematicalInteger(toDouble())
    is BigDecimal -> signum() == 0 || scale() <= 0 || stripTrailingZeros().scale() <= 0
    else -> true
}

/** Largest integer that is less than or equal to this number. */
inline fun Double.floor(): Long = Math.floor(this).toLong()

/** Smallest integer that is greater than or equal to this number. */
inline fun Double.ceil(): Long = Math.ceil(this).toLong()

/** Largest integer that is less than or equal to this number. */
inline fun Float.floor(): Long = toDouble().floor()

/** Smallest integer that is greater than or equal to this number. */
inline fun Float.ceil(): Long = toDouble().ceil()

/** Returns this number if it is between [min] and [max], or the closest limit otherwise. */
inline fun Double.clamp(min: Double, max: Double): Double = Math.max(min, Math.min(this, max))

/** Returns this number if it is between [min] and [max], or the closest limit otherwise. */
inline fun Float.clamp(min: Float, max: Float): Float = Math.max(min, Math.min(this, max))

/** Returns this number if it is between [min] and [max], or the closest limit otherwise. */
inline fun Long.clamp(min: Long, max: Long): Long = Math.max(min, Math.min(this, max))

/**
 * Returns this number if it is between [min] and [max], or the closest limit otherwise.
 *
 * ```kotlin
 * 15.clamp(0, 10) // 10
 * ```
 */
inline fun Int.clamp(min: Int, max: Int): Int = Math.max(min, Math.min(this, max))

/** Returns this number if it is between [min] and [max], or the closest limit otherwise. */
inline fun Short.clamp(min: Short, max: Short): Short = toLong().clamp(min.toLong(), max.toLong()).toShort()

/** Returns this number if it is between [min] and [max], or the closest limit otherwise. */
inline fun Byte.clamp(min: Byte, max: Byte): Byte = toLong().clamp(min.toLong(), max.toLong()).toByte()

/**
 * Returns the integer value of this number if it is between [min] and [max], or the closest limit otherwise.
 */
inline fun Number.clamp(min: Number, max: Number): Long = toLong().clamp(min.toLong(), max.toLong())

/** This number raised to the power of [exp]. */
inline infix fun Double.pow(exp: Double): Double = Math.pow(this, exp)

/** This number raised to the power of [exp]. */
inline infix fun Float.pow(exp: Float): Double = toDouble() pow exp.toDouble()

/**
 * This number raised to the power of [exp]. It overflows silently if the result does not fit in a [Long].
 *
 * @throws IllegalArgumentException if [exp] is negative.
 */
inline infix fun Long.pow(exp: Int): Long = LongMath.pow(this, exp)

/**
 * This number raised to the power of [exp], as a [Long].
 *
 * ```kotlin
 * 2 pow 10 // 1024L
 * ```
 *
 * @throws IllegalArgumentException if [exp] is negative.
 */
inline infix fun Int.pow(exp: Int): Long = toLong() pow exp

/**
 * This number raised to the power of [exp], as a [Long].
 *
 * @throws IllegalArgumentException if [exp] is negative.
 */
inline infix fun Short.pow(exp: Short): Long = toInt() pow exp.toInt()

/**
 * This number raised to the power of [exp], as a [Long].
 *
 * @throws IllegalArgumentException if [exp] is negative.
 */
inline infix fun Byte.pow(exp: Byte): Long = toInt() pow exp.toInt()

/**
 * The integer value of this number raised to the power of [exp].
 *
 * @throws IllegalArgumentException if [exp] is negative.
 */
inline infix fun Number.pow(exp: Int): Long = toLong() pow exp

/** Absolute value of this number. */
inline fun Double.abs(): Double = Math.abs(this)

/** Absolute value of this number. [Long.MIN_VALUE] stays negative. */
inline fun Long.abs(): Long = Math.abs(this)

/** Absolute value of this number. [Int.MIN_VALUE] stays negative. */
inline fun Int.abs(): Int = Math.abs(this)

/** Absolute value of the [Int] value of this number. */
inline fun Number.abs(): Int = Math.abs(toInt())

/**
 * Greatest common divisor of [a] and [b].
 *
 * @throws IllegalArgumentException if a number is negative.
 */
inline fun gcd(a: Long, b: Long): Long = LongMath.gcd(a, b)

/**
 * Greatest common divisor of [a] and [b].
 *
 * @throws IllegalArgumentException if a number is negative.
 */
inline fun gcd(a: Byte, b: Byte): Byte = gcd(a.toLong(), b.toLong()).toByte()

/**
 * Greatest common divisor of [a] and [b].
 *
 * @throws IllegalArgumentException if a number is negative.
 */
inline fun gcd(a: Short, b: Short): Short = gcd(a.toLong(), b.toLong()).toShort()

/**
 * Greatest common divisor of [a] and [b].
 *
 * @throws IllegalArgumentException if a number is negative.
 */
inline fun gcd(a: Int, b: Int): Int = gcd(a.toLong(), b.toLong()).toInt()

/**
 * Least common multiple of [a] and [b].
 *
 * ```kotlin
 * lcm(4L, 6L) // 12
 * ```
 *
 * @throws IllegalArgumentException if a number is negative.
 * @throws ArithmeticException if both numbers are zero.
 */
inline fun lcm(a: Long, b: Long) = a * b / gcd(a, b)

/**
 * Least common multiple of [a] and [b]. It overflows silently if the result does not fit in a [Byte].
 *
 * @throws IllegalArgumentException if a number is negative.
 * @throws ArithmeticException if both numbers are zero.
 */
inline fun lcm(a: Byte, b: Byte): Byte = lcm(a.toLong(), b.toLong()).toByte()

/**
 * Least common multiple of [a] and [b]. It overflows silently if the result does not fit in a [Short].
 *
 * @throws IllegalArgumentException if a number is negative.
 * @throws ArithmeticException if both numbers are zero.
 */
inline fun lcm(a: Short, b: Short): Short = lcm(a.toLong(), b.toLong()).toShort()

/**
 * Least common multiple of [a] and [b]. It overflows silently if the result does not fit in a [Int].
 *
 * @throws IllegalArgumentException if a number is negative.
 * @throws ArithmeticException if both numbers are zero.
 */
inline fun lcm(a: Int, b: Int): Int = lcm(a.toLong(), b.toLong()).toInt()

/** Rounds this number to the closest integer, rounding half up. */
inline fun Double.roundToLong(): Long = Math.round(this)

/** Rounds this number to the closest integer, rounding half up. */
inline fun Float.roundToInt(): Int = Math.round(this)

/**
 * Divides this number by [y] as floats, keeping the decimals.
 *
 * ```kotlin
 * 1 fdiv 2 // 0.5f
 * ```
 */
inline infix fun Number.fdiv(y: Number): Float = toFloat() / y.toFloat()

/**
 * Divides this number by [y] as doubles, keeping the decimals.
 *
 * ```kotlin
 * 1 ddiv 2 // 0.5
 * ```
 */
inline infix fun Number.ddiv(y: Number): Double = toDouble() / y.toDouble()

/**
 * Divides this number by [y] and rounds the result to the closest integer, rounding half up.
 *
 * ```kotlin
 * 7 roundDiv 2 // 4
 * ```
 */
inline infix fun Number.roundDiv(y: Number): Long = Math.round(ddiv(y))

/** Square root of this number, or `NaN` if it is negative. */
inline fun Double.sqrt() = Math.sqrt(this)

/** Square root of this number, or `NaN` if it is negative. */
inline fun Number.sqrt() = toDouble().sqrt()

/**
 * Integer square root of this number.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is negative.
 * @throws ArithmeticException if [roundingMode] is [RoundingMode.UNNECESSARY] and this number is not a perfect square.
 */
inline fun Long.sqrt(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Long = LongMath.sqrt(this, roundingMode)

/**
 * Integer square root of the integer value of this number.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun Number.sqrt(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Long = toLong().sqrt(roundingMode)

/** Returns `true` if this number is a power of two. Zero and negative numbers are not. */
inline fun Long.isPowerOfTwo() = LongMath.isPowerOfTwo(this)

/** Returns `true` if the integer value of this number is a power of two. */
inline fun Number.isPowerOfTwo() = toLong().isPowerOfTwo()

/**
 * Returns `true` if the integer value of this number is prime.
 *
 * @throws IllegalArgumentException if this number is negative.
 */
inline fun Number.isPrime() = LongMath.isPrime(toLong())

/**
 * Rounds this number to a maximum number of decimal [digits], rounding half up, without trailing zeros.
 *
 * The decimal separator depends on the default locale.
 *
 * ```kotlin
 * 3.14159.round(2) // "3.14"
 * 2.5.round(2)     // "2.5"
 * ```
 *
 * @param digits maximum number of decimals.
 */
inline fun Double.round(digits: Int = 2): String = toFixed(digits).let { if (digits > 0) it.trimEnd('0').trimEnd('.', ',') else it }

/**
 * Rounds this number to a maximum number of decimal [digits], rounding half up, without trailing zeros.
 *
 * The decimal separator depends on the default locale.
 *
 * @param digits maximum number of decimals.
 */
inline fun Float.round(digits: Int = 2): String = toDouble().round(digits)

/** Sine of this angle in radians. */
inline fun Double.sin(): Double = Math.sin(this)

/** Sine of this angle in radians. */
inline fun Float.sin(): Float = toDouble().sin().toFloat()

/** Cosine of this angle in radians. */
inline fun Double.cos(): Double = Math.cos(this)

/** Cosine of this angle in radians. */
inline fun Float.cos(): Float = toDouble().cos().toFloat()

/** Tangent of this angle in radians. */
inline fun Double.tan(): Double = Math.tan(this)

/** Tangent of this angle in radians. */
inline fun Float.tan(): Float = toDouble().tan().toFloat()

/** Arc sine of this number, in radians from -pi/2 to pi/2. */
inline fun Double.asin(): Double = Math.asin(this)

/** Arc sine of this number, in radians from -pi/2 to pi/2. */
inline fun Float.asin(): Float = toDouble().asin().toFloat()

/** Arc cosine of this number, in radians from 0 to pi. */
inline fun Double.acos(): Double = Math.acos(this)

/** Arc cosine of this number, in radians from 0 to pi. */
inline fun Float.acos(): Float = toDouble().acos().toFloat()

/** Arc tangent of this number, in radians from -pi/2 to pi/2. */
inline fun Double.atan(): Double = Math.atan(this)

/** Arc tangent of this number, in radians from -pi/2 to pi/2. */
inline fun Float.atan(): Float = toDouble().atan().toFloat()

/** Converts this angle from degrees to radians. */
inline fun Double.toRadians(): Double = Math.toRadians(this)

/** Converts this angle from degrees to radians. */
inline fun Float.toRadians(): Float = toDouble().toRadians().toFloat()

/** Converts this angle from radians to degrees. */
inline fun Double.toDegrees(): Double = Math.toDegrees(this)

/** Converts this angle from radians to degrees. */
inline fun Float.toDegrees(): Float = toDouble().toDegrees().toFloat()

/** Euler's number e raised to the power of this number. */
inline fun Double.exp(): Double = Math.exp(this)

/** Euler's number e raised to the power of this number. */
inline fun Float.exp(): Float = toDouble().exp().toFloat()

/** Natural logarithm of this number. */
inline fun Double.log(): Double = Math.log(this)

/** Natural logarithm of this number. */
inline fun Float.log(): Float = toDouble().log().toFloat()

/** Natural logarithm of this number. The same as [log]. */
inline fun Double.ln(): Double = log()

/** Natural logarithm of this number. The same as [log]. */
inline fun Float.ln(): Float = log()

/** Natural logarithm of this number. */
inline fun Number.log(): Double = toDouble().log()

/** Natural logarithm of this number. The same as [log]. */
inline fun Number.ln(): Double = toDouble().log()

/** Base 10 logarithm of this number. */
inline fun Double.log10(): Double = Math.log10(this)

/** Base 10 logarithm of this number. */
inline fun Float.log10(): Float = toDouble().log10().toFloat()

/** Base 10 logarithm of this number. */
inline fun Number.log10(): Double = toDouble().log10()

/**
 * Base 10 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive.
 */
inline fun Long.log10(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = LongMath.log10(this, roundingMode)

/**
 * Base 10 logarithm of the integer value of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive.
 */
inline fun Number.log10(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = LongMath.log10(toLong(), roundingMode)

/**
 * Base 2 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive.
 */
inline fun Long.log2(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = LongMath.log2(this, roundingMode)

/**
 * Base 2 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive and finite.
 */
inline fun Double.log2(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = DoubleMath.log2(this, roundingMode)

/**
 * Base 2 logarithm of this number, rounded to an integer.
 *
 * @param roundingMode how to round the result if it is not exact, half even by default.
 * @throws IllegalArgumentException if this number is not positive and finite.
 */
inline fun Number.log2(roundingMode: RoundingMode = RoundingMode.HALF_EVEN): Int = toDouble().log2(roundingMode)

/** Cube root of this number. */
inline fun Double.cbrt(): Double = Math.cbrt(this)

/** Cube root of this number. */
inline fun Float.cbrt(): Float = toDouble().cbrt().toFloat()

/** Remainder of dividing this number by [divisor], as defined by the IEEE 754 standard. */
inline infix fun Double.IEEEremainder(divisor: Double): Double = Math.IEEEremainder(this, divisor)

/** Remainder of dividing this number by [divisor], as defined by the IEEE 754 standard. */
inline infix fun Float.IEEEremainder(divisor: Double): Float = toDouble().IEEEremainder(divisor).toFloat()

/** Closest integer to this number, as a decimal number. Halves are rounded to the even integer. */
inline fun Double.rint(): Double = Math.rint(this)

/** Closest integer to this number, as a decimal number. Halves are rounded to the even integer. */
inline fun Float.rint(): Float = toDouble().rint().toFloat()

/** Angle in radians of the point ([x], this number) from the X axis, from -pi to pi. */
inline fun Double.atan2(x: Double): Double = Math.atan2(this, x)

/** Angle in radians of the point ([x], this number) from the X axis, from -pi to pi. */
inline fun Float.atan2(x: Float): Float = toDouble().atan2(x.toDouble()).toFloat()

/** Size of the unit in the last place of this number: the distance to the next number of the same type. */
inline fun Double.ulp(): Double = Math.ulp(this)

/** Size of the unit in the last place of this number: the distance to the next number of the same type. */
inline fun Float.ulp(): Float = Math.ulp(toDouble()).toFloat()

/**
 * Sign of this number: `-1.0` if it is negative, `1.0` if it is positive, or the number itself if it is zero or `NaN`.
 */
inline fun Double.signum(): Double = Math.signum(this)

/**
 * Sign of this number: `-1.0` if it is negative, `1.0` if it is positive, or the number itself if it is zero or `NaN`.
 */
inline fun Float.signum(): Float = Math.signum(toDouble()).toFloat()

/** Hyperbolic sine of this number. */
inline fun Double.sinh(): Double = Math.sinh(this)

/** Hyperbolic sine of this number. */
inline fun Float.sinh(): Float = Math.sinh(toDouble()).toFloat()

/** Hyperbolic cosine of this number. */
inline fun Double.cosh(): Double = Math.cosh(this)

/** Hyperbolic cosine of this number. */
inline fun Float.cosh(): Float = Math.cosh(toDouble()).toFloat()

/** Hyperbolic tangent of this number. */
inline fun Double.tanh(): Double = Math.tanh(this)

/** Hyperbolic tangent of this number. */
inline fun Float.tanh(): Float = Math.tanh(toDouble()).toFloat()

/**
 * e raised to the power of this number, minus 1. It is more precise than `exp() - 1` for numbers close to zero.
 */
inline fun Double.expm1(): Double = Math.expm1(this)

/**
 * e raised to the power of this number, minus 1. It is more precise than `exp() - 1` for numbers close to zero.
 */
inline fun Float.expm1(): Float = Math.expm1(toDouble()).toFloat()

/**
 * Natural logarithm of this number plus 1. It is more precise than `(this + 1).log()` for numbers close to zero.
 */
inline fun Double.log1p(): Double = Math.log1p(this)

/**
 * Natural logarithm of this number plus 1. It is more precise than `(this + 1).log()` for numbers close to zero.
 */
inline fun Float.log1p(): Float = Math.log1p(toDouble()).toFloat()

/** This number with the sign of [sign]. */
inline infix fun Double.copySign(sign: Double): Double = Math.copySign(this, sign)

/** This number with the sign of [sign]. */
inline infix fun Float.copySign(sign: Float): Float = Math.copySign(this, sign)

/** Unbiased exponent of this number in its binary representation. */
inline fun Double.exponent(): Int = Math.getExponent(this)

/** Unbiased exponent of this number in its binary representation. */
inline fun Float.exponent(): Int = Math.getExponent(this)

/**
 * Next number of the same type after this one, in the [direction] of another number, by default towards positive infinity.
 */
inline fun Double.next(direction: Double = Double.POSITIVE_INFINITY): Double = Math.nextAfter(this, direction)

/**
 * Next number of the same type after this one, in the [direction] of another number, by default towards positive infinity.
 */
inline fun Float.next(direction: Double = Double.POSITIVE_INFINITY): Float = Math.nextAfter(this, direction)

/** Next number of the same type after this one, towards positive infinity. */
inline fun Double.nextUp(): Double = Math.nextUp(this)

/** Next number of the same type after this one, towards positive infinity. */
inline fun Float.nextUp(): Float = Math.nextUp(this)

/** Previous number of the same type before this one, towards negative infinity. */
inline fun Double.nextDown(): Double = Math.nextDown(this)

/** Previous number of the same type before this one, towards negative infinity. */
inline fun Float.nextDown(): Float = Math.nextDown(this)

/** This number multiplied by 2 raised to the power of [scaleFactor]. */
inline infix fun Double.scalb(scaleFactor: Int): Double = Math.scalb(this, scaleFactor)

/** This number multiplied by 2 raised to the power of [scaleFactor]. */
inline infix fun Float.scalb(scaleFactor: Int): Float = Math.scalb(this, scaleFactor)
