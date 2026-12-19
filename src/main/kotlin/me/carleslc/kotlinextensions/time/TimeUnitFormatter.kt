package me.carleslc.kotlinextensions.time

import java.util.concurrent.TimeUnit

/**
 * Names of the time units, used by [humanize] to show durations.
 *
 * Use [SHORT] or [LONG], or extend this class to use other names, like in another language.
 *
 * @property day name of one day.
 * @property days name of several days.
 * @property hour name of one hour.
 * @property hours name of several hours.
 * @property minute name of one minute.
 * @property minutes name of several minutes.
 * @property second name of one second.
 * @property seconds name of several seconds.
 * @property millisecond name of one millisecond.
 * @property milliseconds name of several milliseconds.
 * @property microsecond name of one microsecond.
 * @property microseconds name of several microseconds.
 * @property nanosecond name of one nanosecond.
 * @property nanoseconds name of several nanoseconds.
 * @property separator text between each value and the name of its unit, a space by default.
 */
open class TimeUnitFormatter protected constructor(val day: String,
                                                   val days: String = day,
                                                   val hour: String,
                                                   val hours: String = hour,
                                                   val minute: String,
                                                   val minutes: String = minute,
                                                   val second: String,
                                                   val seconds: String = second,
                                                   val millisecond: String,
                                                   val milliseconds: String = millisecond,
                                                   val microsecond: String,
                                                   val microseconds: String = microsecond,
                                                   val nanosecond: String,
                                                   val nanoseconds: String = nanosecond,
                                                   val separator: String = " ") {

    /**
     * Formatters available by default.
     */
    companion object Defaults {
        /** Short names next to their values, like `1h 2m 5s`. */
        val SHORT by lazy { TimeUnitFormatter(day = "d", hour = "h", minute = "m", second = "s", millisecond = "ms", microsecond = "us", nanosecond = "ns", separator = "") }
        /** Long names in English, like `1 hour 2 minutes 5 seconds`. */
        val LONG by lazy { TimeUnitFormatter("day", "days", "hour", "hours", "minute", "minutes", "second", "seconds", "millisecond", "milliseconds", "microsecond", "microseconds", "nanosecond", "nanoseconds") }
    }

    /**
     * Formats a [value] of a time [unit], followed by a space, like `"2 minutes "` or `"2m "` with [SHORT].
     */
    open fun format(value: Long, unit: TimeUnit) = "$value$separator${get(value, unit)} "

    /**
     * Formats the [value] of the last time [unit] that is shown, which may be rounded.
     * By default the same as [format].
     */
    open fun formatLast(value: Number, unit: TimeUnit) = format(value.toLong(), unit)

    /**
     * Name of the time [unit], singular if [value] is `1` or `-1` and plural otherwise.
     */
    protected fun get(value: Long, unit: TimeUnit): String {
        val isPlural = Math.abs(value) != 1L

        fun get(singular: String, plural: String) = if (isPlural) plural else singular

        return when (unit) {
            TimeUnit.DAYS -> get(day, days)
            TimeUnit.HOURS -> get(hour, hours)
            TimeUnit.MINUTES -> get(minute, minutes)
            TimeUnit.SECONDS -> get(second, seconds)
            TimeUnit.MILLISECONDS -> get(millisecond, milliseconds)
            TimeUnit.MICROSECONDS -> get(microsecond, microseconds)
            TimeUnit.NANOSECONDS -> get(nanosecond, nanoseconds)
        }
    }

}
