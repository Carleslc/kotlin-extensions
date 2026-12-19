package me.carleslc.kotlinextensions.preconditions

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.math.BigInteger

class PreconditionsExtensionsKtTest {

    private inline fun assertIllegalArgument(message: String, crossinline block: () -> Unit) {
        val error = assertThrows(IllegalArgumentException::class.java) { block() }
        assertEquals(message, error.message)
    }

    @Test
    fun `require returns the receiver when the requirement is met`() {
        assertEquals(5, 5.require({ this > 0 }))
        assertEquals("abc", "abc".require({ length == 3 }, "must have 3 characters"))
    }

    @Test
    fun `require fails when the requirement is not met`() {
        assertIllegalArgument("-1 does not match requirements") { (-1).require({ this > 0 }) }
        assertIllegalArgument("must be positive") { (-1).require({ this > 0 }, "must be positive") }

        val custom = IllegalStateException("custom")
        assertSame(custom, assertThrows(IllegalStateException::class.java) { (-1).require({ this > 0 }, custom) })

        val error = assertThrows(IllegalStateException::class.java) {
            (-1).require({ this > 0 }, { IllegalStateException("$this is negative") })
        }
        assertEquals("-1 is negative", error.message)
    }

    @Test
    fun `require runs the else block only when the requirement is not met`() {
        var calls = 0

        assertThrows(IllegalArgumentException::class.java) {
            (-1).require({ this > 0 }, "must be positive") { calls++ }
        }
        assertEquals(1, calls)

        1.require({ this > 0 }, "must be positive") { calls++ }
        assertEquals(1, calls)
    }

    @Test
    fun requireNotNull() {
        val value: String? = "a"
        val missing: String? = null
        var calls = 0

        assertEquals("a", value.requireNotNull())
        assertIllegalArgument("cannot be null") { missing.requireNotNull() }
        assertIllegalArgument("missing value") { missing.requireNotNull("missing value") }
        assertThrows(IllegalStateException::class.java) { missing.requireNotNull(IllegalStateException()) }
        assertThrows(IllegalArgumentException::class.java) { missing.requireNotNull("missing") { calls++ } }
        assertEquals(1, calls)
    }

    @Test
    fun requireNotBlank() {
        val missing: String? = null

        assertEquals("a", "a".requireNotBlank())
        assertIllegalArgument("cannot be blank") { " \t".requireNotBlank() }
        assertIllegalArgument("cannot be blank") { missing.requireNotBlank() }
        assertIllegalArgument("name is required") { "".requireNotBlank("name is required") }
        assertThrows(IllegalStateException::class.java) { "".requireNotBlank(IllegalStateException()) }
    }

    @Test
    fun requireNotEmpty() {
        val list = listOf(1)
        val array = arrayOf(1)

        assertSame(list, list.requireNotEmpty())
        assertSame(array, array.requireNotEmpty())
        assertIllegalArgument("cannot be empty") { emptyList<Int>().requireNotEmpty() }
        assertIllegalArgument("cannot be empty") { emptyArray<Int>().requireNotEmpty() }
        assertIllegalArgument("no items") { emptySet<Int>().requireNotEmpty("no items") }
        assertIllegalArgument("no items") { emptyArray<Int>().requireNotEmpty("no items") }
    }

    @Test
    fun requireSize() {
        val list = listOf(1, 2)
        val array = arrayOf(1, 2)

        assertSame(list, list.requireSize(2))
        assertSame(array, array.requireSize(2))
        assertIllegalArgument("must be of size 3") { list.requireSize(3) }
        assertIllegalArgument("must be of size 3") { array.requireSize(3) }
        assertIllegalArgument("expected a pair") { listOf(1).requireSize(2, "expected a pair") }
    }

    @Test
    fun `requireNonDefault returns non default values`() {
        assertEquals(1.toByte(), 1.toByte().requireNonDefault())
        assertEquals(1.toShort(), 1.toShort().requireNonDefault())
        assertEquals(1, 1.requireNonDefault())
        assertEquals(1L, 1L.requireNonDefault())
        assertEquals(1f, 1f.requireNonDefault())
        assertEquals(1.0, 1.0.requireNonDefault())
        assertEquals("a", "a".requireNonDefault())
        assertEquals(BigInteger.ONE, BigInteger.ONE.requireNonDefault())
        assertEquals(BigDecimal.ONE, BigDecimal.ONE.requireNonDefault())
    }

    @Test
    fun `requireNonDefault fails for default values`() {
        assertIllegalArgument("cannot be 0") { 0.toByte().requireNonDefault() }
        assertIllegalArgument("cannot be 0") { 0.toShort().requireNonDefault() }
        assertIllegalArgument("cannot be 0") { 0.requireNonDefault() }
        assertIllegalArgument("cannot be 0") { 0L.requireNonDefault() }
        assertIllegalArgument("cannot be 0.0") { 0f.requireNonDefault() }
        assertIllegalArgument("cannot be 0.0") { 0.0.requireNonDefault() }
        assertIllegalArgument("cannot be ") { "".requireNonDefault() }
        assertIllegalArgument("cannot be 0") { BigInteger.ZERO.requireNonDefault() }
        assertIllegalArgument("cannot be 0") { BigDecimal.ZERO.requireNonDefault() }
        assertIllegalArgument("id is required") { 0.requireNonDefault("id is required") }
    }

    @Test
    fun `requireNonDefault compares BigDecimal by value`() {
        assertThrows(IllegalArgumentException::class.java) { BigDecimal("0.00").requireNonDefault() }
    }

    @Test
    fun `requireNonDefault runs the else block before failing`() {
        var calls = 0

        assertThrows(IllegalArgumentException::class.java) { 0.requireNonDefault("zero") { calls++ } }
        assertThrows(IllegalStateException::class.java) { 0L.requireNonDefault(IllegalStateException()) { calls++ } }
        assertEquals(2, calls)
    }
}
