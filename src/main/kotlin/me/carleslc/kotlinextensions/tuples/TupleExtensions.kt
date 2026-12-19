@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.tuples

/**
 * Creates a string with both values of this pair.
 *
 * ```kotlin
 * ("a" to 1).joinToString() // "a, 1"
 * ```
 *
 * @param separator text between the values.
 * @param prefix text at the start.
 * @param postfix text at the end.
 * @param firstTransform how to show the first value.
 * @param secondTransform how to show the second value.
 */
inline fun <A, B> Pair<A, B>.joinToString(
        separator: CharSequence = ", ",
        prefix: CharSequence = "",
        postfix: CharSequence = "",
        noinline firstTransform: (A) -> CharSequence = { it.toString() },
        noinline secondTransform: (B) -> CharSequence = { it.toString() })
        = "$prefix${firstTransform(first)}$separator${secondTransform(second)}$postfix"

/**
 * Creates a string with the three values of this triple.
 *
 * ```kotlin
 * Triple(1, 2, 3).joinToString("-", "[", "]") // "[1-2-3]"
 * ```
 *
 * @param separator text between the values.
 * @param prefix text at the start.
 * @param postfix text at the end.
 * @param firstTransform how to show the first value.
 * @param secondTransform how to show the second value.
 * @param thirdTransform how to show the third value.
 */
inline fun <A, B, C> Triple<A, B, C>.joinToString(
        separator: CharSequence = ", ",
        prefix: CharSequence = "",
        postfix: CharSequence = "",
        noinline firstTransform: (A) -> CharSequence = { it.toString() },
        noinline secondTransform: (B) -> CharSequence = { it.toString() },
        noinline thirdTransform: (C) -> CharSequence = { it.toString() })
        = "$prefix${firstTransform(first)}$separator${secondTransform(second)}$separator${thirdTransform(third)}$postfix"
