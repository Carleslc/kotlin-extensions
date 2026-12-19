@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.bytes

/**
 * Memory in use by the JVM, as a percentage of the maximum memory that it can use.
 *
 * ```kotlin
 * val (percent, usage) = getMemoryUsage() // For example 2 to "120 / 4096 MB in use (2%)"
 * ```
 *
 * @param transform creates the text from the total, free, maximum and used memory in megabytes,
 * and the percentage of the maximum memory in use.
 * @return the percentage of the maximum memory in use, and the text created by [transform].
 */
fun getMemoryUsage(transform: (Long, Long, Long, Long, Int) -> String = { _, _, max, usage, percent -> "$usage / $max MB in use ($percent%)" }): Pair<Int, String> {
    val total = Runtime.getRuntime().totalMemory().bytes.toMegaBytes
    val free = Runtime.getRuntime().freeMemory().bytes.toMegaBytes
    val max = Runtime.getRuntime().maxMemory().bytes.toMegaBytes
    val usage = total - free
    val percent = ((usage.toDouble()/max) * 100).toInt()
    return percent to transform(total, free, max, usage, percent)
}

/** Memory size of this number of bits. */
val Long.bits: BitValue get() = BitValue(this)

/** Memory size of this number of bits. The same as [bits]. */
inline val Long.bit: BitValue get() = bits

/** Memory size of this number of bits. */
inline val Int.bits: BitValue get() = toLong().bits

/** Memory size of this number of bits. The same as [bits]. */
inline val Int.bit: BitValue get() = bits

/** Memory size of this number of bytes (of 8 bits each). */
inline val Long.bytes: BitValue get() = times(8).bits

/** Memory size of this number of bytes. The same as [bytes]. */
inline val Long.byte: BitValue get() = bytes

/** Memory size of this number of bytes. The same as [bytes]. */
inline val Long.B: BitValue get() = bytes

/** Memory size of this number of bytes (of 8 bits each). */
inline val Int.bytes: BitValue get() = toLong().bytes

/** Memory size of this number of bytes. The same as [bytes]. */
inline val Int.byte: BitValue get() = bytes

/** Memory size of this number of bytes. The same as [bytes]. */
inline val Int.B: BitValue get() = bytes

/** Memory size of this number of kibibytes (of 1024 bytes each). */
inline val Long.kibibytes: BitValue get() = times(1024).bytes

/** Memory size of this number of kibibytes. The same as [kibibytes]. */
inline val Long.kibibyte: BitValue get() = kibibytes

/** Memory size of this number of kibibytes. The same as [kibibytes]. */
inline val Long.KiB: BitValue get() = kibibytes

/** Memory size of this number of kibibytes (of 1024 bytes each). */
inline val Int.kibibytes: BitValue get() = toLong().kibibytes

/** Memory size of this number of kibibytes. The same as [kibibytes]. */
inline val Int.kibibyte: BitValue get() = kibibytes

/** Memory size of this number of kibibytes. The same as [kibibytes]. */
inline val Int.KiB: BitValue get() = kibibytes

/** Memory size of this number of kilobytes (of 1000 bytes each). */
inline val Long.kilobytes: BitValue get() = times(1000).bytes

/** Memory size of this number of kilobytes. The same as [kilobytes]. */
inline val Long.kilobyte: BitValue get() = kilobytes

/** Memory size of this number of kilobytes. The same as [kilobytes]. */
inline val Long.KB: BitValue get() = kilobytes

/** Memory size of this number of kilobytes (of 1000 bytes each). */
inline val Int.kilobytes: BitValue get() = toLong().kilobytes

/** Memory size of this number of kilobytes. The same as [kilobytes]. */
inline val Int.kilobyte: BitValue get() = kilobytes

/** Memory size of this number of kilobytes. The same as [kilobytes]. */
inline val Int.KB: BitValue get() = kilobytes

/** Memory size of this number of mebibytes (of 1024 kibibytes each). */
inline val Long.mebibytes: BitValue get() = times(1024).kibibytes

/** Memory size of this number of mebibytes. The same as [mebibytes]. */
inline val Long.mebibyte: BitValue get() = mebibytes

/** Memory size of this number of mebibytes. The same as [mebibytes]. */
inline val Long.MiB: BitValue get() = mebibytes

/** Memory size of this number of mebibytes (of 1024 kibibytes each). */
inline val Int.mebibytes: BitValue get() = toLong().mebibytes

/** Memory size of this number of mebibytes. The same as [mebibytes]. */
inline val Int.mebibyte: BitValue get() = mebibytes

