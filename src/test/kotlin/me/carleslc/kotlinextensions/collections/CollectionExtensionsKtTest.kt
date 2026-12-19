package me.carleslc.kotlinextensions.collections

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.util.Random

class CollectionExtensionsKtTest {

    @Test
    fun `L and S literals`() {
        Assertions.assertEquals(listOf(1, 2, 3), L[1, 2, 3])
        Assertions.assertEquals(setOf(1, 2, 3), S[1, 2, 2, 3])
    }

    @Test
    fun `isBlankTest for non-blank collection`() {
        val input = listOf(4, 5, 1, 5, 6).isBlank()
        Assertions.assertFalse(input)
    }

    @Test
    fun `isBlankTest for blank collection`() {
        val input: List<Int>? = null
        Assertions.assertTrue(input.isBlank())
        Assertions.assertTrue(emptyList<Int>().isBlank())
    }

    @Test
    fun anyNullTest() {
        val input1 = listOf(1, 2, null, 3, null, 4, 5)
        val input2 = listOf(1, 2, 3)
        val input3 = listOf<Int?>(null)
        val input4 = listOf<Int>()
        Assertions.assertTrue(input1.anyNull())
        Assertions.assertFalse(input2.anyNull())
        Assertions.assertTrue(input3.anyNull())
        Assertions.assertFalse(input4.anyNull())
    }

    @Test
    fun allNullTest() {
        val input1 = listOf(1, 2, 3)
        val input2 = listOf<Int?>(null, null, null)
        val input3 = listOf(1, null, 2, null)
        Assertions.assertFalse(input1.allNull())
        Assertions.assertTrue(input2.allNull())
        Assertions.assertFalse(input3.allNull())
    }

    @Test
    fun countNulls() {
        val input1 = listOf(null)
        val input2 = listOf(null, null, null)
        val input3 = listOf<Int?>()
        Assertions.assertEquals(1, input1.countNulls())
        Assertions.assertEquals(3, input2.countNulls())
        Assertions.assertEquals(0, input3.countNulls())
    }

    @Test
    fun countNonNulls() {
        val input1 = listOf(null, 1, 2, null, 3)
        val input2 = listOf(1, 2, 3, 4)
        val input3 = listOf(null, null, null)
        val input4 = listOf<Int?>()
        Assertions.assertEquals(3, input1.countNonNulls())
        Assertions.assertEquals(4, input2.countNonNulls())
        Assertions.assertEquals(0, input3.countNonNulls())
        Assertions.assertEquals(0, input4.countNonNulls())
    }

    @Test
    fun trimNulls() {
        val input1 = listOf(1, null, 2, null, 3, null)
        val expected1 = listOf(1, 2, 3)
        Assertions.assertIterableEquals(expected1, input1.trimNulls())

        val input2 = listOf(null, null, null)
        val expected2 = emptyList<Int>()
        Assertions.assertIterableEquals(expected2, input2.trimNulls())

        val input3 = listOf(1, 2, 3)
        val expected3 = listOf(1, 2, 3)
        Assertions.assertIterableEquals(expected3, input3.trimNulls())

        val input4 = emptyList<Int>()
        val expected4 = emptyList<Int>()
        Assertions.assertIterableEquals(expected4, input4.trimNulls())
    }

    @Test
    fun trimNullsToMutableListTest() {
        val input = listOf(1, null, 2, null)
        val result = input.trimNullsToMutableList()
        val expected = listOf(1, 2)
        Assertions.assertInstanceOf(MutableList::class.java, result)
        Assertions.assertIterableEquals(expected, result)
    }

    @Test
    fun `trim removes nulls and blank strings`() {
        val input = listOf("a", null, " ", "", "b", "\t")

        Assertions.assertEquals(listOf("a", "b"), input.trim())

        val mutable = input.trimToMutableList()
        mutable.add("c")
        Assertions.assertEquals(listOf("a", "b", "c"), mutable)
    }

    @Test
    fun `combine builds the cartesian product`() {
        val numbers = listOf(1, 2)
        val letters = listOf("a", "b")

        Assertions.assertEquals(listOf(1 to "a", 1 to "b", 2 to "a", 2 to "b"), numbers.combine(letters))
        Assertions.assertEquals(listOf("1a", "1b", "2a", "2b"), numbers.combine(letters) { n, l -> "$n$l" })
        Assertions.assertEquals(emptyList<Pair<Int, String>>(), numbers.combine(emptyList<String>()))

        val mutable = numbers.combineToMutableList(letters)
        mutable.clear()
        Assertions.assertTrue(mutable.isEmpty())
        Assertions.assertEquals(listOf(2, 3, 3, 4), numbers.combineToMutableList(numbers) { a, b -> a + b })
    }

    @Test
    fun `mapToMutableList and flatMapToMutableList`() {
        val mapped = listOf(1, 2, 3).mapToMutableList { it * 2 }
        mapped += 8
        Assertions.assertEquals(listOf(2, 4, 6, 8), mapped)

        val flatMapped = listOf(1, 2).flatMapToMutableList { listOf(it, it) }
        flatMapped += 3
        Assertions.assertEquals(listOf(1, 1, 2, 2, 3), flatMapped)
    }

    @Test
    fun timesToListOf() {
        Assertions.assertEquals(listOf(0, 1, 4), 3.timesToListOf { it * it })
        Assertions.assertEquals(emptyList<Int>(), 0.timesToListOf { it })

        val mutable = 2.timesToMutableListOf { "x$it" }
        mutable += "y"
        Assertions.assertEquals(listOf("x0", "x1", "y"), mutable)
    }

