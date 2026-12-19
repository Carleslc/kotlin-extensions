@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.conversions

import me.carleslc.kotlinextensions.standard.Try

/** Returns `false` if this number is `0`, or `true` otherwise. */
inline fun Long.toBoolean() = when (this) {
    0L -> false
    else -> true
}

/**
 * Returns `0` for `false`, or `-1` (all bits set) for `true`, so the bitwise `inv()` of `true` is `false`.
 */
inline fun Boolean.toLong() = when (this) {
    false -> 0L
    true -> -1L // All bits to 1, supports bitwise not to be false
}

/** Returns `false` if this number is `0.0`, or `true` otherwise. */
inline fun Double.toBoolean() = when (this) {
    0.0 -> false
    else -> true
}

/** Returns `0.0` for `false`, or `-1.0` for `true`. */
inline fun Boolean.toDouble() = when (this) {
    false -> 0.0
    true -> -1.0
}

/** Returns `false` if this number is `0`, or `true` otherwise. */
inline fun Byte.toBoolean() = toLong().toBoolean()

/** Returns `0` for `false`, or `-1` (all bits set) for `true`. */
inline fun Boolean.toByte() = toLong().toByte()

/** Returns `false` if this number is `0`, or `true` otherwise. */
inline fun Short.toBoolean() = toLong().toBoolean()

/** Returns `0` for `false`, or `-1` (all bits set) for `true`. */
inline fun Boolean.toShort() = toLong().toShort()

/** Returns `false` if this number is `0`, or `true` otherwise. */
inline fun Int.toBoolean() = toLong().toBoolean()

/** Returns `0` for `false`, or `-1` (all bits set) for `true`. */
inline fun Boolean.toInt() = toLong().toInt()

/** Returns `false` if this number is `0.0`, or `true` otherwise. */
inline fun Float.toBoolean() = toDouble().toBoolean()

/** Returns `0.0` for `false`, or `-1.0` for `true`. */
inline fun Boolean.toFloat() = toDouble().toFloat()

/** Bits of this number in the IEEE 754 format, like [java.lang.Double.doubleToRawLongBits]. */
inline fun Double.toBits(): Long = java.lang.Double.doubleToRawLongBits(this)

/** Bits of this number in the IEEE 754 format, like [java.lang.Float.floatToRawIntBits]. */
inline fun Float.toBits(): Int = java.lang.Float.floatToRawIntBits(this)

/**
 * Bits of this number as a string of `0` and `1`, without leading zeros.
 * Negative numbers are shown in two's complement.
 *
 * ```kotlin
 * 5.toBinaryString() // "101"
 * ```
 */
inline fun Int.toBinaryString(): String = java.lang.Integer.toBinaryString(this)

/**
 * Bits of this number as a string of `0` and `1`, without leading zeros.
 * Negative numbers are shown in two's complement.
 */
inline fun Long.toBinaryString(): String = java.lang.Long.toBinaryString(this)

/** Bits of this number in the IEEE 754 format, as a string of `0` and `1` without leading zeros. */
inline fun Double.toBinaryString(): String = toBits().toBinaryString()

/** Bits of this number in the IEEE 754 format, as a string of `0` and `1` without leading zeros. */
inline fun Float.toBinaryString(): String = toBits().toBinaryString()

/**
 * Parses this string as an integer, or returns `null` if it is not valid or it does not fit in a [Byte].
 */
inline fun String.toByteOrNull(): Byte? = Try { java.lang.Byte.parseByte(this) }.getOrNull()

/**
 * Parses this string as an integer, or returns the result of [defaultBlock] if it is not valid or it does not fit in a [Byte].
 */
inline fun String.toByteOrRun(defaultBlock: (String) -> Byte): Byte = toByteOrNull() ?: run(defaultBlock)

/**
 * Parses this string as an integer, or throws the exception created by [throwable] if it is not valid or it does not fit in a [Byte].
 */
inline fun String.toByteOrThrow(crossinline throwable: String.() -> Throwable): Byte = toByteOrRun { throw throwable() }

/**
 * Parses this string as an integer, or throws [throwable] if it is not valid or it does not fit in a [Byte].
 */
inline fun String.toByteOrThrow(throwable: Throwable): Byte = toByteOrThrow { throwable }

/**
 * Parses this string as an integer, or returns [default] (`0` if not given) if it is not valid or it does not fit in a [Byte].
 */
inline fun String.toByteOrDefault(default: Byte = 0): Byte = toByteOrRun { default }

/**
 * Parses this string as an integer, or returns `null` if it is not valid or it does not fit in a [Short].
 */
inline fun String.toShortOrNull(): Short? = Try { java.lang.Short.parseShort(this) }.getOrNull()

/**
 * Parses this string as an integer, or returns the result of [defaultBlock] if it is not valid or it does not fit in a [Short].
 */
