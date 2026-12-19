package me.carleslc.kotlinextensions.standard

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import java.math.BigDecimal
import java.math.BigInteger

class StandardExtensionsKtTest {

    private fun captureOutput(block: (PrintStream) -> Unit): String {
        val bytes = ByteArrayOutputStream()
        PrintStream(bytes, true, Charsets.UTF_8.name()).use(block)
        return bytes.toString(Charsets.UTF_8.name())
    }

    private val newLine = System.lineSeparator()

    @Test
    fun `FIXME throws an error`() {
        assertEquals("An operation needs a fix.", assertThrows(Error::class.java) { FIXME() }.message)
        assertEquals("An operation needs a fix: overflow", assertThrows(Error::class.java) { FIXME("overflow") }.message)
    }

    @Test
    fun `loop repeats until it is exited`() {
        var iterations = 0

        run {
            loop {
                if (++iterations == 5) return@run
            }
        }

        assertEquals(5, iterations)
    }

    @Test
    fun times() {
        val indices = mutableListOf<Int>()
        3 times { indices += it }
        assertEquals(listOf(0, 1, 2), indices)

        var count = 0
        5 * { count++ }
        assertEquals(5, count)

        var called = false
        0 times { called = true }
        assertFalse(called)
    }

    @Test
    fun with() {
        assertEquals(10, 5 with { this * 2 })
        assertEquals(5, 5 with null)
    }

    @Test
    fun nullability() {
        val value: Int? = 5.asNullable()
        val missing: String? = null

        assertEquals(5, value)
        assertTrue(missing.isNull())
        assertFalse(missing.isNotNull())
        assertFalse(value.isNull())
        assertTrue(value.isNotNull())
    }

    @Test
    fun defaults() {
        assertEquals(0.toByte(), defaultByte())
        assertEquals(0.toShort(), defaultShort())
        assertEquals(0, defaultInt())
        assertEquals(0L, defaultLong())
        assertEquals(0f, defaultFloat())
        assertEquals(0.0, defaultDouble())
        assertEquals(false, defaultBoolean())
        assertEquals(BigInteger.ZERO, defaultBigInteger())
        assertEquals(BigDecimal.ZERO, defaultBigDecimal())
        assertEquals("", defaultString())
    }

    @Test
    fun letOrElse() {
        val value: Int? = 5
        val missing: Int? = null

        assertEquals("v5", value.letOrElse("none") { "v$it" })
        assertEquals("none", missing.letOrElse("none") { "v$it" })

        val nullBlock = { "computed" }
        assertEquals("v5", value.letOrElse(nullBlock) { "v$it" })
        assertEquals("computed", missing.letOrElse(nullBlock) { "v$it" })
    }

    @Test
    fun `letIfTrue and letIfFalse`() {
        val calls = mutableListOf<String>()

        true.letIfTrue { calls += "true" }
        false.letIfTrue { calls += "never" }
        false.letIfFalse { calls += "false" }
        true.letIfFalse { calls += "never" }

        assertEquals(listOf("true", "false"), calls)
        assertEquals("yes", true.letIfTrue({ "yes" }, { "no" }))
        assertEquals("no", false.letIfTrue({ "yes" }, { "no" }))
    }

    @Test
    fun letIf() {
        assertEquals(10, 5.letIf({ this > 3 }, { it * 2 }, { it }))
        assertEquals(2, 2.letIf({ this > 3 }, { it * 2 }, { it }))

        val calls = mutableListOf<Int>()
        5.letIf({ this > 3 }) { calls += it }
        2.letIf({ this > 3 }) { calls += it }
        assertEquals(listOf(5), calls)
    }

    @Test
    fun `alsoIfTrue and alsoIfFalse return the receiver`() {
        val calls = mutableListOf<String>()

        assertTrue(true.alsoIfTrue { calls += "true" })
        assertFalse(false.alsoIfTrue { calls += "never" })
        assertFalse(false.alsoIfFalse { calls += "false" })
        assertTrue(true.alsoIfFalse { calls += "never" })
        assertTrue(true.alsoIfTrue({ calls += "if" }, { calls += "else" }))
        assertFalse(false.alsoIfTrue({ calls += "if" }, { calls += "else" }))

        assertEquals(listOf("true", "false", "if", "else"), calls)
    }

    @Test
    fun `alsoIf returns the receiver`() {
        val calls = mutableListOf<String>()

        assertEquals(5, 5.alsoIf({ this > 3 }) { calls += "big $it" })
        assertEquals(2, 2.alsoIf({ this > 3 }) { calls += "big $it" })
        assertEquals(2, 2.alsoIf({ this > 3 }, { calls += "big $it" }, { calls += "small $it" }))

        assertEquals(listOf("big 5", "small 2"), calls)
    }

    @Test
    fun butBefore() {
        val calls = mutableListOf<String>()
        val function = { calls += "function"; "result" } butBefore { calls += "before" }

        assertTrue(calls.isEmpty())
        assertEquals("result", function())
        assertEquals(listOf("before", "function"), calls)

        val double = { x: Int -> x * 2 } butBefore { 21 }
        assertEquals(42, double())
    }

    @Test
    fun andThen() {
        assertEquals(20, ({ 2 } andThen { this * 10 })())
    }

