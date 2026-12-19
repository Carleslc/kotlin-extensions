package me.carleslc.kotlinextensions.ranges

import java.math.BigInteger

inline val CharRange.size: Int get() = if (isEmpty()) 0 else last - first + 1
inline val IntRange.size: Long get() = if (isEmpty()) 0L else last.toLong() - first.toLong() + 1L
inline val UIntRange.size: Long get() = if (isEmpty()) 0L else last.toLong() - first.toLong() + 1L
inline val LongRange.size: BigInteger get() = if (isEmpty()) BigInteger.ZERO else BigInteger.valueOf(last) - BigInteger.valueOf(first) + BigInteger.ONE
inline val ULongRange.size: BigInteger get() = if (isEmpty()) BigInteger.ZERO else BigInteger(last.toString()) - BigInteger(first.toString()) + BigInteger.ONE
