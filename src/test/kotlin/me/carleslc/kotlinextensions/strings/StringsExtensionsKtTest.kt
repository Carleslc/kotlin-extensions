package me.carleslc.kotlinextensions.strings

import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import java.util.*

class StringsExtensionsKtTest {

    companion object {
        private lateinit var defaultLocale: Locale

        @BeforeAll
        @JvmStatic
        fun setStandardLocaleFormat() {
            defaultLocale = Locale.getDefault(Locale.Category.FORMAT)
            Locale.setDefault(Locale.Category.FORMAT, Locale.ENGLISH)
        }

        @AfterAll
        @JvmStatic
        fun restoreLocaleFormat() {
            Locale.setDefault(Locale.Category.FORMAT, defaultLocale)
        }
    }

    @Test
    fun toFixedDoubleTest() {
        val expected1 = "0.34"
        val result1 = 0.341.toFixed(2)
        Assertions.assertEquals(expected1, result1)

        val expected2 = "0.34100"
        val result2 = 0.341.toFixed(5)
        Assertions.assertEquals(expected2, result2)

        Assertions.assertEquals("1", 0.5.toFixed(0))
        Assertions.assertEquals("-2.50", (-2.5).toFixed(2))
    }

    @Test
    fun toFixedFloatTest() {
        val expected1 = "0.34"
        val result1 = (0.341f).toFixed(2)
        Assertions.assertEquals(expected1, result1)

        val expected2 = "0.34100"
        val result2 = (0.341f).toFixed(5)
        Assertions.assertEquals(expected2, result2)
    }

