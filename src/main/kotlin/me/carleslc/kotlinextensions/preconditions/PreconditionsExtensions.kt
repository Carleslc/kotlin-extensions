@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.preconditions

import me.carleslc.kotlinextensions.standard.*
import me.carleslc.kotlinextensions.standard.*
import java.math.BigDecimal
import java.math.BigInteger

/**
 * Returns this value if it matches the [requirement], or throws the exception created by [throwable] otherwise.
 *
 * ```kotlin
 * val age = input.toInt().require({ this >= 0 }, { IllegalStateException("Negative age: $this") })
 * ```
 *
 * @param requirement condition that this value must match.
 * @param throwable creates the exception to throw, from this value.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 * @return this value.
 */
inline fun <T> T.require(requirement: T.() -> Boolean, noinline throwable: T.() -> Throwable = { IllegalArgumentException("$this does not match requirements") }, noinline elseBlock: T.() -> Unit = {}): T = if (run(requirement)) this else {
    run(elseBlock.with(this).andThrow(throwable()))
}

/**
 * Returns this value if it matches the [requirement], or throws [throwable] otherwise.
 *
 * @param requirement condition that this value must match.
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 * @return this value.
 */
inline fun <T> T.require(requirement: T.() -> Boolean, throwable: Throwable = IllegalArgumentException("$this does not match requirements"), noinline elseBlock: T.() -> Unit = {}): T = require(requirement, { throwable }, elseBlock)

/**
 * Returns this value if it matches the [requirement], or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * ```kotlin
 * val age = input.toInt().require({ this >= 0 }, "age cannot be negative")
 * ```
 *
 * @param requirement condition that this value must match.
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 * @return this value.
 */
inline fun <T> T.require(requirement: T.() -> Boolean, message: String = "$this does not match requirements", noinline elseBlock: T.() -> Unit = {}): T = require(requirement, IllegalArgumentException(message), elseBlock)

/**
 * Returns this value if it matches the [requirement], or throws an [IllegalArgumentException] otherwise.
 *
 * ```kotlin
 * val even = 4.require { this % 2 == 0 } // 4
 * ```
 */
inline fun <T> T.require(requirement: T.() -> Boolean): T = require(requirement, "$this does not match requirements")

/**
 * Returns this value if it is not `null`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> T?.requireNotNull(throwable: Throwable = IllegalArgumentException("cannot be null"), noinline elseBlock: () -> Unit = {}): T = if (this != null) this else {
    run(elseBlock.andThrow(throwable))
}

/**
 * Returns this value if it is not `null`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> T?.requireNotNull(message: String = "cannot be null", noinline elseBlock: () -> Unit = {}): T = requireNotNull(IllegalArgumentException(message), elseBlock)

/** Returns this value if it is not `null`, or throws an [IllegalArgumentException] otherwise. */
inline fun <T> T?.requireNotNull(): T = requireNotNull("cannot be null")

/**
 * Returns this string if it is not `null` nor blank, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun String?.requireNotBlank(throwable: Throwable = IllegalArgumentException("cannot be blank"), noinline elseBlock: () -> Unit = {}): String = if (!isNullOrBlank()) this else {
    run(elseBlock.andThrow(throwable))
}

/**
 * Returns this string if it is not `null` nor blank, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun String?.requireNotBlank(message: String = "cannot be blank", noinline elseBlock: () -> Unit = {}): String = requireNotBlank(IllegalArgumentException(message), elseBlock)

/**
 * Returns this string if it is not `null` nor blank, or throws an [IllegalArgumentException] otherwise.
 */
inline fun String?.requireNotBlank(): String = requireNotBlank("cannot be blank")

