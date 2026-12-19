package me.carleslc.kotlinextensions.map

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class MapExtensionsKtTest {

    @Test
    fun `M literal`() {
        assertEquals(mapOf("a" to 1, "b" to 2), M["a" to 1, "b" to 2])
        assertEquals(mapOf(1 to null), M[1 to null])
    }

    @Test
    fun `joinToString with defaults`() {
        assertEquals("{ a: 1, b: 2 }", M["a" to 1, "b" to 2].joinToString())
        assertEquals("{ a: null }", M["a" to null].joinToString())
    }

    @Test
    fun `joinToString with custom format`() {
        val map = M["a" to 1, "b" to 2, "c" to 3]

        assertEquals("a=1&b=2&c=3", map.joinToString("&", "", "") { (key, value) -> "$key=$value" })
        assertEquals("{ a: 1, b: 2, ... }", map.joinToString(limit = 2))
        assertEquals("[a: 1 | b: 2 | ~]", map.joinToString(" | ", "[", "]", limit = 2, truncated = "~"))
    }
}