    @Test
    fun `swap exchanges elements in place`() {
        val list = mutableListOf(1, 2, 3)
        val result = list.swap(0, 2)

        Assertions.assertSame(list, result)
        Assertions.assertEquals(listOf(3, 2, 1), list)
    }

    @Test
    fun `swapped returns a new list`() {
        val list = listOf(1, 2, 3)

        Assertions.assertEquals(listOf(1, 3, 2), list.swapped(1, 2))
        Assertions.assertEquals(listOf(1, 2, 3), list)
    }

    @Test
    fun getRandom() {
        val list = listOf(1, 2, 3)

        repeat(20) { Assertions.assertTrue(list.getRandom() in list) }
        Assertions.assertEquals(list.getRandom(Random(7)), list.getRandom(Random(7)))
    }

    @Test
    fun `random lists`() {
        Assertions.assertEquals(5, randomIntList(5).size)
        Assertions.assertEquals(randomIntList(5, Random(1)), randomIntList(5, Random(1)))
        Assertions.assertTrue(randomIntList(100, 10).all { it in 0 until 10 })
        Assertions.assertTrue(randomFloatList(100).all { it >= 0f && it < 1f })
        Assertions.assertTrue(randomDoubleList(100).all { it >= 0.0 && it < 1.0 })
        Assertions.assertEquals(10, randomBooleanList(10).size)
        Assertions.assertEquals(emptyList<Int>(), randomIntList(0))
    }

    @Test
    fun encapsulate() {
        Assertions.assertEquals(listOf(listOf(1), listOf(2)), listOf(1, 2).encapsulate())

        val mutable = listOf(1, 2).encapsulateToMutableList()
        mutable[0] += 3
        Assertions.assertEquals(listOf(listOf(1, 3), listOf(2)), mutable)
    }

    @Test
    fun concat() {
        val lists = listOf(listOf(1, 2), listOf(3), emptyList())

        Assertions.assertEquals(listOf(1, 2, 3), lists.concat())
        Assertions.assertEquals(emptyList<Int>(), emptyList<List<Int>>().concat())

        val mutable = lists.concatToMutableList()
        mutable += 4
        Assertions.assertEquals(listOf(1, 2, 3, 4), mutable)
    }

    @Test
    fun `init returns all elements but the last`() {
        Assertions.assertEquals(listOf(1, 2), listOf(1, 2, 3).init())
        Assertions.assertEquals(emptyList<Int>(), listOf(1).init())
    }

    @Test
    fun halves() {
        val odd = listOf(1, 2, 3, 4, 5)

        Assertions.assertEquals(2, odd.half)
        Assertions.assertEquals(listOf(1, 2), odd.firstHalf())
        Assertions.assertEquals(listOf(3, 4, 5), odd.secondHalf())

        val even = setOf(1, 2, 3, 4)
        Assertions.assertEquals(listOf(1, 2), even.firstHalf())
        Assertions.assertEquals(listOf(3, 4), even.secondHalf())
    }

    @Test
    fun split() {
        val list = listOf(1, 2, 3, 4, 5)

        Assertions.assertEquals(listOf(1) to listOf(2, 3, 4, 5), list.split(1))
        Assertions.assertEquals(listOf(1, 2) to listOf(3, 4, 5), list.split())
        Assertions.assertEquals(emptyList<Int>() to emptyList<Int>(), emptyList<Int>().split())
    }

    @Test
    fun `uniqueRandoms returns distinct numbers inside the range`() {
        val range = 1L..1000L
        val randoms = uniqueRandoms(100, range)

        Assertions.assertEquals(100, randoms.size)
        Assertions.assertTrue(randoms.all { it in range })
        Assertions.assertEquals(5, uniqueRandoms(5).size)
        Assertions.assertTrue(uniqueRandoms(0, range).isEmpty())
    }

    @Test
    fun `uniqueRandoms can exhaust the whole range`() {
        Assertions.assertEquals((1L..10L).toSet(), uniqueRandoms(10, 1L..10L))
        Assertions.assertEquals((-5L..5L).toSet(), uniqueRandoms(11, -5L..5L))
    }

    /**
     * Every number of the range must have the same probability to be chosen (review of #12).
     *
     * With [runs] runs each number is expected `runs * n / range.size` times,
     * the accepted margin is more than 7 standard deviations, so a correct algorithm should never fail.
     */
    private fun assertUniformUniqueRandoms(n: Int, range: LongRange, runs: Int) {
        val counts = LongArray(range.count())

        repeat(runs) {
            uniqueRandoms(n, range).forEach { counts[(it - range.first).toInt()]++ }
        }

        val expected = runs.toDouble() * n / counts.size
        val margin = expected / 2
        counts.forEachIndexed { index, count ->
            Assertions.assertTrue(count in (expected - margin).toLong()..(expected + margin).toLong()) {
                "${range.first + index} was chosen $count times, expected around $expected"
            }
        }
    }

    @Test
    fun `uniqueRandoms is uniform when picking less than half of the range`() {
        assertUniformUniqueRandoms(10, 1L..100L, 2000)
    }

    @Test
    fun `uniqueRandoms is uniform when picking more than half of the range`() {
        assertUniformUniqueRandoms(60, 1L..100L, 1000)
    }

    @Test
    fun `uniqueRandoms are not sorted`() {
        val runs = List(20) { uniqueRandoms(10, 1L..1000L).toList() }

        Assertions.assertTrue(runs.any { it != it.sorted() })
    }

    @Test
    fun `uniqueRandoms fails if the range is too small`() {
        Assertions.assertThrows(IllegalArgumentException::class.java) {
            uniqueRandoms(11, 1L..10L)
        }
    }
}
