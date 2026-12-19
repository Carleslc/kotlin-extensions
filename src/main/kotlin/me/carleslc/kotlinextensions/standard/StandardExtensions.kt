@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.standard

import me.carleslc.kotlinextensions.preconditions.requireSize
import arrow.core.Either
import arrow.core.getOrElse
import java.io.PrintStream
import java.math.BigDecimal
import java.math.BigInteger

/**
 * Marks code that needs a fix, throwing an [Error] if it runs.
 *
 * @throws Error always.
 */
inline fun FIXME(): Nothing = throw Error("An operation needs a fix.")

/**
 * Marks code that needs a fix, throwing an [Error] with the [reason] if it runs.
 *
 * ```kotlin
 * FIXME("handle negative values") // Error: An operation needs a fix: handle negative values
 * ```
 *
 * @throws Error always.
 */
inline fun FIXME(reason: String): Nothing = throw Error("An operation needs a fix: $reason")

/** Runs the [block] forever, until it throws an exception or returns from the enclosing function. */
inline fun loop(block: () -> Unit) = run { while (true) block() }



/**
 * Runs the [predicate] this number of times, with the index of each time from `0`.
 *
 * ```kotlin
 * 10 times { println("Hello $it") } // Prints "Hello 0" to "Hello 9"
 * 3 * { println("Hi") }             // Prints "Hi" 3 times
 * ```
 */
inline infix operator fun Int.times(predicate: (Int) -> Unit) = repeat(this, predicate)

/**
 * Returns the result of [block] applied to this value, or this value if [block] is `null`.
 *
 * ```kotlin
 * 5 with { this * 2 } // 10
 * ```
 */
inline infix fun <T> T.with(noinline block: (T.() -> T)?): T = block?.invoke(this) ?: this

/** Returns this value as a nullable type. */
inline fun <T> T.asNullable(): T? = this

/** Returns `true` if this value is `null`. */
inline fun <T> T?.isNull(): Boolean = this == null

/** Returns `true` if this value is not `null`. */
inline fun <T> T?.isNotNull(): Boolean = this != null

/** Default value of a [Byte]: `0`. */
inline fun defaultByte(): Byte = 0

/** Default value of a [Short]: `0`. */
inline fun defaultShort(): Short = 0

/** Default value of an [Int]: `0`. */
inline fun defaultInt(): Int = 0

/** Default value of a [Long]: `0`. */
inline fun defaultLong(): Long = 0L

/** Default value of a [Float]: `0.0`. */
inline fun defaultFloat(): Float = 0f

/** Default value of a [Double]: `0.0`. */
inline fun defaultDouble(): Double = 0.0

/** Default value of a [Boolean]: `false`. */
inline fun defaultBoolean(): Boolean = false

/** Default value of a [BigInteger]: [BigInteger.ZERO]. */
inline fun defaultBigInteger(): BigInteger = BigInteger.ZERO

/** Default value of a [BigDecimal]: [BigDecimal.ZERO]. */
inline fun defaultBigDecimal(): BigDecimal = BigDecimal.ZERO

/** Default value of a [String]: the empty string. */
inline fun defaultString(): String = ""

/** Returns the result of [block] with this value, or the result of [nullBlock] if this value is `null`. */
inline fun <T, R> T?.letOrElse(nullBlock: () -> R, block: (T) -> R): R = this?.let(block) ?: nullBlock()

/**
 * Returns the result of [block] with this value, or [nullValue] if this value is `null`.
 *
 * ```kotlin
 * val nullable: String? = "kotlin"
 * nullable.letOrElse("default") { it.uppercase() } // "KOTLIN", or "default" if nullable is null
 * ```
 */
inline fun <T, R> T?.letOrElse(nullValue: R, block: (T) -> R): R = letOrElse({ nullValue }, block)

/**
 * Runs the [block] only if this boolean is `true`.
 *
 * ```kotlin
 * true.letIfTrue { println("yes") } // Prints "yes"
 * ```
 */
inline fun Boolean.letIfTrue(block: () -> Unit): Unit = letIfTrue(block, {})

/** Runs the [block] only if this boolean is `false`. */
inline fun Boolean.letIfFalse(block: () -> Unit) = letIfTrue({}, block)

