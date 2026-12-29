package me.carleslc.kotlinextensions.time

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.text.SimpleDateFormat
import java.time.*
import java.util.TimeZone

class TimeExtensionsKtTest {

    private val utc = ZoneOffset.UTC

    @Test
    fun `large duration counts retain their units`() {
        assertEquals(Duration.ofDays(Int.MAX_VALUE.toLong()), Int.MAX_VALUE.daysDuration)
        assertEquals(Duration.ofDays(7L * Int.MIN_VALUE), Int.MIN_VALUE.weeksDuration)
        val count = 4_294_967_296L
        assertEquals(Duration.ofDays(count), count.daysDuration)
        assertEquals(Duration.ofDays(count * 7), count.weeksDuration)
        assertEquals(Duration.ofSeconds(10_000_000_000), 10_000_000_000_000_000L.microseconds)
    }

    /** Asserts that [actual] equals [expected] applied to the value of [clock] before or after calling [actual]. */
    private fun <T> assertRelativeTo(clock: () -> T, expected: (T) -> Any, actual: () -> Any) {
        val before = clock()
        val value = actual()
        val after = clock()

        assertTrue(value == expected(before) || value == expected(after), "$value is not ${expected(before)}")
    }

    /** Asserts that [actual] happened between [before] and [after] once [undo] is applied to it. */
    private fun assertBetween(before: LocalDateTime, after: LocalDateTime, actual: LocalDateTime, undo: (LocalDateTime) -> LocalDateTime) {
        val value = undo(actual)
        assertTrue(!value.isBefore(before) && !value.isAfter(after), "$value is not between $before and $after")
    }

    /** Asserts that [value] is between [before] and [after], even if midnight was crossed in between. */
    private fun assertTimeBetween(before: LocalTime, after: LocalTime, value: LocalTime) {
        val between = if (before <= after) value in before..after else value >= before || value <= after
        assertTrue(between, "$value is not between $before and $after")
    }

    private fun assertRelativeToNow(undo: (LocalDateTime) -> LocalDateTime, actual: () -> LocalDateTime) {
        val before = LocalDateTime.now()
        val value = actual()
        val after = LocalDateTime.now()
        assertBetween(before, after, value, undo)
    }

    @Test
    fun `now, time and date`() {
        assertRelativeToNow({ it }) { now() }
        assertRelativeTo({ LocalDate.now() }, { it }) { date() }
        assertRelativeTo({ LocalDate.now() }, { it }) { today() }

        val before = LocalTime.now()
        val time = time()
        assertTimeBetween(before, LocalTime.now(), time)
    }

    @Test
    fun `relative dates`() {
        assertRelativeTo({ today() }, { it.plusDays(1) }) { tomorrow() }
        assertRelativeTo({ today() }, { it.minusDays(1) }) { yesterday() }
        assertRelativeTo({ today() }, { it.plusWeeks(1) }) { nextWeek() }
        assertRelativeTo({ today() }, { it.minusWeeks(1) }) { lastWeek() }
        assertRelativeTo({ today() }, { it.plusMonths(1) }) { nextMonth() }
        assertRelativeTo({ today() }, { it.minusMonths(1) }) { lastMonth() }
        assertRelativeTo({ today() }, { it.plusYears(1) }) { nextYear() }
        assertRelativeTo({ today() }, { it.minusYears(1) }) { lastYear() }
    }

    @Test
    fun `relative times`() {
        fun assertTimeShift(expectedShift: Duration, actual: () -> LocalTime) {
            val before = LocalTime.now()
            val value = actual().minus(expectedShift)
            assertTimeBetween(before, LocalTime.now(), value)
        }

        assertTimeShift(Duration.ofMinutes(1)) { nextMinute() }
        assertTimeShift(Duration.ofMinutes(-1)) { lastMinute() }
        assertTimeShift(Duration.ofHours(1)) { nextHour() }
        assertTimeShift(Duration.ofHours(-1)) { lastHour() }
    }

    @Test
    fun destructured() {
        val (date, time) = LocalDateTime.of(2024, 1, 2, 3, 4, 5).destructured()

        assertEquals(LocalDate.of(2024, 1, 2), date)
        assertEquals(LocalTime.of(3, 4, 5), time)
    }

    @Test
    fun `conversions between Date and LocalDateTime`() {
        val dateTime = LocalDateTime.of(2024, 1, 1, 12, 0)
        val date = dateTime.toDate(utc)

        assertEquals(1704110400000L, date.time)
        assertEquals(dateTime, date.toLocalDateTime(utc))
        assertEquals(dateTime, dateTime.toDate().toLocalDateTime())
    }

