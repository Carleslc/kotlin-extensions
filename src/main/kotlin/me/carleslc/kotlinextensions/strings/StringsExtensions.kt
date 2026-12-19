@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.strings

import com.cesarferreira.pluralize.pluralize
import com.cesarferreira.pluralize.singularize
import com.google.common.base.Strings
import me.carleslc.kotlinextensions.standard.letOrElse
import java.lang.IllegalArgumentException
import java.util.*

/**
 * Repeats this string [n] times.
 *
 * ```kotlin
 * "ab" * 3 // "ababab"
 * ```
 *
 * @throws IllegalArgumentException if [n] is negative.
 */
inline infix operator fun String.times(n: Int): String = Strings.repeat(this, n)

/**
 * Repeats the string [s] this number of times.
 *
 * ```kotlin
 * 3 * "ab" // "ababab"
 * ```
 *
 * @throws IllegalArgumentException if this number is negative.
 */
inline infix operator fun Int.times(s: String): String = Strings.repeat(s, this)

/**
 * Formats this number with exactly [digits] decimals, rounding half up.
 *
 * The decimal separator depends on the default locale.
 *
 * ```kotlin
 * 3.14159.toFixed(2) // "3.14"
 * 2.0.toFixed(2)     // "2.00"
 * ```
 */
inline fun Double.toFixed(digits: Int): String = java.lang.String.format("%.${digits}f", this)

/**
 * Formats this number with exactly [digits] decimals, rounding half up.
 *
 * The decimal separator depends on the default locale.
 */
inline fun Float.toFixed(digits: Int): String = toDouble().toFixed(digits)

/**
 * Returns `true` if this string is not `null` and has some character that is not a whitespace.
 */
inline fun String?.isNotNullOrBlank() = !isNullOrBlank()

/**
 * Converts this value to a string with [transform].
 */
inline fun <T : Any> T.toStringTransform(transform: (T) -> String) = let(transform)

/**
 * Converts this value to a string with [transform], or returns [nullString] if this value is `null`.
 *
 * ```kotlin
 * val name: String? = null
 * name.toStringTransform("anonymous") { it.uppercase() } // "anonymous"
 * ```
 */
inline fun <T> T?.toStringTransform(nullString: String = null.toString(), transform: (T) -> String) =
    letOrElse(nullString, transform)

/**
 * Plural form of this English word.
 *
 * ```kotlin
 * "person".pluralize() // "people"
 * ```
 */
inline fun String.pluralize() = pluralize()

/**
 * Plural form of this English word if [count] is not `1` or `-1`, or the word as it is otherwise.
 *
 * ```kotlin
 * "test".pluralize(2) // "tests"
 * "test".pluralize(1) // "test"
 * ```
 */
inline fun String.pluralize(count: Int) = pluralize(count)

/**
 * Singular form of this English word.
 *
 * ```kotlin
 * "people".singularize() // "person"
 * ```
 */
inline fun String.singularize() = singularize()

/**
 * Singular form of this English word if [count] is `1` or `-1`, or the plural form otherwise.
 *
 * ```kotlin
 * "tests".singularize(1) // "test"
 * "tests".singularize(2) // "tests"
 * ```
 */
inline fun String.singularize(count: Int) = singularize(count)

/**
 * Splits this string in lines, by the `\n` character.
 */
inline fun String.splitLines() = split('\n')

/**
 * Converts this value to a string, or `"null"` if it is `null`.
 */
inline fun <T> T?.wrap() = "$this"

/**
 * Converts this value to a string, or `"null"` if it is `null`. The same as [wrap].
 */
inline fun <T> T?.wrapString() = wrap()

/**
 * Joins all the [params] in a string, without separator.
 *
 * ```kotlin
 * concat("a", 1, null) // "a1null"
 * ```
 */
inline fun concat(vararg params: Any?) = params.joinToString("")

/**
 * Joins all the [params] in a string, separated by spaces.
 *
 * ```kotlin
 * join("a", 1, true) // "a 1 true"
 * ```
 */
inline fun join(vararg params: Any?) = params.joinToString(" ")

/**
 * Joins all the [params] in a string, separated by [separator].
 *
 * ```kotlin
 * joinWith(", ", "a", "b") // "a, b"
 * ```
 */
inline fun joinWith(separator: String = " ", vararg params: Any?) = params.joinToString(separator)

/**
 * Replaces several substrings at once, in the given order.
 *
 * ```kotlin
 * "Hello NAME, welcome to PLACE".replace(false, "NAME" to "Ana", "PLACE" to "Kotlin")
 * // "Hello Ana, welcome to Kotlin"
 * ```
 *
 * @param ignoreCase whether to ignore the case when looking for the substrings.
 * @param vars pairs of substring to find and its replacement.
 */
inline fun String.replace(ignoreCase: Boolean = false, vararg vars: Pair<String, String>): String {
    var copy = this
    vars.forEach { copy = copy.replace(it.first, it.second, ignoreCase) }
    return copy
}

/**
 * Removes all the occurrences of a [substring].
 */
inline fun String.remove(substring: String) = replace(substring, "")

/**
 * Lowercases this string and capitalizes the first character of every word, where words are delimited by spaces.
 *
 * ```kotlin
 * "hello WORLD".capitalizeFirstChar() // "Hello World"
 * ```
 *
 * @param saveSpacing whether to keep the spaces between words as they are, or to join the words with single spaces.
 */
fun String.capitalizeFirstChar(saveSpacing: Boolean = true): String {
    if (isBlank()) return this

    val deliminator = if (saveSpacing) " " else " +"

    return this
        .lowercase(Locale.getDefault())
        .split(deliminator.toRegex())
        .joinToString(" ") {
            if (it.isEmpty()) it
            else it.replaceRange(0, 1, it.first().uppercaseChar().toString())
        }
}

/**
 * Replaces every character that is not an ASCII letter or a whitespace with a space,
 * then joins consecutive spaces and trims the result.
 *
 * ```kotlin
 * "Hello, world 2!".removeNonAlpha() // "Hello world"
 * ```
 */
fun String.removeNonAlpha() =
    replace("[^a-zA-Z\\s]".toRegex(), " ").replace(" +".toRegex(), " ").trim()

/**
 * Removes the repeated words of this string, keeping their first occurrence.
 * Words are separated by one or more spaces, and the result joins them with single spaces.
 *
 * ```kotlin
 * "a b  a c b".uniquifyWords() // "a b c"
 * ```
 *
 * @return this string without repeated words.
 */
fun String.uniquifyWords(): String {
    val multipleSpacesRegex = " +".toRegex()
    return this.split(multipleSpacesRegex).distinct().joinToString(" ")
}
