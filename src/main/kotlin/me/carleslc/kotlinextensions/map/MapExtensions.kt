@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.map

import me.carleslc.kotlinextensions.strings.wrapString
import me.carleslc.kotlinextensions.tuples.joinToString

/**
 * Map literals.
 *
 * ```kotlin
 * val map = M["a" to 1, "b" to 2] // mapOf("a" to 1, "b" to 2)
 * ```
 */
object M {
    /**
     * Returns a read-only map with the given [pairs], like [mapOf].
     */
    inline operator fun <K, V> get(vararg pairs: Pair<K, V>): Map<K, V> = mapOf(*pairs)
}

/**
 * Creates a string from all the entries of this map, by default like `{ a: 1, b: 2 }`.
 *
 * @param separator text between the entries.
 * @param prefix text at the start.
 * @param postfix text at the end.
 * @param limit maximum number of entries to show, or a negative number to show all of them.
 * @param truncated text that replaces the entries over the [limit].
 * @param transform how to show each entry, by default `key: value`.
 */
inline fun <K, V> Map<K, V>.joinToString(
        separator: CharSequence = ", ",
        prefix: CharSequence = "{ ",
        postfix: CharSequence = " }",
        limit: Int = -1,
        truncated: CharSequence = "...",
        noinline transform: (Pair<K, V>) -> CharSequence = { it.joinToString(": ", secondTransform = { it.wrapString() }) })
        = toList().joinToString(separator, prefix, postfix, limit, truncated, transform)
