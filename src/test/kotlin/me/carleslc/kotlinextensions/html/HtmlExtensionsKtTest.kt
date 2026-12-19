package me.carleslc.kotlinextensions.html

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class HtmlExtensionsKtTest {

    @Test
    fun `attr builds attribute maps`() {
        assertEquals(emptyMap<String, String>(), attr())
        assertEquals(mapOf("id" to "main"), attr("id" to "main"))
        assertEquals(mapOf("id" to "main", "class" to "big"), attr("id" to "main", "class" to "big"))
    }

    @Test
    fun `tag without attributes`() {
        assertEquals("<b>text</b>", "text".tag("b"))
        assertEquals("<b>text</b>", "text".tag("b", attr()))
        assertEquals("<p></p>", "".tag("p"))
    }

    @Test
    fun `tag with attributes`() {
        assertEquals("<a id=\"top\">text</a>", "text".tag("a", attr("id" to "top")))
        assertEquals(
            "<span id=\"main\" class=\"big\">text</span>",
            "text".tag("span", attr("id" to "main", "class" to "big"))
        )
    }

    @Test
    fun `attribute values with spaces and quotes stay inside the attribute`() {
        assertEquals("<span style=\"color: red\">text</span>", "text".span("color: red"))
        assertEquals("<b title=\"say &quot;hi&quot;\">text</b>", "text".tag("b", attr("title" to "say \"hi\"")))
    }

    @Test
    fun headers() {
        assertEquals("<h1>Title</h1>", "Title".h())
        assertEquals("<h3>Title</h3>", "Title".h(3))
        assertEquals("<h2 id=\"sub\">Title</h2>", "Title".h(2, attr("id" to "sub")))
    }

    @Test
    fun span() {
        assertEquals("<span>text</span>", "text".span())
        assertEquals("<span class=\"x\">text</span>", "text".span(attr("class" to "x")))
    }

    @Test
    fun links() {
        assertEquals("<a>text</a>", "text".a())
        assertEquals("<a href=\"\">text</a>", "text".href())
        assertEquals("<a href=\"https://kotlinlang.org\">Kotlin</a>", "Kotlin".href("https://kotlinlang.org"))
        assertEquals(
            "<a href=\"https://kotlinlang.org\" target=\"_blank\">Kotlin</a>",
            "Kotlin".href("https://kotlinlang.org", attr("target" to "_blank"))
        )
    }
}
