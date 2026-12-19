@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.html

/**
 * Attributes of an HTML tag, from name to value.
 */
typealias Attributes = Map<String, String>

/**
 * No attributes.
 */
inline fun attr(): Attributes = emptyMap()

/**
 * A single attribute, from its name to its value.
 *
 * ```kotlin
 * attr("class" to "note")
 * ```
 */
inline fun attr(attribute: Pair<String, String>): Attributes = java.util.Collections.singletonMap(attribute.first, attribute.second)

/**
 * Several attributes, from their names to their values.
 *
 * ```kotlin
 * attr("class" to "note", "id" to "first")
 * ```
 */
inline fun attr(vararg attributes: Pair<String, String>): Attributes = mapOf(*attributes)

/**
 * Wraps this text in a [tag] without attributes. The text is not escaped.
 *
 * ```kotlin
 * "text".tag("p") // <p>text</p>
 * ```
 */
inline fun String.tag(tag: String) = "<$tag>$this</$tag>"

/**
 * Wraps this text in a [tag] with some [attributes].
 *
 * The quotes of the attribute values are escaped, but the text is not.
 *
 * ```kotlin
 * "text".tag("p", attr("class" to "note")) // <p class="note">text</p>
 * ```
 */
inline fun String.tag(tag: String, attributes: Attributes): String {
    val attributesString = attributes.entries.joinToString("") { (name, value) -> " $name=\"${value.replace("\"", "&quot;")}\"" }
    return "<$tag$attributesString>$this</$tag>"
}

/**
 * Wraps this text in a heading tag.
 *
 * ```kotlin
 * "Title".h(2) // <h2>Title</h2>
 * ```
 *
 * @param size level of the heading, from `1` for `<h1>` to `6` for `<h6>`.
 * @param attributes attributes of the tag.
 */
inline fun String.h(size: Int = 1, attributes: Attributes = attr()) = tag("h$size", attributes)

/**
 * Wraps this text in a `<span>` tag with some [attributes].
 */
inline fun String.span(attributes: Attributes = attr()) = tag("span", attributes)

/**
 * Wraps this text in a `<span>` tag with a CSS [style].
 *
 * ```kotlin
 * "Warning".span("color: red") // <span style="color: red">Warning</span>
 * ```
 */
inline fun String.span(style: String) = span(attr("style" to style))

/**
 * Wraps this text in an `<a>` tag with some [attributes].
 */
inline fun String.a(attributes: Attributes = attr()) = tag("a", attributes)

/**
 * Wraps this text in a link to an [url].
 *
 * ```kotlin
 * "Kotlin".href("https://kotlinlang.org") // <a href="https://kotlinlang.org">Kotlin</a>
 * ```
 *
 * @param url destination of the link.
 * @param attributes other attributes of the `<a>` tag.
 */
inline fun String.href(url: String = "", attributes: Attributes = attr()) = a(attr("href" to url) + attributes)