/**
 * Returns the result of [ifBlock] if this boolean is `true`, or the result of [elseBlock] otherwise.
 *
 * ```kotlin
 * false.letIfTrue({ "yes" }, { "no" }) // "no"
 * ```
 */
inline fun <R> Boolean.letIfTrue(ifBlock: () -> R, elseBlock: () -> R): R = letIf({ this }, { run(ifBlock) }, { run(elseBlock) })

/** Runs the [ifBlock] with this value only if it matches the [condition]. */
inline fun <T> T.letIf(condition: T.() -> Boolean, ifBlock: (T) -> Unit): Unit = letIf(condition, ifBlock) {}

/**
 * Returns the result of [ifBlock] with this value if it matches the [condition], or the result of [elseBlock] otherwise.
 *
 * ```kotlin
 * 5.letIf({ this > 3 }, { it * 2 }, { it }) // 10
 * ```
 */
inline fun <T, R> T.letIf(condition: T.() -> Boolean, ifBlock: (T) -> R, elseBlock: (T) -> R): R = if (run(condition)) run(ifBlock) else run(elseBlock)

/** Runs the [block] only if this boolean is `true`, and returns this boolean. */
inline fun Boolean.alsoIfTrue(block: () -> Unit): Boolean = alsoIfTrue(block, {})

/** Runs the [block] only if this boolean is `false`, and returns this boolean. */
inline fun Boolean.alsoIfFalse(block: () -> Unit): Boolean = alsoIfTrue({}, block)

/**
 * Runs the [ifBlock] if this boolean is `true`, or the [elseBlock] otherwise, and returns this boolean.
 */
inline fun Boolean.alsoIfTrue(ifBlock: () -> Unit, elseBlock: () -> Unit): Boolean = alsoIf({ this }, { run(ifBlock) }, { run(elseBlock) })

/**
 * Runs the [ifBlock] with this value only if it matches the [condition], and returns this value.
 *
 * ```kotlin
 * 15.alsoIf({ this > 10 }) { println("$it is big") } // Prints "15 is big" and returns 15
 * ```
 */
inline fun <T> T.alsoIf(condition: T.() -> Boolean, ifBlock: (T) -> Unit): T = alsoIf(condition, ifBlock) {}

/**
 * Runs the [ifBlock] with this value if it matches the [condition], or the [elseBlock] otherwise, and returns this value.
 */
inline fun <T, R> T.alsoIf(condition: T.() -> Boolean, ifBlock: (T) -> R, elseBlock: (T) -> R): T = also { if (run(condition)) run(ifBlock) else run(elseBlock) }

/**
 * Returns a function that runs the [block] and then this function, returning its result.
 *
 * ```kotlin
 * val greet = { println("Hi") } butBefore { println("Hello") }
 * greet() // Prints "Hello" and then "Hi"
 * ```
 */
inline infix fun <T> (() -> T).butBefore(crossinline block: () -> Unit): () -> T = { block(); this() }

/**
 * Returns a function that calls this function with the result of [block].
 *
 * ```kotlin
 * val double = { x: Int -> x * 2 } butBefore { 21 }
 * double() // 42
 * ```
 */
inline infix fun <T, R> ((T) -> R).butBefore(crossinline block: () -> T): () -> R = { this(block()) }

/**
 * Returns a function that runs this function and then the [block] with its result, returning the result of [block].
 *
 * ```kotlin
 * ({ 21 } andThen { this * 2 })() // 42
 * ```
 */
inline infix fun <T, R> (() -> T).andThen(crossinline block: T.() -> R): () -> R = { block(this()) }

/**
 * Returns a function that runs this function and then throws the exception that [throwable] creates from its result.
 */
inline infix fun <T> (() -> T).andThrow(crossinline throwable: T.() -> Throwable): () -> Nothing = andThen { throw throwable() }

/** Returns a function that runs this function and then throws [throwable]. */
inline infix fun <T> (() -> T).andThrow(throwable: Throwable): () -> Nothing = andThrow { throwable }

/** Returns a function that runs this function and then returns [value]. */
inline infix fun <T, R> (() -> T).andReturn(value: R): () -> R = andThen { value }

/** Returns a function that runs this function and then returns [value]. The same as [andReturn]. */
inline fun <T, R> (() -> T).returnValue(value: R): () -> R = andReturn(value)

/** Returns a function that runs this function and then returns [defaultByte]. */
inline fun <T> (() -> T).returnByte(): () -> Byte = andReturn(defaultByte())

