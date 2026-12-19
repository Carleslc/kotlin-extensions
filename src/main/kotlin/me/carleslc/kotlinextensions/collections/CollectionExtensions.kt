@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.collections

import me.carleslc.kotlinextensions.number.TWO_BIG
import me.carleslc.kotlinextensions.ranges.size
import java.util.*

/**
 * List literals.
 *
 * ```kotlin
 * val list = L[1, 2, 3] // listOf(1, 2, 3)
 * ```
 */
object L {
    /** Returns a read-only list with the given elements, like [listOf]. */
    inline operator fun <reified T> get(vararg ts: T) = if (ts.isNotEmpty()) ts.asList() else emptyList()
}

/**
 * Set literals.
 *
 * ```kotlin
 * val set = S[1, 2, 2] // setOf(1, 2)
 * ```
 */
object S {
    /**
     * Returns a read-only set with the given elements, without repetitions and in their order, like [setOf].
     */
    inline operator fun <reified T> get(vararg ts: T) = if (ts.isNotEmpty()) ts.toSet() else emptySet()
}

/** Returns `true` if this collection is `null` or empty. */
inline fun <T> Collection<T>?.isBlank(): Boolean = isNullOrEmpty()

/** Returns `true` if some element of this collection is `null`. */
inline fun <T> Collection<T?>.anyNull(): Boolean = any { it == null }

/** Returns `true` if all the elements of this collection are `null`, or if it is empty. */
inline fun <T> Collection<T?>.allNull(): Boolean = all { it == null }

/** Number of `null` elements in this collection. */
inline fun <T> Collection<T?>.countNulls(): Int = count { it == null }

/** Number of elements in this collection that are not `null`. */
inline fun <T> Collection<T?>.countNonNulls(): Int = size - countNulls()

/** Returns a list with the elements that are not `null`, like [filterNotNull]. */
inline fun <T : Any> Iterable<T?>.trimNulls(): List<T> = filterNotNull()

/** Returns a mutable list with the elements that are not `null`. */
inline fun <T : Any> Iterable<T?>.trimNullsToMutableList(): MutableList<T> = filterNotNullTo(mutableListOf())

/**
 * Returns a list with the strings that are not `null` nor blank.
 *
 * ```kotlin
 * listOf("a", null, " ", "b").trim() // [a, b]
 * ```
 */
inline fun Iterable<String?>.trim(): List<String> = trimNulls().filterNot { it.isBlank() }

/** Returns a mutable list with the strings that are not `null` nor blank. */
inline fun Iterable<String?>.trimToMutableList(): MutableList<String> =
    trimNulls().filterNotTo(mutableListOf()) { it.isBlank() }

/**
 * Returns all the pairs of an element of this collection and an element of [other] (the cartesian product).
 *
 * ```kotlin
 * listOf(1, 2).combine(listOf("a", "b")) // [(1, a), (1, b), (2, a), (2, b)]
 * ```
 */
inline fun <T1, T2> Iterable<T1>.combine(other: Iterable<T2>): List<Pair<T1, T2>> =
    combine(other) { thisItem: T1, otherItem: T2 -> Pair(thisItem, otherItem) }

/**
 * Returns in a mutable list all the pairs of an element of this collection and an element of [other] (the cartesian product).
 */
inline fun <T1, T2> Iterable<T1>.combineToMutableList(other: Iterable<T2>): MutableList<Pair<T1, T2>> =
    combineToMutableList(other) { thisItem: T1, otherItem: T2 -> Pair(thisItem, otherItem) }

/**
 * Returns the result of [transform] for all the pairs of an element of this collection and an element of [other].
 *
 * ```kotlin
 * listOf(1, 2).combine(listOf(10, 20)) { a, b -> a * b } // [10, 20, 20, 40]
 * ```
 */
inline fun <T1, T2, R> Iterable<T1>.combine(
    other: Iterable<T2>,
    transform: (thisItem: T1, otherItem: T2) -> R
): List<R> = flatMap { thisItem -> other.map { otherItem -> transform(thisItem, otherItem) } }

/**
 * Returns in a mutable list the result of [transform] for all the pairs of an element of this collection and an element of [other].
 */
inline fun <T1, T2, R> Iterable<T1>.combineToMutableList(
    other: Iterable<T2>,
    transform: (thisItem: T1, otherItem: T2) -> R
): MutableList<R> = flatMapTo(mutableListOf()) { thisItem -> other.map { otherItem -> transform(thisItem, otherItem) } }

/** Returns a mutable list with the result of [transform] for each element. */
inline fun <T, R> Iterable<T>.mapToMutableList(transform: (T) -> R): MutableList<R> = mapTo(mutableListOf(), transform)

/**
 * Returns a mutable list with all the elements of the collections that [transform] returns for each element.
 */
inline fun <T, R> Iterable<T>.flatMapToMutableList(transform: (T) -> Iterable<R>): MutableList<R> =
    flatMapTo(mutableListOf(), transform)

/**
 * Creates a list of this size, with each element computed from its index by [predicate].
 *
 * ```kotlin
 * 3.timesToListOf { it * 2 } // [0, 2, 4]
 * ```
 */
inline fun <T> Int.timesToListOf(predicate: (Int) -> T): List<T> = (0 until this).map { predicate(it) }

/** Creates a mutable list of this size, with each element computed from its index by [predicate]. */
inline fun <T> Int.timesToMutableListOf(predicate: (Int) -> T): MutableList<T> =
    (0 until this).mapToMutableList { predicate(it) }