/** Memory size of this number of mebibytes. The same as [mebibytes]. */
inline val Int.MiB: BitValue get() = mebibytes

/** Memory size of this number of megabytes (of 1000 kilobytes each). */
inline val Long.megabytes: BitValue get() = times(1000).kilobytes

/** Memory size of this number of megabytes. The same as [megabytes]. */
inline val Long.megabyte: BitValue get() = megabytes

/** Memory size of this number of megabytes. The same as [megabytes]. */
inline val Long.MB: BitValue get() = megabytes

/** Memory size of this number of megabytes (of 1000 kilobytes each). */
inline val Int.megabytes: BitValue get() = toLong().megabytes

/** Memory size of this number of megabytes. The same as [megabytes]. */
inline val Int.megabyte: BitValue get() = megabytes

/** Memory size of this number of megabytes. The same as [megabytes]. */
inline val Int.MB: BitValue get() = megabytes

/** Memory size of this number of gibibytes (of 1024 mebibytes each). */
inline val Long.gibibytes: BitValue get() = times(1024).mebibytes

/** Memory size of this number of gibibytes. The same as [gibibytes]. */
inline val Long.gibibyte: BitValue get() = gibibytes

/** Memory size of this number of gibibytes. The same as [gibibytes]. */
inline val Long.GiB: BitValue get() = gibibytes

/** Memory size of this number of gibibytes (of 1024 mebibytes each). */
inline val Int.gibibytes: BitValue get() = toLong().gibibytes

/** Memory size of this number of gibibytes. The same as [gibibytes]. */
inline val Int.gibibyte: BitValue get() = gibibytes

/** Memory size of this number of gibibytes. The same as [gibibytes]. */
inline val Int.GiB: BitValue get() = gibibytes

/** Memory size of this number of gigabytes (of 1000 megabytes each). */
inline val Long.gigabytes: BitValue get() = times(1000).megabytes

/** Memory size of this number of gigabytes. The same as [gigabytes]. */
inline val Long.gigabyte: BitValue get() = gigabytes

/** Memory size of this number of gigabytes. The same as [gigabytes]. */
inline val Long.GB: BitValue get() = gigabytes

/** Memory size of this number of gigabytes (of 1000 megabytes each). */
inline val Int.gigabytes: BitValue get() = toLong().gigabytes

/** Memory size of this number of gigabytes. The same as [gigabytes]. */
inline val Int.gigabyte: BitValue get() = gigabytes

/** Memory size of this number of gigabytes. The same as [gigabytes]. */
inline val Int.GB: BitValue get() = gigabytes

/** Memory size of this number of tebibytes (of 1024 gibibytes each). */
inline val Long.tebibytes: BitValue get() = times(1024).gibibytes

/** Memory size of this number of tebibytes. The same as [tebibytes]. */
inline val Long.tebibyte: BitValue get() = tebibytes

/** Memory size of this number of tebibytes. The same as [tebibytes]. */
inline val Long.TiB: BitValue get() = tebibytes

/** Memory size of this number of tebibytes (of 1024 gibibytes each). */
inline val Int.tebibytes: BitValue get() = toLong().tebibytes

/** Memory size of this number of tebibytes. The same as [tebibytes]. */
inline val Int.tebibyte: BitValue get() = tebibytes

/** Memory size of this number of tebibytes. The same as [tebibytes]. */
inline val Int.TiB: BitValue get() = tebibytes

/** Memory size of this number of terabytes (of 1000 gigabytes each). */
inline val Long.terabytes: BitValue get() = times(1000).gigabytes

/** Memory size of this number of terabytes. The same as [terabytes]. */
inline val Long.terabyte: BitValue get() = terabytes

/** Memory size of this number of terabytes. The same as [terabytes]. */
inline val Long.TB: BitValue get() = terabytes

/** Memory size of this number of terabytes (of 1000 gigabytes each). */
inline val Int.terabytes: BitValue get() = toLong().terabytes

/** Memory size of this number of terabytes. The same as [terabytes]. */
inline val Int.terabyte: BitValue get() = terabytes

/** Memory size of this number of terabytes. The same as [terabytes]. */
inline val Int.TB: BitValue get() = terabytes

/** Memory size of this number of pebibytes (of 1024 tebibytes each). */
inline val Long.pebibytes: BitValue get() = times(1024).tebibytes

/** Memory size of this number of pebibytes. The same as [pebibytes]. */
inline val Long.pebibyte: BitValue get() = pebibytes

/** Memory size of this number of pebibytes. The same as [pebibytes]. */
inline val Long.PiB: BitValue get() = pebibytes

