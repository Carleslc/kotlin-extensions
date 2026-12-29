@file:Suppress("NOTHING_TO_INLINE", "UNUSED_PARAMETER")

package me.carleslc.kotlinextensions.time

import java.text.SimpleDateFormat
import java.time.*
import java.time.temporal.ChronoUnit
import java.util.Date

/** Marker for dates in the past, like `5 minutes ago`. */
object ago

/** Marker for dates in the future, like `2 days fromNow`. */
object fromNow

/** Marker for dates in the future, like `2 days since`. The same as [fromNow]. */
val since = fromNow

/** Marker for dates in the future, like `2 days later`. The same as [fromNow]. */
val later = fromNow

private val agoRef = ago
private val fromNowRef = fromNow

/**
 * A [Period] of days, months and years with a [Duration] of time, created with [Dates.of].
 *
 * @property period the date part.
 * @property duration the time part.
 */
data class PeriodDuration internal constructor(val period: Period, val duration: Duration)

/**
 * Date [period][PeriodDuration.period] ago from today, at the time of the day of [duration][PeriodDuration.duration] ago from now.
 * A duration that crosses midnight does not change the date.
 */
val PeriodDuration.ago: LocalDateTime get() = Dates.of(period, duration, agoRef)

/**
 * Date [period][PeriodDuration.period] from today, at the time of the day of [duration][PeriodDuration.duration] from now.
 * A duration that crosses midnight does not change the date.
 */
val PeriodDuration.fromNow: LocalDateTime get() = Dates.of(period, duration, fromNowRef)

/** The same as [fromNow]. */
val PeriodDuration.since: LocalDateTime get() = Dates.of(period, duration, fromNowRef)

/** The same as [fromNow]. */
val PeriodDuration.later: LocalDateTime get() = Dates.of(period, duration, fromNowRef)

/** Creates dates and periods with durations. */
object Dates {

    /** Date and time of the given [date] at the given [time]. */
    fun of(date: LocalDate, time: LocalTime): LocalDateTime = LocalDateTime.of(date, time)

    /** A [PeriodDuration] with the [date] part and the [time] part. */
    fun of(date: Period, time: Duration): PeriodDuration = PeriodDuration(date, time)

    /** A [PeriodDuration] with the years, months and days of the [date] as its period, and the [time] part. */
    fun of(date: LocalDate, time: Duration): PeriodDuration = of(date.period, time)

    /** A [PeriodDuration] with the [date] part, and the time since midnight of [time] as its duration. */
    fun of(date: Period, time: LocalTime): PeriodDuration = of(date, time.duration)

    /** Date [date] from today, at the time of the day of [time] from now. See [PeriodDuration.fromNow]. */
    fun of(date: Period, time: Duration, fromNow: fromNow): LocalDateTime = of(date.fromNow.toLocalDate(), time.fromNow.toLocalTime())

    /** Date [date] ago from today, at the time of the day of [time] ago from now. See [PeriodDuration.ago]. */
    fun of(date: Period, time: Duration, ago: ago): LocalDateTime = of(date.ago.toLocalDate(), time.ago.toLocalTime())

}

/** Current date and time, like [LocalDateTime.now]. */
inline fun now() = LocalDateTime.now()

/** Current time, like [LocalTime.now]. */
inline fun time() = LocalTime.now()

/** Current time plus 1 minute. */
inline fun nextMinute() = time() + 1.minute

/** Current time plus 1 hour. */
inline fun nextHour() = time() + 1.hour

/** Current time minus 1 minute. */
inline fun lastMinute() = time() - 1.minute

/** Current time minus 1 hour. */
inline fun lastHour() = time() - 1.hour

/** Current date, like [LocalDate.now]. */
inline fun date() = LocalDate.now()

/** Current date, like [LocalDate.now]. */
inline fun today() = date()

/** Date of tomorrow. */
inline fun tomorrow() = today() + 1.day

/** Date of today plus 1 week. */
inline fun nextWeek() = today() + 1.week

/** Date of today plus 1 month. */
inline fun nextMonth() = today() + 1.month

/** Date of today plus 1 year. */
inline fun nextYear() = today() + 1.year

/** Date of yesterday. */
inline fun yesterday() = today() - 1.day

/** Date of today minus 1 week. */
inline fun lastWeek() = today() - 1.week

/** Date of today minus 1 month. */
inline fun lastMonth() = today() - 1.month