/**
 * Swaps the elements at the indices [i] and [j] of this list, in place.
 *
 * @return this list.
 * @throws IndexOutOfBoundsException if an index is out of the bounds of this list.
 */
fun <T> MutableList<T>.swap(i: Int, j: Int): MutableList<T> {
    return apply {
        val aux = this[i]
        this[i] = this[j]
        this[j] = aux
    }
}

/**
 * Returns a copy of this list with the elements at the indices [i] and [j] swapped.
 *
 * @throws IndexOutOfBoundsException if an index is out of the bounds of this list.
 */
fun <T> List<T>.swapped(i: Int, j: Int): List<T> = toMutableList().swap(i, j)

/**
 * Returns a random element of this list.
 *
 * @param generator source of randomness.
 * @throws IllegalArgumentException if this list is empty.
 */
inline fun <T> List<T>.getRandom(generator: Random = Random()): T = get(generator.nextInt(size))

/** Creates a list of [size] random integers, of any value. The [generator] is the source of randomness. */
inline fun randomIntList(size: Int, generator: Random = Random()) = size.timesToListOf { generator.nextInt() }

/**
 * Creates a list of [size] random integers from `0` (inclusive) to [bound] (exclusive).
 *
 * @param generator source of randomness.
 * @throws IllegalArgumentException if [bound] is not positive.
 */
inline fun randomIntList(size: Int, bound: Int, generator: Random = Random()) =
    size.timesToListOf { generator.nextInt(bound) }

/**
 * Creates a list of [size] random floats from `0.0` (inclusive) to `1.0` (exclusive). The [generator] is the source of randomness.
 */
inline fun randomFloatList(size: Int, generator: Random = Random()) = size.timesToListOf { generator.nextFloat() }

/**
 * Creates a list of [size] random doubles from `0.0` (inclusive) to `1.0` (exclusive). The [generator] is the source of randomness.
 */
inline fun randomDoubleList(size: Int, generator: Random = Random()) = size.timesToListOf { generator.nextDouble() }

/** Creates a list of [size] random booleans. The [generator] is the source of randomness. */
inline fun randomBooleanList(size: Int, generator: Random = Random()) = size.timesToListOf { generator.nextBoolean() }

/**
 * Puts each element in its own list.
 *
 * ```kotlin
 * listOf(1, 2).encapsulate() // [[1], [2]]
 * ```
 */
inline fun <T> List<T>.encapsulate(): List<List<T>> = map { listOf(it) }

/** Puts each element in its own mutable list, inside a mutable list. */
inline fun <T> List<T>.encapsulateToMutableList(): MutableList<MutableList<T>> = mapToMutableList { mutableListOf(it) }

/**
 * Joins all these lists in one, in order.
 *
 * ```kotlin
 * listOf(listOf(1), listOf(2, 3)).concat() // [1, 2, 3]
 * ```
 */
inline fun <T> List<List<T>>.concat(): List<T> = fold(listOf()) { acc, l -> acc + l }

/** Joins all these lists in one mutable list, in order. */
inline fun <T> List<List<T>>.concatToMutableList(): MutableList<T> = concat().toMutableList()

/**
 * Returns all the elements except the last one.
 *
 * ```kotlin
 * listOf(1, 2, 3).init() // [1, 2]
 * ```
 *
 * @throws IllegalArgumentException if this collection is empty.
 */
inline fun <T> Collection<T>.init(): List<T> = take(size - 1)

/** Half of the size of this collection, rounded down. */
inline val Collection<*>.half: Int get() = size / 2

/**
 * Returns the first [half] of the elements. If the size is odd, it has one element less than the [secondHalf].
 *
 * ```kotlin
 * listOf(1, 2, 3).firstHalf() // [1]
 * ```
 */
inline fun <T> Collection<T>.firstHalf(): List<T> = take(half)

/**
 * Returns the elements after the [firstHalf]. If the size is odd, it has one element more than the [firstHalf].
 *
 * ```kotlin
 * listOf(1, 2, 3).secondHalf() // [2, 3]
 * ```
 */
inline fun <T> Collection<T>.secondHalf(): List<T> = drop(half)

/**
 * Splits this collection in the elements before [index] and the elements from [index].
 *
 * ```kotlin
 * listOf(1, 2, 3).split(1) // ([1], [2, 3])
 * ```
 */
inline fun <T> Collection<T>.split(index: Int): Pair<List<T>, List<T>> = take(index) to drop(index)

/** Splits this collection in its [firstHalf] and its [secondHalf]. */
inline fun <T> Collection<T>.split(): Pair<List<T>, List<T>> = split(half)

/**
 * Returns [n] different random numbers from the [range].
 *
 * ```kotlin
 * uniqueRandoms(3, 1L..10L) // For example [7, 2, 9]
 * ```
 *
 * When [n] is more than half the size of the [range], it shuffles all the numbers of the range,
 * so use it with small ranges in that case.
 *
 * @throws IllegalArgumentException if the [range] has less than [n] numbers.
 */
fun uniqueRandoms(n: Int, range: LongRange = Long.MIN_VALUE .. Long.MAX_VALUE): Set<Long> {
    val elements = n.toBigInteger()

    if (range.size < elements) throw IllegalArgumentException("$n unique numbers not possible between $range, select a bigger range or reduce the number of unique numbers required.")

    val uniqueRands: Sequence<Long> = if (elements > range.size / TWO_BIG) {
        range.shuffled().asSequence()
    } else {
        generateSequence { range.random() }.distinct()
    }

    return uniqueRands
        .take(n)
        .toSet()

}