/** Memory size of this number of pebibytes (of 1024 tebibytes each). */
inline val Int.pebibytes: BitValue get() = toLong().pebibytes

/** Memory size of this number of pebibytes. The same as [pebibytes]. */
inline val Int.pebibyte: BitValue get() = pebibytes

/** Memory size of this number of pebibytes. The same as [pebibytes]. */
inline val Int.PiB: BitValue get() = pebibytes

/** Memory size of this number of petabytes (of 1000 terabytes each). */
inline val Long.petabytes: BitValue get() = times(1000).terabytes

/** Memory size of this number of petabytes. The same as [petabytes]. */
inline val Long.petabyte: BitValue get() = petabytes

/** Memory size of this number of petabytes. The same as [petabytes]. */
inline val Long.PB: BitValue get() = petabytes

/** Memory size of this number of petabytes (of 1000 terabytes each). */
inline val Int.petabytes: BitValue get() = toLong().petabytes

/** Memory size of this number of petabytes. The same as [petabytes]. */
inline val Int.petabyte: BitValue get() = petabytes

/** Memory size of this number of petabytes. The same as [petabytes]. */
inline val Int.PB: BitValue get() = petabytes

/**
 * A memory size, created with extensions like `8.MB` or `1.GiB`.
 *
 * Conversions to bigger units are truncated, so `1023.B.KiB` is `0`.
 *
 * ```kotlin
 * 1.KiB.toBytes         // 1024
 * (1.GiB + 512.MiB).MiB // 1536
 * 1.MiB / 1.KiB         // 1024
 * ```
 *
 * @property toBits this memory size in bits.
 */
data class BitValue internal constructor(val toBits: Long) {
    /** This memory size in bytes, truncated. */
    val toBytes = toBits / 8

    /** This memory size in bytes, truncated. The same as [toBytes]. */
    val B = toBytes

    /** This memory size in kibibytes, truncated. */
    val toKibibytes = toBytes / 1024

    /** This memory size in kilobytes, truncated. */
    val toKiloBytes = toBytes / 1000

    /** This memory size in kibibytes, truncated. The same as [toKibibytes]. */
    val KiB = toKibibytes

    /** This memory size in kilobytes, truncated. The same as [toKiloBytes]. */
    val KB = toKiloBytes

    /** This memory size in mebibytes, truncated. */
    val toMebibytes = toKibibytes / 1024

    /** This memory size in megabytes, truncated. */
    val toMegaBytes = toKiloBytes / 1000

    /** This memory size in mebibytes, truncated. The same as [toMebibytes]. */
    val MiB = toMebibytes

    /** This memory size in megabytes, truncated. The same as [toMegaBytes]. */
    val MB = toMegaBytes

    /** This memory size in gibibytes, truncated. */
    val toGibibytes = toMebibytes / 1024

    /** This memory size in gigabytes, truncated. */
    val toGigabytes = toMegaBytes / 1000

    /** This memory size in gibibytes, truncated. The same as [toGibibytes]. */
    val GiB = toGibibytes

    /** This memory size in gigabytes, truncated. The same as [toGigabytes]. */
    val GB = toGigabytes

    /** This memory size in tebibytes, truncated. */
    val toTebibytes = toGibibytes / 1024

    /** This memory size in terabytes, truncated. */
    val toTerabytes = toGigabytes / 1000

    /** This memory size in tebibytes, truncated. The same as [toTebibytes]. */
    val TiB = toTebibytes

    /** This memory size in terabytes, truncated. The same as [toTerabytes]. */
    val TB = toTerabytes

    /** This memory size in pebibytes, truncated. */
    val toPebibytes = toTebibytes / 1024

    /** This memory size in petabytes, truncated. */
    val toPetabytes = toTerabytes / 1000

    /** This memory size in pebibytes, truncated. The same as [toPebibytes]. */
    val PiB = toPebibytes

    /** This memory size in petabytes, truncated. The same as [toPetabytes]. */
    val PB = toPetabytes
    
    /** Sum of this memory size and [other]. */
    operator fun plus(other: BitValue) = BitValue(toBits + other.toBits)

    /** Difference of this memory size and [other]. */
    operator fun minus(other: BitValue) = BitValue(toBits - other.toBits)

    /** This memory size multiplied by [mult]. */
    operator fun times(mult: Long) = BitValue(mult*toBits)

    /** This memory size divided by [div], truncated to bits. */
    operator fun div(div: Long) = BitValue(toBits/div)

    /** How many times [div] fits in this memory size, truncated. */
    operator fun div(div: BitValue) = toBits/div.toBits
    
}
