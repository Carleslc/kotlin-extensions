package me.carleslc.kotlinextensions.ranges

import java.math.BigInteger

/**
 * Number of characters in this range, or `0` if it is empty.
 *
 * ```kotlin
 * ('a'..'z').size // 26
 * ```
 */
inline val CharRange.size: Int get() = if (isEmpty()) 0 else last - first + 1

/**
 * Number of values in this range, or `0` if it is empty.
 *
 * It is a [Long] because the size of a range like `Int.MIN_VALUE..Int.MAX_VALUE` does not fit in an [Int].
 *
 * ```kotlin
 * (1..10).size // 10L
 * (5..1).size  // 0L
 * ```
 */
inline val IntRange.size: Long get() = if (isEmpty()) 0L else last.toLong() - first.toLong() + 1L

/**
 * Number of values in this range, or `0` if it is empty.
 *
 * It is a [Long] because the size of a range like `UInt.MIN_VALUE..UInt.MAX_VALUE` does not fit in an [Int].
 */
inline val UIntRange.size: Long get() = if (isEmpty()) 0L else last.toLong() - first.toLong() + 1L

/**
 * Number of values in this range, or `0` if it is empty.
 *
 * It is a [BigInteger] because the size of a range like `Long.MIN_VALUE..Long.MAX_VALUE` does not fit in a [Long].
 *
 * ```kotlin
 * (Long.MIN_VALUE..Long.MAX_VALUE).size // 18446744073709551616
 * ```
 */
inline val LongRange.size: BigInteger get() = if (isEmpty()) BigInteger.ZERO else BigInteger.valueOf(last) - BigInteger.valueOf(first) + BigInteger.ONE

/**
 * Number of values in this range, or `0` if it is empty.
 *
 * It is a [BigInteger] because the size of a range like `ULong.MIN_VALUE..ULong.MAX_VALUE` does not fit in a [Long].
 */
inline val ULongRange.size: BigInteger get() = if (isEmpty()) BigInteger.ZERO else BigInteger(last.toString()) - BigInteger(first.toString()) + BigInteger.ONE