    @Test
    fun `parse and format dates`() {
        val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss").apply { timeZone = TimeZone.getTimeZone(utc) }
        val dateTime = LocalDateTime.of(2024, 3, 15, 12, 30, 45)

        assertEquals(dateTime, "2024-03-15 12:30:45".parseDate(formatter, utc))
        assertEquals("2024-03-15 12:30:45", dateTime.format(formatter, utc))
    }

    @Test
    fun `days of the week`() {
        val monday = LocalDateTime.of(2024, 1, 1, 12, 0)
        val checks: List<(LocalDateTime) -> Boolean> = listOf(
            { it.isMonday() }, { it.isTuesday() }, { it.isWednesday() }, { it.isThursday() },
            { it.isFriday() }, { it.isSaturday() }, { it.isSunday() },
        )

        for (day in 0..6) {
            val dateTime = monday.plusDays(day.toLong())
            checks.forEachIndexed { index, check -> assertEquals(index == day, check(dateTime), "$dateTime check $index") }
            assertEquals(day >= 5, dateTime.isWeekend())
            assertEquals(day < 5, dateTime.isWeekday())
        }
    }

    @Test
    fun `combine dates and times`() {
        val date = LocalDate.of(2024, 1, 2)
        val time = LocalTime.of(3, 4, 5)
        val other = LocalDateTime.of(1999, 12, 31, 3, 4, 5)

        assertEquals(LocalDateTime.of(date, time), date.atTime(other))
        assertEquals(LocalDateTime.of(other.toLocalDate(), time), time.atDate(other))
        assertEquals(LocalDateTime.of(date, time), Dates.of(date, time))
    }

    @Test
    fun `date at a duration from midnight`() {
        val date = LocalDate.of(2024, 1, 2)
        val duration = Duration.ofHours(13).plusMinutes(5).plusSeconds(7).plusNanos(9)

        assertEquals(LocalDateTime.of(2024, 1, 2, 13, 5, 7, 9), date.atTime(duration))
        assertEquals(date.atStartOfDay(), date.atTime(Duration.ZERO))
        assertEquals(LocalDateTime.of(2024, 1, 2, 23, 59, 59), date.atTime(LocalTime.of(23, 59, 59).duration))
        assertThrows(DateTimeException::class.java) { date.atTime(Duration.ofHours(24)) }
    }

    @Test
    fun `period and duration of dates and times`() {
        assertEquals(Period.of(2024, 3, 15), LocalDate.of(2024, 3, 15).period)
        assertEquals(Duration.ofSeconds(3723), LocalTime.of(1, 2, 3).duration)
        assertEquals(Duration.ZERO, LocalTime.MIDNIGHT.duration)
    }

    @Test
    fun `duration literals`() {
        assertEquals(Duration.ofNanos(1), 1.nanosecond)
        assertEquals(Duration.ofNanos(2), 2L.nanoseconds)
        assertEquals(Duration.ofNanos(2000), 2.microseconds)
        assertEquals(Duration.ofNanos(1000), 1L.microsecond)
        assertEquals(Duration.ofMillis(3), 3.milliseconds)
        assertEquals(Duration.ofMillis(1), 1L.millisecond)
        assertEquals(Duration.ofSeconds(4), 4.seconds)
        assertEquals(Duration.ofSeconds(1), 1L.second)
        assertEquals(Duration.ofMinutes(5), 5.minutes)
        assertEquals(Duration.ofMinutes(1), 1L.minute)
        assertEquals(Duration.ofHours(6), 6.hours)
        assertEquals(Duration.ofHours(1), 1L.hour)
        assertEquals(Duration.ofDays(2), 2.daysDuration)
        assertEquals(Duration.ofDays(1), 1L.dayDuration)
        assertEquals(Duration.ofDays(7), 1.weekDuration)
        assertEquals(Duration.ofDays(14), 2L.weeksDuration)
    }

    @Test
    fun `period literals`() {
        assertEquals(Period.ofDays(3), 3.days)
        assertEquals(Period.ofDays(1), 1L.day)
        assertEquals(Period.ofWeeks(2), 2.weeks)
        assertEquals(Period.ofWeeks(1), 1L.week)
        assertEquals(Period.ofMonths(1), 1.month)
        assertEquals(Period.ofMonths(4), 4L.months)
        assertEquals(Period.ofYears(4), 4.years)
        assertEquals(Period.ofYears(1), 1L.year)
    }

    @Test
    fun `add periods and durations to a date time`() {
        val dateTime = LocalDateTime.of(2024, 1, 31, 10, 0)

        assertEquals(LocalDateTime.of(2024, 2, 1, 10, 0), 1.day + dateTime)
        assertEquals(LocalDateTime.of(2024, 2, 29, 10, 0), 1.month + dateTime)
        assertEquals(LocalDateTime.of(2024, 1, 31, 12, 30), 150.minutes + dateTime)
    }

