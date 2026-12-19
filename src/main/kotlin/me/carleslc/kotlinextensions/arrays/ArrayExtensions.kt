@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.arrays

import me.carleslc.kotlinextensions.collections.timesToListOf
import java.util.*

/**
 * Two-dimensional array, as an array of rows.
 */
typealias Matrix<T> = Array<Array<T>>

/**
 * Array literals.
 *
 * ```kotlin
 * val array = A[1, 2, 3] // arrayOf(1, 2, 3)
 * ```
 */
object A {
    /**
     * Returns an array with the given elements, like [arrayOf].
     */
    inline operator fun <reified T> get(vararg ts: T) = Array<T>(ts.size) { i -> ts[i] }
}

/**
 * Creates an array of this size, with each element computed from its index by [predicate].
 *
 * ```kotlin
 * 3.timesToArrayOf { it * 2 } // [0, 2, 4]
 * ```
 */
inline fun <reified T> Int.timesToArrayOf(predicate: (Int) -> T) = timesToListOf(predicate).toTypedArray()

/**
 * Returns `true` if this array is `null` or empty.
 */
inline fun <T> Array<T>?.isBlank(): Boolean = isNullOrEmpty()

/**
 * Returns `true` if some element of this array is `null`.
 */
inline fun <T> Array<T?>.anyNull(): Boolean = any { it == null }

/**
 * Returns `true` if all the elements of this array are `null`, or if it is empty.
 */
inline fun <T> Array<T?>.allNull(): Boolean = all { it == null }

/**
 * Returns `true` if some element of this two-dimensional array is `null`.
 */
inline fun <T> Array<Array<T?>>.anyNull(): Boolean = any { it.anyNull() }

/**
 * Returns `true` if all the elements of this two-dimensional array are `null`, or if it has no elements.
 */
inline fun <T> Array<Array<T?>>.allNull(): Boolean = all { it.allNull() }

/**
 * Returns `true` if some element of this two-dimensional array matches the [predicate].
 */
inline fun <T> Array<Array<T>>.anyInner(predicate: (T) -> Boolean): Boolean = any { it.any(predicate) }

/**
 * Returns `true` if all the elements of this two-dimensional array match the [predicate], or if it has no elements.
 */
inline fun <T> Array<Array<T>>.allInner(predicate: (T) -> Boolean): Boolean = all { it.all(predicate) }

/**
 * Half of the size of this array, rounded down.
 */
inline val Array<*>.half: Int get() = size / 2

/**
 * Swaps the elements at the indices [i] and [j] of this array, in place.
 *
 * @return this array.
 * @throws IndexOutOfBoundsException if an index is out of the bounds of this array.
 */
fun <T> Array<T>.swap(i: Int, j: Int): Array<T> {
    return apply {
        val aux = this[i]
        this[i] = this[j]
        this[j] = aux
    }
}

/**
 * Returns a random element of this array.
 *
 * @param generator source of randomness.
 * @throws IllegalArgumentException if this array is empty.
 */
inline fun <T> Array<T>.getRandom(generator: Random = Random()): T = get(generator.nextInt(size))

/**
 * Shuffles the elements of this array randomly, in place.
 *
 * @param generator source of randomness.
 * @return this array.
 */
inline fun <reified T> Array<T>.shuffle(generator: Random = Random()): Array<T> {
    return apply {
        for (i in size downTo 2)
            swap(i - 1, generator.nextInt(i))
    }
}

/**
 * Returns an empty two-dimensional array.
 */
inline fun <reified T> array2dOf(): Array<Array<T>> = arrayOf()

/**
 * Returns a two-dimensional array with the given rows.
 *
 * ```kotlin
 * array2dOf(arrayOf(1, 2), arrayOf(3, 4)) // [[1, 2], [3, 4]]
 * ```
 */
inline fun <reified T> array2dOf(vararg ts: Array<T>) = Array<Array<T>>(ts.size) { ts[it] }

/**
 * Creates a two-dimensional array with a number of [rows], with each row created from its index by [initCol].
 * The rows can have different sizes.
 *
 * ```kotlin
 * array2d(3) { row -> Array(row + 1) { row } } // [[0], [1, 1], [2, 2, 2]]
 * ```
 */
inline fun <reified T> array2d(rows: Int, initCol: (Int) -> Array<T>) = Array<Array<T>>(rows) { row -> initCol(row) }

/**
 * Creates a matrix of [rows] x [cols], with each element computed from its row and column by [init].
 *
 * ```kotlin
 * matrix(2, 3) { row, col -> row * 3 + col } // [[0, 1, 2], [3, 4, 5]]
 * ```
 */
inline fun <reified T> matrix(rows: Int, cols: Int, init: (Int, Int) -> T): Matrix<T> {
    return array2d(rows) { row -> Array<T>(cols) { col -> init(row, col) } }
}

/**
 * Creates a matrix of [rows] x [cols] with the same value [init] in all its elements.
 *
 * ```kotlin
 * matrixOf(2, 2, 0) // [[0, 0], [0, 0]]
 * ```
 */
inline fun <reified T> matrixOf(rows: Int, cols: Int, init: T): Matrix<T> {
    return matrix(rows, cols) { _,_ -> init }
}

/**
 * Creates a matrix of [rows] x [cols] with `null` in all its elements.
 */
inline fun <reified T> matrixOfNulls(rows: Int, cols: Int): Matrix<T?> = matrix<T?>(rows, cols) { _, _ -> null }

/**
 * Returns a copy of this two-dimensional array, with a copy of each row.
 * The elements themselves are not copied.
 */
inline fun <reified T> Array<Array<T>>.copy() = Array(size) { get(it).copyOf() }

/**
 * Indices of the rows of this two-dimensional array.
 */
inline val <T> Array<Array<T>>.rows get() = indices

/**
 * Indices of the columns of this matrix, from its first row. It is empty if there are no rows.
 */
inline val <T> Matrix<T>.columns get() = if (isEmpty()) (0..-1) else this[0].indices

/**
 * Index of the last row of this two-dimensional array, or `-1` if it is empty.
 */
inline val <T> Array<Array<T>>.lastRowIndex get() = lastIndex

/**
 * Index of the last column of this matrix, from its first row, or `-1` if there are no rows.
 */
inline val <T> Matrix<T>.lastColumnIndex get() = if (isEmpty()) -1 else this[0].lastIndex

/**
 * Number of rows of this two-dimensional array.
 */
inline val <T> Array<Array<T>>.rowSize get() = size

/**
 * Number of columns of this matrix, from its first row, or `0` if there are no rows.
 */
inline val <T> Matrix<T>.columnSize get() = lastColumnIndex + 1

/**
 * Number of elements of this two-dimensional array, adding the sizes of all its rows.
 */
inline val <T> Array<Array<T>>.totalSize get() = fold(0) { acc, col -> acc + col.size }