inline fun String.toShortOrRun(defaultBlock: (String) -> Short): Short = toShortOrNull() ?: run(defaultBlock)

/**
 * Parses this string as an integer, or throws the exception created by [throwable] if it is not valid or it does not fit in a [Short].
 */
inline fun String.toShortOrThrow(crossinline throwable: String.() -> Throwable): Short = toShortOrRun { throw throwable() }

/**
 * Parses this string as an integer, or throws [throwable] if it is not valid or it does not fit in a [Short].
 */
inline fun String.toShortOrThrow(throwable: Throwable): Short = toShortOrThrow { throwable }

/**
 * Parses this string as an integer, or returns [default] (`0` if not given) if it is not valid or it does not fit in a [Short].
 */
inline fun String.toShortOrDefault(default: Short = 0): Short = toShortOrRun { default }

/**
 * Parses this string as an integer, or returns `null` if it is not valid or it does not fit in an [Int].
 */
inline fun String.toIntOrNull(): Int? = Try { Integer.parseInt(this) }.getOrNull()

/**
 * Parses this string as an integer, or returns the result of [defaultBlock] if it is not valid or it does not fit in an [Int].
 */
inline fun String.toIntOrRun(defaultBlock: (String) -> Int): Int = toIntOrNull() ?: run(defaultBlock)

/**
 * Parses this string as an integer, or throws the exception created by [throwable] if it is not valid or it does not fit in an [Int].
 */
inline fun String.toIntOrThrow(crossinline throwable: String.() -> Throwable): Int = toIntOrRun { throw throwable() }

/**
 * Parses this string as an integer, or throws [throwable] if it is not valid or it does not fit in an [Int].
 */
inline fun String.toIntOrThrow(throwable: Throwable): Int = toIntOrThrow { throwable }

/**
 * Parses this string as an integer, or returns [default] (`0` if not given) if it is not valid or it does not fit in an [Int].
 */
inline fun String.toIntOrDefault(default: Int = 0): Int = toIntOrRun { default }

/**
 * Parses this string as an integer, or returns `null` if it is not valid or it does not fit in a [Long].
 */
inline fun String.toLongOrNull(): Long? = Try { java.lang.Long.parseLong(this) }.getOrNull()

/**
 * Parses this string as an integer, or returns the result of [defaultBlock] if it is not valid or it does not fit in a [Long].
 */
inline fun String.toLongOrRun(defaultBlock: (String) -> Long): Long = toLongOrNull() ?: run(defaultBlock)

/**
 * Parses this string as an integer, or throws the exception created by [throwable] if it is not valid or it does not fit in a [Long].
 */
inline fun String.toLongOrThrow(crossinline throwable: String.() -> Throwable): Long = toLongOrRun { throw throwable() }

/**
 * Parses this string as an integer, or throws [throwable] if it is not valid or it does not fit in a [Long].
 */
inline fun String.toLongOrThrow(throwable: Throwable): Long = toLongOrThrow { throwable }

/**
 * Parses this string as an integer, or returns [default] (`0` if not given) if it is not valid or it does not fit in a [Long].
 */
inline fun String.toLongOrDefault(default: Long = 0): Long = toLongOrRun { default }

/**
 * Parses this string as a decimal number, or returns `null` if it is not valid.
 */
inline fun String.toFloatOrNull(): Float? = Try { java.lang.Float.parseFloat(this) }.getOrNull()

/**
 * Parses this string as a decimal number, or returns the result of [defaultBlock] if it is not valid.
 */
inline fun String.toFloatOrRun(defaultBlock: (String) -> Float): Float = toFloatOrNull() ?: run(defaultBlock)

/**
 * Parses this string as a decimal number, or throws the exception created by [throwable] if it is not valid.
 */
inline fun String.toFloatOrThrow(crossinline throwable: String.() -> Throwable): Float = toFloatOrRun { throw throwable() }

/**
 * Parses this string as a decimal number, or throws [throwable] if it is not valid.
 */
inline fun String.toFloatOrThrow(throwable: Throwable): Float = toFloatOrThrow { throwable }

/**
 * Parses this string as a decimal number, or returns [default] (`0.0` if not given) if it is not valid.
 */
inline fun String.toFloatOrDefault(default: Float = 0f): Float = toFloatOrRun { default }

/**
 * Parses this string as a decimal number, or returns `null` if it is not valid.
 */
inline fun String.toDoubleOrNull(): Double? = Try { java.lang.Double.parseDouble(this) }.getOrNull()

/**
 * Parses this string as a decimal number, or returns the result of [defaultBlock] if it is not valid.
 */
inline fun String.toDoubleOrRun(defaultBlock: (String) -> Double): Double = toDoubleOrNull() ?: run(defaultBlock)

/**
 * Parses this string as a decimal number, or throws the exception created by [throwable] if it is not valid.
 */
inline fun String.toDoubleOrThrow(crossinline throwable: String.() -> Throwable): Double = toDoubleOrRun { throw throwable() }