/** Returns a function that runs this function and then returns [defaultShort]. */
inline fun <T> (() -> T).returnShort(): () -> Short = andReturn(defaultShort())

/** Returns a function that runs this function and then returns [defaultInt]. */
inline fun <T> (() -> T).returnInt(): () -> Int = andReturn(defaultInt())

/** Returns a function that runs this function and then returns [defaultLong]. */
inline fun <T> (() -> T).returnLong(): () -> Long = andReturn(defaultLong())

/** Returns a function that runs this function and then returns [defaultFloat]. */
inline fun <T> (() -> T).returnFloat(): () -> Float = andReturn(defaultFloat())

/** Returns a function that runs this function and then returns [defaultDouble]. */
inline fun <T> (() -> T).returnDouble(): () -> Double = andReturn(defaultDouble())

/** Returns a function that runs this function and then returns [defaultBigInteger]. */
inline fun <T> (() -> T).returnBigInteger(): () -> BigInteger = andReturn(defaultBigInteger())

/** Returns a function that runs this function and then returns [defaultBigDecimal]. */
inline fun <T> (() -> T).returnBigDecimal(): () -> BigDecimal = andReturn(defaultBigDecimal())

/** Returns a function that runs this function and then returns [defaultString]. */
inline fun <T> (() -> T).returnString(): () -> String = andReturn(defaultString())

/** Returns a function that runs this function and then returns `true`. */
inline fun <T> (() -> T).returnTrue(): () -> Boolean = andReturn(true)

/** Returns a function that runs this function and then returns `false`. */
inline fun <T> (() -> T).returnFalse(): () -> Boolean = andReturn(false)

/** Returns a function that runs this function and then returns [defaultBoolean]. */
inline fun <T> (() -> T).returnBoolean(): () -> Boolean = andReturn(defaultBoolean())

/** Returns a function that runs this function and then returns `null`. */
inline fun <T> (() -> T).returnNull(): () -> T? = andReturn(null)

/** Returns a function that runs this function and then returns [Unit]. */
inline fun <T> (() -> T).returnUnit(): () -> Unit = andReturn(Unit)

/**
 * Prints this value without a line break, and returns it.
 *
 * ```kotlin
 * 42.print() // Prints "42 = "
 * ```
 *
 * @param outStream where to print.
 * @param transform how to show this value, from its `toString()`. By default it adds ` = ` after it.
 */
inline fun <T> T.print(outStream: PrintStream = System.out, noinline transform: (String) -> String = { "$it = " }): T = also { outStream.print(toString().with(transform)) }

/**
 * Prints the result of [what] applied to this value in a line, and returns that result.
 *
 * ```kotlin
 * "kotlin".println { it.length } // Prints "6" and returns 6
 * ```
 *
 * @param outStream where to print.
 */
inline fun <T, R> T.println(outStream: PrintStream = System.out, what: (T) -> R): R = what(this).apply { outStream.println(this) }

/**
 * Prints this value in a line, after a [tag] if it is not blank, and returns this value.
 *
 * ```kotlin
 * 42.println("value") // Prints "value = 42" and returns 42
 * ```
 *
 * As it is an extension of any value, inside a class `println("text")` calls `this.println("text")`
 * and prints `text = ` followed by the object. Call `kotlin.io.println("text")` there.
 *
 * @param tag text to print before this value.
 * @param separator text between the [tag] and this value.
 * @param outStream where to print.
 */
inline fun <T> T.println(tag: String = "", separator: String = " = ", outStream: PrintStream = System.out): T = also { outStream.println(if (tag.isBlank()) it else "$tag$separator$it") }

/**
 * Returns a function like this one, with its two parameters in the opposite order.
 *
 * ```kotlin
 * val minus = { a: Int, b: Int -> a - b }
 * minus.flip()(1, 10) // 9
 * ```
 */
inline fun <A, B, C> ((A, B) -> C).flip(): (B, A) -> C = { a, b -> this(b, a) }

/** Calls this function and returns its result. */
inline fun <R> (() -> R).run() = invoke()

/** Returns a function without parameters that calls this function with [param]. The same as [with]. */
inline infix fun <T, R> ((T) -> R).bind(param: T): () -> R = with(param)