/**
 * Returns this collection if it is not empty, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Collection<T>.requireNotEmpty(throwable: Throwable = IllegalArgumentException("cannot be empty"), noinline elseBlock: Collection<T>.() -> Unit = {}): Collection<T> = require({ isNotEmpty() }, throwable, elseBlock)

/**
 * Returns this collection if it is not empty, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Collection<T>.requireNotEmpty(message: String = "cannot be empty", noinline elseBlock: Collection<T>.() -> Unit = {}): Collection<T> = requireNotEmpty(IllegalArgumentException(message), elseBlock)

/** Returns this collection if it is not empty, or throws an [IllegalArgumentException] otherwise. */
inline fun <T> Collection<T>.requireNotEmpty(): Collection<T> = requireNotEmpty("cannot be empty")

/**
 * Returns this array if it is not empty, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Array<T>.requireNotEmpty(throwable: Throwable = IllegalArgumentException("cannot be empty"), noinline elseBlock: Array<T>.() -> Unit = {}): Array<T> = require({ isNotEmpty() }, throwable, elseBlock)

/**
 * Returns this array if it is not empty, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Array<T>.requireNotEmpty(message: String = "cannot be empty", noinline elseBlock: Array<T>.() -> Unit = {}): Array<T> = requireNotEmpty(IllegalArgumentException(message), elseBlock)

/** Returns this array if it is not empty, or throws an [IllegalArgumentException] otherwise. */
inline fun <T> Array<T>.requireNotEmpty(): Array<T> = requireNotEmpty(IllegalArgumentException("cannot be empty"))

/**
 * Returns this collection if it has [size] elements, or throws [throwable] otherwise.
 *
 * @param size number of elements that this collection must have.
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Collection<T>.requireSize(size: Int, throwable: Throwable = IllegalArgumentException("must be of size $size"), noinline elseBlock: Collection<T>.() -> Unit = {}): Collection<T> = require({ this.size == size }, throwable, elseBlock)

/**
 * Returns this collection if it has [size] elements, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param size number of elements that this collection must have.
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Collection<T>.requireSize(size: Int, message: String = "must be of size $size", noinline elseBlock: Collection<T>.() -> Unit = {}): Collection<T> = requireSize(size, IllegalArgumentException(message), elseBlock)

/**
 * Returns this collection if it has [size] elements, or throws an [IllegalArgumentException] otherwise.
 */
inline fun <T> Collection<T>.requireSize(size: Int): Collection<T> = requireSize(size, "must be of size $size")

/**
 * Returns this array if it has [size] elements, or throws [throwable] otherwise.
 *
 * @param size number of elements that this array must have.
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Array<T>.requireSize(size: Int, throwable: Throwable = IllegalArgumentException("must be of size $size"), noinline elseBlock: Array<T>.() -> Unit = {}): Array<T> = require({ this.size == size }, throwable, elseBlock)

/**
 * Returns this array if it has [size] elements, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param size number of elements that this array must have.
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
inline fun <T> Array<T>.requireSize(size: Int, message: String = "must be of size $size", noinline elseBlock: Array<T>.() -> Unit = {}): Array<T> = requireSize(size, IllegalArgumentException(message), elseBlock)

/** Returns this array if it has [size] elements, or throws an [IllegalArgumentException] otherwise. */
inline fun <T> Array<T>.requireSize(size: Int): Array<T> = requireSize(size, "must be of size $size")