    @Test
    fun andThrow() {
        val calls = mutableListOf<String>()
        val exception = IllegalStateException("boom")
        val function = { calls += "called" } andThrow exception

        assertSame(exception, assertThrows(IllegalStateException::class.java) { function() })
        assertEquals(listOf("called"), calls)

        val error = assertThrows(IllegalStateException::class.java) {
            ({ 5 } andThrow { IllegalStateException("got $this") })()
        }
        assertEquals("got 5", error.message)
    }

    @Test
    fun `andReturn and return helpers`() {
        var calls = 0
        val function = { calls++ }

        assertEquals("a", (function andReturn "a")())
        assertEquals("b", function.returnValue("b")())
        assertEquals(0.toByte(), function.returnByte()())
        assertEquals(0.toShort(), function.returnShort()())
        assertEquals(0, function.returnInt()())
        assertEquals(0L, function.returnLong()())
        assertEquals(0f, function.returnFloat()())
        assertEquals(0.0, function.returnDouble()())
        assertEquals(BigInteger.ZERO, function.returnBigInteger()())
        assertEquals(BigDecimal.ZERO, function.returnBigDecimal()())
        assertEquals("", function.returnString()())
        assertEquals(true, function.returnTrue()())
        assertEquals(false, function.returnFalse()())
        assertEquals(false, function.returnBoolean()())
        assertNull(function.returnNull()())
        assertEquals(Unit, function.returnUnit()())
        assertEquals(16, calls)
    }

    @Test
    fun print() {
        val output = captureOutput { out ->
            assertEquals(5, 5.print(out))
            assertEquals("x", "x".print(out) { "[$it]" })
        }

        assertEquals("5 = [x]", output)
    }

    @Test
    fun println() {
        val output = captureOutput { out ->
            assertEquals(5, 5.println(outStream = out))
            assertEquals(6, 6.println("six", outStream = out))
            assertEquals(7, 7.println("seven", ": ", out))
            assertEquals(3, "abc".println(out) { it.length })
        }

        assertEquals(listOf("5", "six = 6", "seven: 7", "3", ""), output.split(newLine))
    }

    @Test
    fun flip() {
        val minus = { a: Int, b: Int -> a - b }

        assertEquals(-9, minus(1, 10))
        assertEquals(9, minus.flip()(1, 10))
    }

    @Test
    fun `run invokes a function`() {
        assertEquals(42, { 42 }.run())
    }

    @Test
    fun `bind and with params`() {
        val increment = { x: Int -> x + 1 }

        assertEquals(2, (increment bind 1)())
        assertEquals(3, (increment with 2)())
        assertEquals(3, { a: Int, b: Int -> a + b }.with(1, 2)())
        assertEquals(6, { a: Int, b: Int, c: Int -> a + b + c }.with(1, 2, 3)())
        assertEquals(10, { a: Int, b: Int, c: Int, d: Int -> a + b + c + d }.with(1, 2, 3, 4)())
        assertEquals(15, { a: Int, b: Int, c: Int, d: Int, e: Int -> a + b + c + d + e }.with(1, 2, 3, 4, 5)())
        assertEquals(21, { a: Int, b: Int, c: Int, d: Int, e: Int, f: Int -> a + b + c + d + e + f }.with(1, 2, 3, 4, 5, 6)())
    }

    @Test
    fun collapseParams() {
        assertEquals(1, { a: Int -> a }.collapseParams()(arrayOf(1)))
        assertEquals(3, { a: Int, b: Int -> a + b }.collapseParams()(arrayOf(1, 2)))
        assertEquals(6, { a: Int, b: Int, c: Int -> a + b + c }.collapseParams()(arrayOf(1, 2, 3)))
        assertEquals(10, { a: Int, b: Int, c: Int, d: Int -> a + b + c + d }.collapseParams()(arrayOf(1, 2, 3, 4)))
        assertEquals(15, { a: Int, b: Int, c: Int, d: Int, e: Int -> a + b + c + d + e }.collapseParams()(arrayOf(1, 2, 3, 4, 5)))
        assertEquals(21, { a: Int, b: Int, c: Int, d: Int, e: Int, f: Int -> a + b + c + d + e + f }.collapseParams()(arrayOf(1, 2, 3, 4, 5, 6)))
    }

    @Test
    fun `collapseParams fails with the wrong number of params`() {
        val sum = { a: Int, b: Int -> a + b }.collapseParams()

        assertThrows(IllegalArgumentException::class.java) { sum(arrayOf(1)) }
        assertThrows(IllegalArgumentException::class.java) { sum(arrayOf(1, 2, 3)) }
    }

    @Test
    fun `Try catches exceptions into an Either`() {
        assertEquals(1, Try { 1 }.getOrNull())

        val failure = Try { error("failed") }
        assertTrue(failure.isLeft())
        assertInstanceOf(IllegalStateException::class.java, failure.leftOrNull())
    }

    @Test
    fun `getOrTrue and getOrFalse`() {
        val failure = Try<Boolean> { throw IllegalStateException() }

        assertTrue(failure.getOrTrue())
        assertFalse(failure.getOrFalse())
        assertFalse(Try { false }.getOrTrue())
        assertTrue(Try { true }.getOrFalse())
    }
}
