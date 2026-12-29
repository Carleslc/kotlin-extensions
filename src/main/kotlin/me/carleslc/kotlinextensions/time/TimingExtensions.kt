@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.time

import me.carleslc.kotlinextensions.number.roundDiv
import me.carleslc.kotlinextensions.standard.with
import java.io.PrintStream
import java.math.MathContext
import java.time.Duration
import java.util.concurrent.TimeUnit
import kotlin.system.measureNanoTime

private val NANO_MICRO by lazy { 1000L }
private val NANO_MILLI by lazy { 1000 * NANO_MICRO }
private val NANO_SECOND by lazy { 1000 * NANO_MILLI }
private val NANO_MINUTE by lazy { 60 * NANO_SECOND }
private val NANO_HOUR by lazy { 60 * NANO_MINUTE }
private val NANO_DAY by lazy { 24 * NANO_HOUR }

/**
 * Current time in milliseconds since the Unix epoch, like [System.currentTimeMillis].
 */
inline fun millis() = System.currentTimeMillis()

/**
 * Current value of the most precise timer of the JVM, in nanoseconds, like [System.nanoTime].
 *
 * It is only useful to measure elapsed time, because it is not related to the clock time.
 */
inline fun nanos() = System.nanoTime()

/**
 * Durations between two moments.
 */
object Durations {

    /**
     * Duration from [start] to [end], both measured in the same [unit].
     *
     * ```kotlin
     * Durations.between(1, 3, TimeUnit.SECONDS) // Duration.ofSeconds(2)
     * ```
     */
    fun between(start: Long, end: Long, unit: TimeUnit): Duration = when (unit) {
        TimeUnit.NANOSECONDS -> betweenNanos(start, end)
        TimeUnit.MICROSECONDS -> end.microseconds.minus(start.microseconds)
        TimeUnit.MILLISECONDS -> betweenMillis(start, end)
        else -> Duration.ofSeconds(Math.multiplyExact(Math.subtractExact(end, start), unit.toSeconds(1)))
    }

    /**
     * Duration from [start] to [end], both in nanoseconds.
     */
    fun betweenNanos(start: Long, end: Long): Duration = Duration.ofNanos(end).minusNanos(start)

    /**
     * Duration from [start] to [end], both in milliseconds.
     */
    fun betweenMillis(start: Long, end: Long): Duration = Duration.ofMillis(end).minusMillis(start)

    /**
     * Duration from [ago], a time since the Unix epoch measured in [unit], to the current [millis()][millis],
     * so the precision is of milliseconds even if [unit] is [TimeUnit.NANOSECONDS].
     *
     * For nanosecond precision use [betweenNanos] with a proper start point in nanoseconds, or [fromSystemNanos] if you are measuring from [nanos].
     */
    fun from(ago: Long, unit: TimeUnit) = Duration.ofMillis(millis() - unit.toMillis(ago))

    /**
     * Duration from [ago], a time in milliseconds since the Unix epoch like [millis], to the current [millis()][millis].
     */
    fun fromMillis(ago: Long) = Duration.ofMillis(millis() - ago)

    /**
     * Duration from [nanos] to the current [nanos()][me.carleslc.kotlinextensions.time.nanos].
     *
     * Use this method only if [nanos] was taken from [nanos()][me.carleslc.kotlinextensions.time.nanos], otherwise the resulting duration will be unexpected.
     */
    fun fromSystemNanos(nanos: Long): Duration = betweenNanos(nanos, nanos())

}

/**
 * Runs the [block] and returns how long it took.
 *
 * ```kotlin
 * val elapsed = measure { work() }
 * ```
 */
inline fun measure(block: () -> Unit): Duration = measureNanoTime(block).nanoseconds

/**
 * Runs the [block] and returns how long it took and its result.
 *
 * ```kotlin
 * val (elapsed, result) = measureAndReturn { compute() }
 * ```
 */
inline fun <T> measureAndReturn(block: () -> T): Pair<Duration, T> {
    val start = System.nanoTime()
    val ret = block()
    val duration = (System.nanoTime() - start).nanoseconds
    return duration to ret
}

/**
 * Runs the [block], prints how long it took in a human-readable way and returns its result.
 *
 * ```kotlin
 * val result = measureAndPrint { compute() } // Prints a line like "1 second 250 milliseconds"
 * ```
 *
 * See [humanize] for the parameters that format the duration.
 *
 * @param outputStream where to print the duration.
 */
inline fun <T> measureAndPrint(limit: TimeUnit = TimeUnit.NANOSECONDS,
                               formatter: TimeUnitFormatter = TimeUnitFormatter.LONG,
                               roundingLast: MathContext = MathContext(1),
                               noinline transformation: ((String) -> String)? = null,
                               outputStream: PrintStream = System.out,
                               block: () -> T): T {
    measureAndReturn(block).let {
        it.first.humanize(limit, formatter, roundingLast, transformation).run(outputStream::println)
        return it.second
    }
}

/**
 * Human-readable text of this duration, from days to the [limit] unit, skipping the units that are zero.
 * The sign of the duration is ignored.
 *
 * ```kotlin
 * Duration.ofSeconds(3725).humanize()                                    // "1 hour 2 minutes 5 seconds"
 * Duration.ofSeconds(3725).humanize(formatter = TimeUnitFormatter.SHORT) // "1h 2m 5s"
 * Duration.ofMillis(1500).humanize(limit = TimeUnit.SECONDS)             // "2 seconds"
 * ```
 *
 * @param limit smallest unit to show. What is left of smaller units is rounded into this unit.
 * @param formatter names of the units.
 * @param roundingLast precision to round the last unit when [limit] is not [TimeUnit.NANOSECONDS].
 * By default 1 significant digit, so 1.5 seconds are 2 seconds and 25 seconds are 30 seconds.
 * @param transformation optional transformation of the resulting text.
 */
fun Duration.humanize(limit: TimeUnit = TimeUnit.NANOSECONDS, formatter: TimeUnitFormatter = TimeUnitFormatter.LONG, roundingLast: MathContext = MathContext(1), transformation: ((String) -> String)? = null): String {
    val builder = StringBuilder()
    var nanos = abs().toNanos()
    var finished = false

    fun intermediateAppend(threshold: Long, unit: TimeUnit) {
        if (nanos >= threshold) {
            val value = if (threshold > 0.0) nanos / threshold else nanos
            builder.append(formatter.format(value, unit))
            nanos %= threshold
        }
    }

    fun lastAppend(threshold: Long, unit: TimeUnit) {
        if ((nanos > 0 && nanos >= threshold) || builder.isEmpty()) {
            val value = if (threshold > 0.0) nanos.roundDiv(threshold, roundingLast).toLong() else nanos
            builder.append(formatter.formatLast(value, unit))
        }
        finished = true
    }

    fun append(step: TimeUnit, threshold: Long) {
        if (!finished) {
            when (step) {
                limit -> lastAppend(threshold, step)
                else -> intermediateAppend(threshold, step)
            }
        }
    }

    append(TimeUnit.DAYS, NANO_DAY)
    append(TimeUnit.HOURS, NANO_HOUR)
    append(TimeUnit.MINUTES, NANO_MINUTE)
    append(TimeUnit.SECONDS, NANO_SECOND)
    append(TimeUnit.MILLISECONDS, NANO_MILLI)
    append(TimeUnit.MICROSECONDS, NANO_MICRO)
    append(TimeUnit.NANOSECONDS, 0L)

    return builder.toString().trim().with(transformation)
}