/**
 * Returns this number if it is not `0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Byte.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultByte()}"), elseBlock: () -> Unit = {}): Byte = require({ this != defaultByte() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Byte.requireNonDefault(message: String = "cannot be ${defaultByte()}", elseBlock: () -> Unit = {}): Byte = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Byte.requireNonDefault(): Byte = requireNonDefault("cannot be ${defaultByte()}")

/**
 * Returns this number if it is not `0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Short.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultShort()}"), elseBlock: () -> Unit = {}): Short = require({ this != defaultShort() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Short.requireNonDefault(message: String = "cannot be ${defaultShort()}", elseBlock: () -> Unit = {}): Short = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Short.requireNonDefault(): Short = requireNonDefault("cannot be ${defaultShort()}")

/**
 * Returns this number if it is not `0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Int.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultInt()}"), elseBlock: () -> Unit = {}): Int = require({ this != defaultInt() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Int.requireNonDefault(message: String = "cannot be ${defaultInt()}", elseBlock: () -> Unit = {}): Int = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Int.requireNonDefault(): Int = requireNonDefault("cannot be ${defaultInt()}")

/**
 * Returns this number if it is not `0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Long.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultLong()}"), elseBlock: () -> Unit = {}): Long = require({ this != defaultLong() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Long.requireNonDefault(message: String = "cannot be ${defaultLong()}", elseBlock: () -> Unit = {}): Long = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Long.requireNonDefault(): Long = requireNonDefault("cannot be ${defaultLong()}")

/**
 * Returns this number if it is not `0.0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Float.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultFloat()}"), elseBlock: () -> Unit = {}): Float = require({ this != defaultFloat() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0.0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Float.requireNonDefault(message: String = "cannot be ${defaultFloat()}", elseBlock: () -> Unit = {}): Float = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0.0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Float.requireNonDefault(): Float = requireNonDefault("cannot be ${defaultFloat()}")

/**
 * Returns this number if it is not `0.0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Double.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultDouble()}"), elseBlock: () -> Unit = {}): Double = require({ this != defaultDouble() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0.0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun Double.requireNonDefault(message: String = "cannot be ${defaultDouble()}", elseBlock: () -> Unit = {}): Double = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0.0`, or throws an [IllegalArgumentException] otherwise. */
inline fun Double.requireNonDefault(): Double = requireNonDefault("cannot be ${defaultDouble()}")

/**
 * Returns this string if it is not empty, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun String.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultString()}"), elseBlock: () -> Unit = {}): String = require({ this != defaultString() }, throwable, { run(elseBlock) })

/**
 * Returns this string if it is not empty, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun String.requireNonDefault(message: String = "cannot be ${defaultString()}", elseBlock: () -> Unit = {}): String = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this string if it is not empty, or throws an [IllegalArgumentException] otherwise. */
inline fun String.requireNonDefault(): String = requireNonDefault("cannot be ${defaultString()}")

/**
 * Returns this number if it is not `0`, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun BigInteger.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultBigInteger()}"), elseBlock: () -> Unit = {}): BigInteger = require({ this != defaultBigInteger() }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun BigInteger.requireNonDefault(message: String = "cannot be ${defaultBigInteger()}", elseBlock: () -> Unit = {}): BigInteger = requireNonDefault(IllegalArgumentException(message), elseBlock)

/** Returns this number if it is not `0`, or throws an [IllegalArgumentException] otherwise. */
inline fun BigInteger.requireNonDefault(): BigInteger = requireNonDefault("cannot be ${defaultBigInteger()}")

/**
 * Returns this number if it is not `0`, with any scale, or throws [throwable] otherwise.
 *
 * @param throwable exception to throw.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun BigDecimal.requireNonDefault(throwable: Throwable = IllegalArgumentException("cannot be ${defaultBigDecimal()}"), elseBlock: () -> Unit = {}): BigDecimal = require({ compareTo(defaultBigDecimal()) != 0 }, throwable, { run(elseBlock) })

/**
 * Returns this number if it is not `0`, with any scale, or throws an [IllegalArgumentException] with a [message] otherwise.
 *
 * @param message message of the exception.
 * @param elseBlock code to run before throwing, if the requirement is not met.
 */
fun BigDecimal.requireNonDefault(message: String = "cannot be ${defaultBigDecimal()}", elseBlock: () -> Unit = {}): BigDecimal = requireNonDefault(IllegalArgumentException(message), elseBlock)

/**
 * Returns this number if it is not `0`, with any scale, or throws an [IllegalArgumentException] otherwise.
 */
inline fun BigDecimal.requireNonDefault(): BigDecimal = requireNonDefault("cannot be ${defaultBigDecimal()}")