package me.carleslc.kotlinextensions.tuples

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class TupleExtensionsKtTest {

    @Test
    fun `Pair joinToString`() {
        val pair = "a" to 1

        assertEquals("a, 1", pair.joinToString())
        assertEquals("(a; 1)", pair.joinToString("; ", "(", ")"))
        assertEquals("A=0x1", pair.joinToString("=", firstTransform = { it.uppercase() }, secondTransform = { "0x$it" }))
        assertEquals("null, null", (null to null).joinToString())
    }

    @Test
    fun `Triple joinToString`() {
        val triple = Triple("a", 1, true)

        assertEquals("a, 1, true", triple.joinToString())
        assertEquals("[a|1|true]", triple.joinToString("|", "[", "]"))
        assertEquals(
            "A-2-yes",
            triple.joinToString(
                "-",
                firstTransform = { it.uppercase() },
                secondTransform = { "${it * 2}" },
                thirdTransform = { if (it) "yes" else "no" }
            )
        )
    }
}