/**
 * Returns a function without parameters that calls this function with [param] (partial application).
 *
 * ```kotlin
 * val double = { x: Int -> x * 2 }
 * val ten = double with 5
 * ten() // 10
 * ```
 */
inline infix fun <T, R> ((T) -> R).with(param: T): () -> R = { this(param) }

/**
 * Returns a function without parameters that calls this function with the given parameters (partial application).
 *
 * ```kotlin
 * val sum = { a: Int, b: Int -> a + b }
 * val three = sum.with(1, 2)
 * three() // 3
 * ```
 */
inline fun <T1, T2, R> ((T1, T2) -> R).with(param1: T1, param2: T2): () -> R = { this(param1, param2) }

/**
 * Returns a function without parameters that calls this function with the given parameters (partial application).
 */
inline fun <T1, T2, T3, R> ((T1, T2, T3) -> R).with(param1: T1, param2: T2, param3: T3): () -> R = { this(param1, param2, param3) }

/**
 * Returns a function without parameters that calls this function with the given parameters (partial application).
 */
inline fun <T1, T2, T3, T4, R> ((T1, T2, T3, T4) -> R).with(param1: T1, param2: T2, param3: T3, param4: T4): () -> R = { this(param1, param2, param3, param4) }

/**
 * Returns a function without parameters that calls this function with the given parameters (partial application).
 */
inline fun <T1, T2, T3, T4, T5, R> ((T1, T2, T3, T4, T5) -> R).with(param1: T1, param2: T2, param3: T3, param4: T4, param5: T5): () -> R = { this(param1, param2, param3, param4, param5) }

/**
 * Returns a function without parameters that calls this function with the given parameters (partial application).
 */
inline fun <T1, T2, T3, T4, T5, T6, R> ((T1, T2, T3, T4, T5, T6) -> R).with(param1: T1, param2: T2, param3: T3, param4: T4, param5: T5, param6: T6): () -> R = { this(param1, param2, param3, param4, param5, param6) }

/**
 * Returns a function like this one that receives its 1 parameter in an array.
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 1 element.
 */
inline fun <T, R> ((T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(1); this(a[0]) }

/**
 * Returns a function like this one that receives its 2 parameters in an array.
 *
 * ```kotlin
 * val sum = { a: Int, b: Int -> a + b }
 * sum.collapseParams()(arrayOf(1, 2)) // 3
 * ```
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 2 elements.
 */
inline fun <T, R> ((T, T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(2); this(a[0], a[1]) }

/**
 * Returns a function like this one that receives its 3 parameters in an array.
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 3 elements.
 */
inline fun <T, R> ((T, T, T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(3); this(a[0], a[1], a[2]) }

/**
 * Returns a function like this one that receives its 4 parameters in an array.
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 4 elements.
 */
inline fun <T, R> ((T, T, T, T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(4); this(a[0], a[1], a[2], a[3]) }

/**
 * Returns a function like this one that receives its 5 parameters in an array.
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 5 elements.
 */
inline fun <T, R> ((T, T, T, T, T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(5); this(a[0], a[1], a[2], a[3], a[4]) }

/**
 * Returns a function like this one that receives its 6 parameters in an array.
 *
 * @throws IllegalArgumentException when the returned function is called with an array that does not have 6 elements.
 */
inline fun <T, R> ((T, T, T, T, T, T) -> R).collapseParams(): (Array<T>) -> R = { a -> a.requireSize(6); this(a[0], a[1], a[2], a[3], a[4], a[5]) }

/** Returns the value if this is a [Either.Right], or `true` if it is a [Either.Left] with an exception. */
inline fun Either<Throwable, Boolean>.getOrTrue() = getOrElse { true }

/**
 * Returns the value if this is a [Either.Right], or `false` if it is a [Either.Left] with an exception.
 */
inline fun Either<Throwable, Boolean>.getOrFalse() = getOrElse { false }

/**
 * Runs the [tryBlock] and returns its result in a [Either.Right], or the exception that it throws in a [Either.Left].
 * Fatal exceptions, like [VirtualMachineError] or [InterruptedException], are thrown instead.
 *
 * ```kotlin
 * Try { "42".toInt() }  // Either.Right(42)
 * Try { "abc".toInt() } // Either.Left(NumberFormatException)
 * ```
 */
inline fun <R> Try(tryBlock: () -> R): Either<Throwable, R> = Either.catch(tryBlock)