/** Date of today minus 1 year. */
inline fun lastYear() = today() - 1.year

/**
 * Splits this date and time in its date and its time.
 *
 * ```kotlin
 * val (date, time) = LocalDateTime.of(2024, 1, 6, 12, 0).destructured() // 2024-01-06 and 12:00
 * ```
 */
inline fun LocalDateTime.destructured(): Pair<LocalDate, LocalTime> = toLocalDate() to toLocalTime()

/** Converts this date and time to a [Date], as a time in the [zoneId], by default the system time zone. */
inline fun LocalDateTime.toDate(zoneId: ZoneId = ZoneId.systemDefault()): Date = Date.from(atZone(zoneId).toInstant())

/**
 * Converts this [Date] to the date and time that it is in the [zoneId], by default the system time zone.
 */
inline fun Date.toLocalDateTime(zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime = LocalDateTime.ofInstant(toInstant(), zoneId)

/**
 * Parses this string as a date and time with a [formatter].
 *
 * ```kotlin
 * "2024-03-15 12:30".parseDate(SimpleDateFormat("yyyy-MM-dd HH:mm")) // 2024-03-15T12:30
 * ```
 *
 * @param formatter format of the date, by default the short format of the default locale.
 * @param zoneId time zone of the parsed date, by default the system time zone.
 * @throws java.text.ParseException if this string does not start with a date in that format.
 */
inline fun String.parseDate(formatter: SimpleDateFormat = SimpleDateFormat(), zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime = formatter.parse(this).toLocalDateTime(zoneId)

/**
 * Formats this date and time with a [formatter].
 *
 * ```kotlin
 * LocalDateTime.of(2024, 3, 15, 12, 30).format(SimpleDateFormat("dd/MM/yyyy")) // "15/03/2024"
 * ```
 *
 * @param formatter format of the date, by default the short format of the default locale.
 * @param zoneId time zone of this date and time, by default the system time zone.
 */
inline fun LocalDateTime.format(formatter: SimpleDateFormat = SimpleDateFormat(), zoneId: ZoneId = ZoneId.systemDefault()): String = formatter.format(toDate(zoneId))

/** Returns `true` if this date is a Monday. */
inline fun LocalDateTime.isMonday() = dayOfWeek == DayOfWeek.MONDAY

/** Returns `true` if this date is a Tuesday. */
inline fun LocalDateTime.isTuesday() = dayOfWeek == DayOfWeek.TUESDAY

/** Returns `true` if this date is a Wednesday. */
inline fun LocalDateTime.isWednesday() = dayOfWeek == DayOfWeek.WEDNESDAY

/** Returns `true` if this date is a Thursday. */
inline fun LocalDateTime.isThursday() = dayOfWeek == DayOfWeek.THURSDAY

/** Returns `true` if this date is a Friday. */
inline fun LocalDateTime.isFriday() = dayOfWeek == DayOfWeek.FRIDAY

/** Returns `true` if this date is a Saturday. */
inline fun LocalDateTime.isSaturday() = dayOfWeek == DayOfWeek.SATURDAY

/** Returns `true` if this date is a Sunday. */
inline fun LocalDateTime.isSunday() = dayOfWeek == DayOfWeek.SUNDAY

/** Returns `true` if this date is a Saturday or a Sunday. */
inline fun LocalDateTime.isWeekend() = isSaturday() or isSunday()

/** Returns `true` if this date is from Monday to Friday. */
inline fun LocalDateTime.isWeekday() = !isWeekend()

/** This date at the time of the day of [time]. */
inline fun LocalDate.atTime(time: LocalDateTime): LocalDateTime = atTime(time.toLocalTime())

/**
 * This date at the time of the given [duration] since midnight.
 *
 * ```kotlin
 * LocalDate.of(2024, 1, 6).atTime(13.hours) // 2024-01-06T13:00
 * ```
 *
 * @throws java.time.DateTimeException if the duration is negative or not less than a day.
 */
inline fun LocalDate.atTime(duration: Duration): LocalDateTime = atTime(LocalTime.ofNanoOfDay(duration.toNanos()))

/** This time at the date of [date]. */
inline fun LocalTime.atDate(date: LocalDateTime): LocalDateTime = atDate(date.toLocalDate())

/** Period of the year, month and day of this date, like `Period.of(2024, 3, 15)` for 2024-03-15. */
inline val LocalDate.period: Period get() = Period.of(year, monthValue, dayOfMonth)

/**
 * Time since midnight of this time.
 *
 * ```kotlin
 * LocalTime.of(1, 30).duration // Duration.ofMinutes(90)
 * ```
 */
inline val LocalTime.duration: Duration get() = toNanoOfDay().nanoseconds

/** This date at the current time. */
inline val LocalDate.fromNow: LocalDateTime get() = atTime(now())

/** This date at the current time. The same as [fromNow]. */
inline val LocalDate.since: LocalDateTime get() = fromNow

/** This date at the current time. The same as [fromNow]. */
inline val LocalDate.later: LocalDateTime get() = fromNow

/** This time today. */
inline val LocalTime.fromNow: LocalDateTime get() = atDate(now())

/** This time today. The same as [fromNow]. */
inline val LocalTime.since: LocalDateTime get() = fromNow

/** This time today. The same as [fromNow]. */
inline val LocalTime.later: LocalDateTime get() = fromNow

/**
 * Adds this period to a [dateTime].
 *
 * ```kotlin
 * 1.month + LocalDateTime.of(2024, 1, 31, 10, 0) // 2024-02-29T10:00
 * ```
 */
inline operator fun Period.plus(dateTime: LocalDateTime): LocalDateTime = dateTime + this

/** Adds this duration to a [dateTime]. */
inline operator fun Duration.plus(dateTime: LocalDateTime): LocalDateTime = dateTime + this

/**
 * Date and time of this duration ago from now.
 *
 * ```kotlin
 * 5.minutes.ago // now() - 5 minutes
 * ```
 */
inline val Duration.ago: LocalDateTime get() = now() - this

/**
 * Date and time of this duration from now.
 *
 * ```kotlin
 * 5.minutes.fromNow // now() + 5 minutes
 * ```
 */
inline val Duration.fromNow: LocalDateTime get() = now() + this

/** Date and time of this duration from now. The same as [fromNow]. */
inline val Duration.since: LocalDateTime get() = fromNow

/** Date and time of this duration from now. The same as [fromNow]. */
inline val Duration.later: LocalDateTime get() = fromNow

/**
 * Date and time of this period ago from now.
 *
 * ```kotlin
 * 1.year.ago // now() - 1 year
 * ```
 */
inline val Period.ago: LocalDateTime get() = now() - this

/**
 * Date and time of this period from now.
 *
 * ```kotlin
 * 2.days.fromNow // now() + 2 days
 * ```
 */
inline val Period.fromNow: LocalDateTime get() = now() + this

/** Date and time of this period from now. The same as [fromNow]. */
inline val Period.since: LocalDateTime get() = fromNow

/** Date and time of this period from now. The same as [fromNow]. */
inline val Period.later: LocalDateTime get() = fromNow

/** Duration of this number of nanoseconds. */
inline val Long.nanoseconds: Duration get() = run(Duration::ofNanos)

/** Duration of this number of nanoseconds. The same as [nanoseconds]. */
inline val Long.nanosecond: Duration get() = nanoseconds

/** Duration of this number of microseconds. */
inline val Long.microseconds: Duration get() = Duration.of(this, ChronoUnit.MICROS)

/** Duration of this number of microseconds. The same as [microseconds]. */
inline val Long.microsecond: Duration get() = microseconds

/** Duration of this number of milliseconds. */
inline val Long.milliseconds: Duration get() = run(Duration::ofMillis)

/** Duration of this number of milliseconds. The same as [milliseconds]. */
inline val Long.millisecond: Duration get() = milliseconds

/** Duration of this number of seconds. */
inline val Long.seconds: Duration get() = run(Duration::ofSeconds)

/** Duration of this number of seconds. The same as [seconds]. */
inline val Long.second: Duration get() = seconds

/** Duration of this number of minutes. */
inline val Long.minutes: Duration get() = run(Duration::ofMinutes)

/** Duration of this number of minutes. The same as [minutes]. */
inline val Long.minute: Duration get() = minutes

/** Duration of this number of hours. */
inline val Long.hours: Duration get() = run(Duration::ofHours)

/** Duration of this number of hours. The same as [hours]. */
inline val Long.hour: Duration get() = hours

/** Duration of this number of days of 24 hours, as a [Duration]. Use [days] for a [Period]. */
inline val Long.daysDuration: Duration get() = Duration.ofDays(this)

/** Duration of this number of daysDuration. The same as [daysDuration]. */
inline val Long.dayDuration: Duration get() = daysDuration

/** Duration of this number of weeks of 7 days of 24 hours, as a [Duration]. Use [weeks] for a [Period]. */
inline val Long.weeksDuration: Duration get() = Duration.ofDays(Math.multiplyExact(this, 7L))

/** Duration of this number of weeksDuration. The same as [weeksDuration]. */
inline val Long.weekDuration: Duration get() = weeksDuration

/** Period of this number of days, as a [Period]. Use [daysDuration] for a [Duration]. */
inline val Long.days: Period get() = toInt().days

/** Period of this number of days. The same as [days]. */
inline val Long.day: Period get() = days

/** Period of this number of weeks, as a [Period] of 7 days each. Use [weeksDuration] for a [Duration]. */
inline val Long.weeks: Period get() = toInt().weeks

/** Period of this number of weeks. The same as [weeks]. */
inline val Long.week: Period get() = weeks

/** Period of this number of months, as a [Period]. */
inline val Long.months: Period get() = toInt().months

/** Period of this number of months. The same as [months]. */
inline val Long.month: Period get() = months

/** Period of this number of years, as a [Period]. */
inline val Long.years: Period get() = toInt().years

/** Period of this number of years. The same as [years]. */
inline val Long.year: Period get() = years

/** Duration of this number of nanoseconds. */
inline val Int.nanoseconds: Duration get() = toLong().nanoseconds

/** Duration of this number of nanoseconds. The same as [nanoseconds]. */
inline val Int.nanosecond: Duration get() = nanoseconds

/** Duration of this number of microseconds. */
inline val Int.microseconds: Duration get() = toLong().microseconds

/** Duration of this number of microseconds. The same as [microseconds]. */
inline val Int.microsecond: Duration get() = microseconds

/** Duration of this number of milliseconds. */
inline val Int.milliseconds: Duration get() = toLong().milliseconds

/** Duration of this number of milliseconds. The same as [milliseconds]. */
inline val Int.millisecond: Duration get() = milliseconds

/**
 * Duration of this number of seconds.
 *
 * ```kotlin
 * 90.seconds // Duration.ofSeconds(90)
 * ```
 */
inline val Int.seconds: Duration get() = toLong().seconds

/** Duration of this number of seconds. The same as [seconds]. */
inline val Int.second: Duration get() = seconds

/** Duration of this number of minutes. */
inline val Int.minutes: Duration get() = toLong().minutes

/** Duration of this number of minutes. The same as [minutes]. */
inline val Int.minute: Duration get() = minutes

/**
 * Duration of this number of hours.
 *
 * ```kotlin
 * 2.hours + 30.minutes // Duration.ofMinutes(150)
 * ```
 */
inline val Int.hours: Duration get() = toLong().hours

/** Duration of this number of hours. The same as [hours]. */
inline val Int.hour: Duration get() = hours

/**
 * Duration of this number of days of 24 hours, as a [Duration]. Use [days] for a [Period].
 *
 * ```kotlin
 * 2.daysDuration // Duration.ofDays(2)
 * ```
 */
inline val Int.daysDuration: Duration get() = toLong().daysDuration

/** Duration of this number of daysDuration. The same as [daysDuration]. */
inline val Int.dayDuration: Duration get() = daysDuration

/** Duration of this number of weeks of 7 days of 24 hours, as a [Duration]. Use [weeks] for a [Period]. */
inline val Int.weeksDuration: Duration get() = toLong().weeksDuration

/** Duration of this number of weeksDuration. The same as [weeksDuration]. */
inline val Int.weekDuration: Duration get() = weeksDuration

/** Period of this number of days, as a [Period]. Use [daysDuration] for a [Duration]. */
inline val Int.days: Period get() = run(Period::ofDays)

/** Period of this number of days. The same as [days]. */
inline val Int.day: Period get() = days

/**
 * Period of this number of weeks, as a [Period] of 7 days each. Use [weeksDuration] for a [Duration].
 *
 * ```kotlin
 * 3.weeks // Period.ofWeeks(3)
 * ```
 */
inline val Int.weeks: Period get() = run(Period::ofWeeks)

/** Period of this number of weeks. The same as [weeks]. */
inline val Int.week: Period get() = weeks

/** Period of this number of months, as a [Period]. */
inline val Int.months: Period get() = run(Period::ofMonths)

/** Period of this number of months. The same as [months]. */
inline val Int.month: Period get() = months

/** Period of this number of years, as a [Period]. */
inline val Int.years: Period get() = run(Period::ofYears)

/** Period of this number of years. The same as [years]. */
inline val Int.year: Period get() = years

/** Date and time of this number of nanoseconds from now. */
inline infix fun Long.nanoseconds(fromNow: fromNow): LocalDateTime = now().plusNanos(this)

/** Date and time of this number of nanoseconds ago from now. */
inline infix fun Long.nanoseconds(ago: ago): LocalDateTime = now().minusNanos(this)

/** Date and time of this number of microseconds from now. */
inline infix fun Long.microseconds(fromNow: fromNow): LocalDateTime = now().plusNanos(times(1000L))

/** Date and time of this number of microseconds ago from now. */
inline infix fun Long.microseconds(ago: ago): LocalDateTime = now().minusNanos(times(1000L))

/** Date and time of this number of milliseconds from now. */
inline infix fun Long.milliseconds(fromNow: fromNow): LocalDateTime = now().plusNanos(times(1_000_000L))

/** Date and time of this number of milliseconds ago from now. */
inline infix fun Long.milliseconds(ago: ago): LocalDateTime = now().minusNanos(times(1_000_000L))

/** Date and time of this number of seconds from now. */
inline infix fun Long.seconds(fromNow: fromNow): LocalDateTime = now().plusSeconds(this)

/** Date and time of this number of seconds ago from now. */
inline infix fun Long.seconds(ago: ago): LocalDateTime = now().minusSeconds(this)

/** Date and time of this number of minutes from now. */
inline infix fun Long.minutes(fromNow: fromNow): LocalDateTime = now().plusMinutes(this)

/** Date and time of this number of minutes ago from now. */
inline infix fun Long.minutes(ago: ago): LocalDateTime = now().minusMinutes(this)

/** Date and time of this number of hours from now. */
inline infix fun Long.hours(fromNow: fromNow): LocalDateTime = now().plusHours(this)

/** Date and time of this number of hours ago from now. */
inline infix fun Long.hours(ago: ago): LocalDateTime = now().minusHours(this)

/** Date and time of this number of days from now. */
inline infix fun Long.days(fromNow: fromNow): LocalDateTime = now().plusDays(this)

/** Date and time of this number of days ago from now. */
inline infix fun Long.days(ago: ago): LocalDateTime = now().minusDays(this)

/** Date and time of this number of weeks from now. */
inline infix fun Long.weeks(fromNow: fromNow): LocalDateTime = now().plusWeeks(this)

/** Date and time of this number of weeks ago from now. */
inline infix fun Long.weeks(ago: ago): LocalDateTime = now().minusWeeks(this)

/** Date and time of this number of months from now. */
inline infix fun Long.months(fromNow: fromNow): LocalDateTime = now().plusMonths(this)

/** Date and time of this number of months ago from now. */
inline infix fun Long.months(ago: ago): LocalDateTime = now().minusMonths(this)

/** Date and time of this number of years from now. */
inline infix fun Long.years(fromNow: fromNow): LocalDateTime = now().plusYears(this)

/** Date and time of this number of years ago from now. */
inline infix fun Long.years(ago: ago): LocalDateTime = now().minusYears(this)

/** Date and time of this number of nanoseconds from now. The same as [nanoseconds]. */
inline infix fun Long.nanosecond(fromNow: fromNow): LocalDateTime = this nanoseconds fromNow

/** Date and time of this number of nanoseconds ago from now. The same as [nanoseconds]. */
inline infix fun Long.nanosecond(ago: ago): LocalDateTime = this nanoseconds ago

/** Date and time of this number of microseconds from now. The same as [microseconds]. */
inline infix fun Long.microsecond(fromNow: fromNow): LocalDateTime = this microseconds fromNow

/** Date and time of this number of microseconds ago from now. The same as [microseconds]. */
inline infix fun Long.microsecond(ago: ago): LocalDateTime = this microseconds ago

/** Date and time of this number of milliseconds from now. The same as [milliseconds]. */
inline infix fun Long.millisecond(fromNow: fromNow): LocalDateTime = this milliseconds fromNow

/** Date and time of this number of milliseconds ago from now. The same as [milliseconds]. */
inline infix fun Long.millisecond(ago: ago): LocalDateTime = this milliseconds ago

/** Date and time of this number of seconds from now. The same as [seconds]. */
inline infix fun Long.second(fromNow: fromNow): LocalDateTime = this seconds fromNow

/** Date and time of this number of seconds ago from now. The same as [seconds]. */
inline infix fun Long.second(ago: ago): LocalDateTime = this seconds ago

/** Date and time of this number of minutes from now. The same as [minutes]. */
inline infix fun Long.minute(fromNow: fromNow): LocalDateTime = this minutes fromNow

/** Date and time of this number of minutes ago from now. The same as [minutes]. */
inline infix fun Long.minute(ago: ago): LocalDateTime = this minutes ago

/** Date and time of this number of hours from now. The same as [hours]. */
inline infix fun Long.hour(fromNow: fromNow): LocalDateTime = this hours fromNow

/** Date and time of this number of hours ago from now. The same as [hours]. */
inline infix fun Long.hour(ago: ago): LocalDateTime = this hours ago

/** Date and time of this number of days from now. The same as [days]. */
inline infix fun Long.day(fromNow: fromNow): LocalDateTime = this days fromNow

/** Date and time of this number of days ago from now. The same as [days]. */
inline infix fun Long.day(ago: ago): LocalDateTime = this days ago

/** Date and time of this number of weeks from now. The same as [weeks]. */
inline infix fun Long.week(fromNow: fromNow): LocalDateTime = this weeks fromNow

/** Date and time of this number of weeks ago from now. The same as [weeks]. */
inline infix fun Long.week(ago: ago): LocalDateTime = this weeks ago

/** Date and time of this number of months from now. The same as [months]. */
inline infix fun Long.month(fromNow: fromNow): LocalDateTime = this months fromNow

/** Date and time of this number of months ago from now. The same as [months]. */
inline infix fun Long.month(ago: ago): LocalDateTime = this months ago

/** Date and time of this number of years from now. The same as [years]. */
inline infix fun Long.year(fromNow: fromNow): LocalDateTime = this years fromNow

/** Date and time of this number of years ago from now. The same as [years]. */
inline infix fun Long.year(ago: ago): LocalDateTime = this years ago

/** Date and time of this number of nanoseconds from now. */
inline infix fun Int.nanoseconds(fromNow: fromNow): LocalDateTime = toLong() nanoseconds fromNow

/** Date and time of this number of nanoseconds ago from now. */
inline infix fun Int.nanoseconds(ago: ago): LocalDateTime = toLong() nanoseconds ago

/** Date and time of this number of microseconds from now. */
inline infix fun Int.microseconds(fromNow: fromNow): LocalDateTime = toLong() microseconds fromNow

/** Date and time of this number of microseconds ago from now. */
inline infix fun Int.microseconds(ago: ago): LocalDateTime = toLong() microseconds ago

/** Date and time of this number of milliseconds from now. */
inline infix fun Int.milliseconds(fromNow: fromNow): LocalDateTime = toLong() milliseconds fromNow

/** Date and time of this number of milliseconds ago from now. */
inline infix fun Int.milliseconds(ago: ago): LocalDateTime = toLong() milliseconds ago

/** Date and time of this number of seconds from now. */
inline infix fun Int.seconds(fromNow: fromNow): LocalDateTime = toLong() seconds fromNow

/** Date and time of this number of seconds ago from now. */
inline infix fun Int.seconds(ago: ago): LocalDateTime = toLong() seconds ago

/** Date and time of this number of minutes from now. */
inline infix fun Int.minutes(fromNow: fromNow): LocalDateTime = toLong() minutes fromNow

/**
 * Date and time of this number of minutes ago from now.
 *
 * ```kotlin
 * 5 minutes ago // now() - 5 minutes
 * ```
 */
inline infix fun Int.minutes(ago: ago): LocalDateTime = toLong() minutes ago

/** Date and time of this number of hours from now. */
inline infix fun Int.hours(fromNow: fromNow): LocalDateTime = toLong() hours fromNow

/** Date and time of this number of hours ago from now. */
inline infix fun Int.hours(ago: ago): LocalDateTime = toLong() hours ago

/**
 * Date and time of this number of days from now.
 *
 * ```kotlin
 * 2 days fromNow // now() + 2 days
 * ```
 */
inline infix fun Int.days(fromNow: fromNow): LocalDateTime = toLong() days fromNow

/** Date and time of this number of days ago from now. */
inline infix fun Int.days(ago: ago): LocalDateTime = toLong() days ago

/** Date and time of this number of weeks from now. */
inline infix fun Int.weeks(fromNow: fromNow): LocalDateTime = toLong() weeks fromNow

/** Date and time of this number of weeks ago from now. */
inline infix fun Int.weeks(ago: ago): LocalDateTime = toLong() weeks ago

/** Date and time of this number of months from now. */
inline infix fun Int.months(fromNow: fromNow): LocalDateTime = toLong() months fromNow

/** Date and time of this number of months ago from now. */
inline infix fun Int.months(ago: ago): LocalDateTime = toLong() months ago

/** Date and time of this number of years from now. */
inline infix fun Int.years(fromNow: fromNow): LocalDateTime = toLong() years fromNow

/** Date and time of this number of years ago from now. */
inline infix fun Int.years(ago: ago): LocalDateTime = toLong() years ago

/** Date and time of this number of nanoseconds from now. The same as [nanoseconds]. */
inline infix fun Int.nanosecond(fromNow: fromNow): LocalDateTime = toLong() nanoseconds fromNow

/** Date and time of this number of nanoseconds ago from now. The same as [nanoseconds]. */
inline infix fun Int.nanosecond(ago: ago): LocalDateTime = toLong() nanoseconds ago

/** Date and time of this number of microseconds from now. The same as [microseconds]. */
inline infix fun Int.microsecond(fromNow: fromNow): LocalDateTime = toLong() microseconds fromNow

/** Date and time of this number of microseconds ago from now. The same as [microseconds]. */
inline infix fun Int.microsecond(ago: ago): LocalDateTime = toLong() microseconds ago

/** Date and time of this number of milliseconds from now. The same as [milliseconds]. */
inline infix fun Int.millisecond(fromNow: fromNow): LocalDateTime = toLong() milliseconds fromNow

/** Date and time of this number of milliseconds ago from now. The same as [milliseconds]. */
inline infix fun Int.millisecond(ago: ago): LocalDateTime = toLong() milliseconds ago

/** Date and time of this number of seconds from now. The same as [seconds]. */
inline infix fun Int.second(fromNow: fromNow): LocalDateTime = toLong() seconds fromNow

/** Date and time of this number of seconds ago from now. The same as [seconds]. */
inline infix fun Int.second(ago: ago): LocalDateTime = toLong() seconds ago

/** Date and time of this number of minutes from now. The same as [minutes]. */
inline infix fun Int.minute(fromNow: fromNow): LocalDateTime = toLong() minutes fromNow

/** Date and time of this number of minutes ago from now. The same as [minutes]. */
inline infix fun Int.minute(ago: ago): LocalDateTime = toLong() minutes ago

/** Date and time of this number of hours from now. The same as [hours]. */
inline infix fun Int.hour(fromNow: fromNow): LocalDateTime = toLong() hours fromNow

/** Date and time of this number of hours ago from now. The same as [hours]. */
inline infix fun Int.hour(ago: ago): LocalDateTime = toLong() hours ago

/** Date and time of this number of days from now. The same as [days]. */
inline infix fun Int.day(fromNow: fromNow): LocalDateTime = toLong() days fromNow

/** Date and time of this number of days ago from now. The same as [days]. */
inline infix fun Int.day(ago: ago): LocalDateTime = toLong() days ago

/** Date and time of this number of weeks from now. The same as [weeks]. */
inline infix fun Int.week(fromNow: fromNow): LocalDateTime = toLong() weeks fromNow

/** Date and time of this number of weeks ago from now. The same as [weeks]. */
inline infix fun Int.week(ago: ago): LocalDateTime = toLong() weeks ago

/** Date and time of this number of months from now. The same as [months]. */
inline infix fun Int.month(fromNow: fromNow): LocalDateTime = toLong() months fromNow

/** Date and time of this number of months ago from now. The same as [months]. */
inline infix fun Int.month(ago: ago): LocalDateTime = toLong() months ago

/** Date and time of this number of years from now. The same as [years]. */
inline infix fun Int.year(fromNow: fromNow): LocalDateTime = toLong() years fromNow

/** Date and time of this number of years ago from now. The same as [years]. */
inline infix fun Int.year(ago: ago): LocalDateTime = toLong() years ago