    @Test
    fun toStringTransformTest() {
        val expected = "0KOTLIN"
        val result = Pair("kotlin", 0).toStringTransform { it.second.toString() + it.first.uppercase() }
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun `toStringNullableTransformTest for null string`() {
        val expected = "this_string_is_null"
        val input: String? = null
        val result = input.toStringTransform("this_string_is_null") { it.uppercase() }
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun `toStringNullableTransformTest for non-null string`() {
        val expected = "NORMAL"
        val input = "normal"
        val result = input.toStringTransform("this_string_is_null") { it.uppercase() }
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun `toStringNullableTransformTest with default null string`() {
        val input: Int? = null
        Assertions.assertEquals("null", input.toStringTransform { "#$it" })
    }

    @Test
    fun pluralizeTest() {
        Assertions.assertEquals("people", "person".pluralize())
        Assertions.assertEquals("apples", "apple".pluralize())
        Assertions.assertEquals("cars", "car".pluralize())
        Assertions.assertEquals("geese", "goose".pluralize())
        Assertions.assertEquals("octopi", "octopus".pluralize(2))
        Assertions.assertEquals("apples", "apple".pluralize(2))
        Assertions.assertEquals("apple", "apple".pluralize(1))
    }

    @Test
    fun singularizeTest() {
        Assertions.assertEquals("person", "people".singularize())
        Assertions.assertEquals("apple", "apples".singularize())
        Assertions.assertEquals("car", "cars".singularize())
        Assertions.assertEquals("goose", "geese".singularize())
        Assertions.assertEquals("octopi", "octopus".singularize(2))
        Assertions.assertEquals("apples", "apple".singularize(2))
        Assertions.assertEquals("apple", "apples".singularize(1))
    }

    @Test
    fun `pluralize and singularize with count`() {
        // Cases from https://github.com/cesarferreira/kotlin-pluralizer/issues/7 and /issues/9, which were not tested in #11.
        // They are fixed in the kotlin-pluralizer commit used, but not in its 1.0.0 release.
        Assertions.assertEquals("tests", "test".pluralize(2))
        Assertions.assertEquals("tests", "tests".pluralize(2))
        Assertions.assertEquals("person", "person".pluralize(1))
        Assertions.assertEquals("people", "person".pluralize(2))
        Assertions.assertEquals("people", "person".pluralize(0))
        Assertions.assertEquals("person", "person".pluralize(-1))

        Assertions.assertEquals("test", "tests".singularize(1))
        Assertions.assertEquals("person", "people".singularize(1))
        Assertions.assertEquals("person", "person".singularize(1))
        Assertions.assertEquals("people", "person".singularize(2))
    }

    @Test
    fun `pluralize words ending in -ion`() {
        // Cases from https://github.com/cesarferreira/kotlin-pluralizer/issues/4
        Assertions.assertEquals("descriptions", "description".pluralize())
        Assertions.assertEquals("collections", "collection".pluralize())
        Assertions.assertEquals("versions", "version".pluralize())
    }

    @Test
    fun isNotNullOrBlankTest() {
        Assertions.assertFalse(null.isNotNullOrBlank())
        Assertions.assertFalse("".isNotNullOrBlank())
        Assertions.assertFalse(" \t\n".isNotNullOrBlank())
        Assertions.assertTrue("kotlin".isNotNullOrBlank())
    }

    @Test
    fun timesTest() {
        val input = "kotlin"
        val times = 5
        Assertions.assertTrue(times times input == input times times)
        Assertions.assertEquals("", "kotlin" times 0)
        Assertions.assertEquals("-=-=", 2 * "-=")
    }

    @Test
    fun timesIntTest() {
        val input = "kotlin"
        val expected = input.repeat(5)
        val result = 5 times "kotlin"
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun timesStringTest() {
        val input = "kotlin"
        val times = 5
        val expected = input.repeat(times)
        val result = "kotlin" times times
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun splitLines() {
        val input = "Kotlin is\na cross-platform\n\nprogramming language"
        val expected = listOf("Kotlin is", "a cross-platform", "", "programming language")
        Assertions.assertIterableEquals(expected, input.splitLines())
        Assertions.assertIterableEquals(listOf("single line"), "single line".splitLines())
    }

    @Test
    fun wrapTest() {
        val expected = "1000"
        val result = 1000.wrap()
        val result2 = 1000.wrapString()
        Assertions.assertEquals(expected, result)
        Assertions.assertEquals(expected, result2)
        Assertions.assertEquals("null", null.wrap())
    }

    @Test
    fun concatTest() {
        val expected = "javakotlinpythonrust"
        val result = concat("java", "kotlin", "python", "rust")

        Assertions.assertEquals(expected, result)
        Assertions.assertEquals("a1nulltrue", concat("a", 1, null, true))
        Assertions.assertEquals("", concat())
    }

    @Test
    fun joinTest() {
        val expected = "java kotlin python rust"
        val result = join("java", "kotlin", "python", "rust")

        Assertions.assertEquals(expected, result)
    }

    @Test
    fun joinWithTest() {
        val expected = "java0kotlin0python"
        val result = joinWith("0", "java", "kotlin", "python")

        Assertions.assertEquals(expected, result)
        Assertions.assertEquals("a, 1", joinWith(", ", "a", 1))
    }

    @Test
    fun replaceTest() {
        val expected = "this is java, hello from java"
        val input = "this is kotlin, hello from kotlin"
        val result = input.replace(true, Pair("kotlin", "java"))

        Assertions.assertEquals(expected, result)
    }

    @Test
    fun `replace several values`() {
        val input = "Hello NAME, welcome to PLACE"

        Assertions.assertEquals(
            "Hello Ada, welcome to Kotlin",
            input.replace(false, "NAME" to "Ada", "PLACE" to "Kotlin")
        )
        Assertions.assertEquals(
            "Hello NAME, welcome to PLACE",
            input.replace(false, "name" to "Ada", "place" to "Kotlin")
        )
        Assertions.assertEquals(
            "Hello Ada, welcome to Kotlin",
            input.replace(true, "name" to "Ada", "place" to "Kotlin")
        )
    }

    @Test
    fun removeTest() {
        val expected1 = " world"
        val result1 = "hello world".remove("hello")

        val expected2 = "hello "
        val result2 = "hello world".remove("world")

        Assertions.assertEquals(expected1, result1)
        Assertions.assertEquals(expected2, result2)
        Assertions.assertEquals("bnn", "banana".remove("a"))
    }

    @Test
    fun capitalizeFirstCharTest() {
        val result1 = "aa bb cc dd".capitalizeFirstChar()
        val result2 = "aa  bb   cc dd".capitalizeFirstChar()
        val result3 = " aa bb ".capitalizeFirstChar()
        val result4 = " aa   bb ".capitalizeFirstChar()
        val result5 = "aa bb cc dd".capitalizeFirstChar(false)
        val result6 = "aa  bb   cc dd".capitalizeFirstChar(false)
        val result7 = " aa bb ".capitalizeFirstChar(false)
        val result8 = " aa   bb ".capitalizeFirstChar(false)

        Assertions.assertEquals("Aa Bb Cc Dd", result1)
        Assertions.assertEquals("Aa  Bb   Cc Dd", result2)
        Assertions.assertEquals(" Aa Bb ", result3)
        Assertions.assertEquals(" Aa   Bb ", result4)
        Assertions.assertEquals("Aa Bb Cc Dd", result5)
        Assertions.assertEquals("Aa Bb Cc Dd", result6)
        Assertions.assertEquals(" Aa Bb ", result7)
        Assertions.assertEquals(" Aa Bb ", result8)

        Assertions.assertEquals("", "".capitalizeFirstChar())
        Assertions.assertEquals(" ", " ".capitalizeFirstChar())
    }

    @Test
    fun `capitalizeFirstChar with several spaces between words`() {
        // Review of #14: this input failed with NoSuchElementException
        val input = " aa   bb  cc dd "

        Assertions.assertEquals(" Aa   Bb  Cc Dd ", input.capitalizeFirstChar())
        Assertions.assertEquals(" Aa Bb Cc Dd ", input.capitalizeFirstChar(saveSpacing = false))
    }

    @Test
    fun `capitalizeFirstChar lowercases the rest of each word`() {
        Assertions.assertEquals("Hello World", "hELLO WORLD".capitalizeFirstChar())
    }

    @Test
    fun removeNonAlphaTest() {
        val expected = ""
        val input = """()`~!@#%^&*-+=|\{}[];"'<>,.?/_:0123456789"""
        val result = input.removeNonAlpha()
        Assertions.assertEquals(expected, result)
    }

    @Test
    fun `removeNonAlpha keeps letters and single spaces`() {
        Assertions.assertEquals("Hello World", "Hello, World! 123".removeNonAlpha())
        Assertions.assertEquals("a b c", "  a1b--c  ".removeNonAlpha())
    }

    @Test
    fun uniquifyWordsTest() {
        val input = "java kotlin java c++ python python rust"
        val expected = "java kotlin c++ python rust"
        val result = input.uniquifyWords()

        Assertions.assertEquals(expected, result)
        Assertions.assertEquals("a b", "a   b a".uniquifyWords())
    }
}