    @Test
    fun `durations relative to now`() {
        assertRelativeToNow({ it.plusMinutes(5) }) { 5.minutes.ago }
        assertRelativeToNow({ it.minusMinutes(5) }) { 5.minutes.fromNow }
        assertRelativeToNow({ it.minusHours(1) }) { 1.hour.since }
        assertRelativeToNow({ it.minusHours(1) }) { 1.hour.later }
    }

    @Test
    fun `periods relative to now`() {
        assertRelativeToNow({ it.plusDays(3) }) { 3.days.ago }
        assertRelativeToNow({ it.minusDays(3) }) { 3.days.fromNow }
        assertRelativeToNow({ it.minusWeeks(1) }) { 1.week.since }
        assertRelativeToNow({ it.minusYears(1) }) { 1.year.later }
    }

    @Test
    fun `infix ago and fromNow`() {
        assertRelativeToNow({ it.plusNanos(500) }) { 500 nanoseconds ago }
        assertRelativeToNow({ it.minusNanos(1) }) { 1 nanosecond fromNow }
        assertRelativeToNow({ it.plusNanos(3_000) }) { 3 microseconds ago }
        assertRelativeToNow({ it.minusNanos(1_000) }) { 1 microsecond fromNow }
        assertRelativeToNow({ it.plusNanos(20_000_000) }) { 20 milliseconds ago }
        assertRelativeToNow({ it.minusNanos(1_000_000) }) { 1 millisecond fromNow }
        assertRelativeToNow({ it.plusSeconds(30) }) { 30 seconds ago }
        assertRelativeToNow({ it.minusSeconds(1) }) { 1 second fromNow }
        assertRelativeToNow({ it.plusMinutes(5) }) { 5 minutes ago }
        assertRelativeToNow({ it.minusMinutes(1) }) { 1 minute fromNow }
        assertRelativeToNow({ it.plusHours(2) }) { 2 hours ago }
        assertRelativeToNow({ it.minusHours(1) }) { 1 hour fromNow }
        assertRelativeToNow({ it.plusDays(2) }) { 2 days ago }
        assertRelativeToNow({ it.minusDays(1) }) { 1 day fromNow }
        assertRelativeToNow({ it.plusWeeks(3) }) { 3 weeks ago }
        assertRelativeToNow({ it.minusWeeks(1) }) { 1 week fromNow }
        assertRelativeToNow({ it.minusMonths(2) }) { 2L months fromNow }
        assertRelativeToNow({ it.plusMonths(1) }) { 1L month ago }
        assertRelativeToNow({ it.minusYears(10) }) { 10L years fromNow }
        assertRelativeToNow({ it.plusYears(1) }) { 1L year ago }
    }

    @Test
    fun `dates and times relative to now`() {
        val date = LocalDate.of(2000, 1, 1)
        val time = LocalTime.of(12, 0)

        for (relative in listOf({ date.fromNow }, { date.since }, { date.later })) {
            val before = LocalDateTime.now()
            val value = relative()
            val after = LocalDateTime.now()

            assertEquals(date, value.toLocalDate())
            assertTimeBetween(before.toLocalTime(), after.toLocalTime(), value.toLocalTime())
        }

        for (relative in listOf({ time.fromNow }, { time.since }, { time.later })) {
            val before = LocalDate.now()
            val value = relative()
            val after = LocalDate.now()

            assertEquals(time, value.toLocalTime())
            assertTrue(value.toLocalDate() == before || value.toLocalDate() == after)
        }
    }

    @Test
    fun `Dates of a period and a duration`() {
        val period = Period.ofDays(1)
        val duration = Duration.ofHours(2)

        val periodDuration = Dates.of(period, duration)
        assertEquals(period, periodDuration.period)
        assertEquals(duration, periodDuration.duration)

        val fromDate = Dates.of(LocalDate.of(1, 2, 3), duration)
        assertEquals(Period.of(1, 2, 3), fromDate.period)

        val fromTime = Dates.of(period, LocalTime.of(2, 0))
        assertEquals(duration, fromTime.duration)
    }

    @Test
    fun `PeriodDuration relative to now`() {
        val periodDuration = Dates.of(1.day, 2.hours)

        fun assertRelative(sign: Long, actual: () -> LocalDateTime) {
            val before = LocalDateTime.now()
            val value = actual()
            val after = LocalDateTime.now()

            val dates = setOf(before.plusDays(sign).toLocalDate(), after.plusDays(sign).toLocalDate())
            assertTrue(value.toLocalDate() in dates, "${value.toLocalDate()} is not in $dates")
            assertTimeBetween(before.toLocalTime(), after.toLocalTime(), value.toLocalTime().minusHours(2 * sign))
        }

        assertRelative(1) { periodDuration.fromNow }
        assertRelative(1) { periodDuration.since }
        assertRelative(1) { periodDuration.later }
        assertRelative(-1) { periodDuration.ago }
    }
}