/**
 * Parses this string as a decimal number, or throws [throwable] if it is not valid.
 */
inline fun String.toDoubleOrThrow(throwable: Throwable): Double = toDoubleOrThrow { throwable }

/**
 * Parses this string as a decimal number, or returns [default] (`0.0` if not given) if it is not valid.
 */
inline fun String.toDoubleOrDefault(default: Double = 0.0): Double = toDoubleOrRun { default }

/** Parses this string as `true` or `false`, ignoring the case, or returns `null` if it is not valid. */
inline fun String.toBooleanOrNull(): Boolean? = if (equals("true", ignoreCase = true)) true else if (equals("false", ignoreCase = true)) false else null

/**
 * Parses this string as `true` or `false`, ignoring the case, or returns the result of [defaultBlock] if it is not valid.
 */
inline fun String.toBooleanOrRun(defaultBlock: (String) -> Boolean): Boolean = toBooleanOrNull() ?: run(defaultBlock)

/**
 * Parses this string as `true` or `false`, ignoring the case, or throws the exception created by [throwable] if it is not valid.
 */
inline fun String.toBooleanOrThrow(crossinline throwable: String.() -> Throwable): Boolean = toBooleanOrRun { throw throwable() }

/**
 * Parses this string as `true` or `false`, ignoring the case, or throws [throwable] if it is not valid.
 */
inline fun String.toBooleanOrThrow(throwable: Throwable): Boolean = toBooleanOrThrow { throwable }

/**
 * Parses this string as `true` or `false`, ignoring the case, or returns [default] (`false` if not given) if it is not valid.
 */
inline fun String.toBooleanOrDefault(default: Boolean = false): Boolean = toBooleanOrRun { default }

/**
 * Converts any value to a [Byte]: numbers are converted with their own `toByte()`,
 * other values are parsed from their `toString()` as an integer, and `null` or invalid values are `0`.
 *
 * While this package is imported, it is used instead of the `String.toByte()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toByte(): Byte {
    return when (this) {
        null -> 0
        is Number -> toByte()
        else -> toString().toByteOrDefault()
    }
}

/**
 * Converts any value to a [Short]: numbers are converted with their own `toShort()`,
 * other values are parsed from their `toString()` as an integer, and `null` or invalid values are `0`.
 *
 * While this package is imported, it is used instead of the `String.toShort()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toShort(): Short {
    return when (this) {
        null -> 0
        is Number -> toShort()
        else -> toString().toShortOrDefault()
    }
}

/**
 * Converts any value to an [Int]: numbers are converted with their own `toInt()`,
 * other values are parsed from their `toString()` as a decimal number truncated to an integer, so `"3.7"` is `3`,
 * and `null` or invalid values are `0`.
 *
 * While this package is imported, it is used instead of the `String.toInt()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toInt(): Int {
    return when (this) {
        null -> 0
        is Number -> toInt()
        else -> toString().toDoubleOrDefault().toInt()
    }
}

/**
 * Converts any value to a [Long]: numbers are converted with their own `toLong()`,
 * other values are parsed from their `toString()` as an integer, and `null` or invalid values are `0`.
 *
 * While this package is imported, it is used instead of the `String.toLong()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toLong(): Long {
    return when (this) {
        null -> 0L
        is Number -> toLong()
        else -> toString().toLongOrDefault()
    }
}

/**
 * Converts any value to a [Float]: numbers are converted with their own `toFloat()`,
 * other values are parsed from their `toString()` as a decimal number, and `null` or invalid values are `0.0`.
 *
 * While this package is imported, it is used instead of the `String.toFloat()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toFloat(): Float {
    return when (this) {
        null -> 0f
        is Number -> toFloat()
        else -> toString().toFloatOrDefault()
    }
}

/**
 * Converts any value to a [Double]: numbers are converted with their own `toDouble()`,
 * other values are parsed from their `toString()` as a decimal number, and `null` or invalid values are `0.0`.
 *
 * While this package is imported, it is used instead of the `String.toDouble()` of the standard library, which throws an exception for invalid strings.
 */
inline fun Any?.toDouble(): Double {
    return when (this) {
        null -> 0.0
        is Number -> toDouble()
        else -> toString().toDoubleOrDefault()
    }
}

/**
 * Converts any value to a [Boolean]: numbers are `false` if they are zero and `true` otherwise,
 * other values are parsed from their `toString()` as `true` or `false` ignoring the case,
 * and `null` or invalid values are `false`.
 *
 * While this package is imported, it is used instead of the `String.toBoolean()` of the standard library.
 */
inline fun Any?.toBoolean(): Boolean {
    return when (this) {
        null -> false
        is Boolean -> this
        is Double -> toBoolean()
        is Float -> toBoolean()
        is Number -> toLong().toBoolean()
        else -> toString().toBooleanOrDefault()
    }
}
