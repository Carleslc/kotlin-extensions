package me.carleslc.kotlinextensions.arrays

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.Random

class ArrayExtensionsKtTest {

    @Test
    fun `A literal creates an array with the given elements`() {
        assertArrayEquals(arrayOf(1, 2, 3), A[1, 2, 3])
        assertArrayEquals(arrayOf("a"), A["a"])
    }

    @Test
    fun timesToArrayOf() {
        assertArrayEquals(arrayOf(0, 2, 4), 3.timesToArrayOf { it * 2 })
        assertEquals(0, 0.timesToArrayOf { it }.size)
    }

    @Test
    fun isBlank() {
        val nullArray: Array<Int>? = null
        assertTrue(nullArray.isBlank())
        assertTrue(emptyArray<Int>().isBlank())
        assertFalse(arrayOf(1).isBlank())
    }

    @Test
    fun `anyNull and allNull`() {
        assertTrue(arrayOf(1, null, 3).anyNull())
        assertFalse(arrayOf<Int?>(1, 2, 3).anyNull())
        assertFalse(emptyArray<Int?>().anyNull())

        assertTrue(arrayOf<Int?>(null, null).allNull())
        assertFalse(arrayOf(1, null).allNull())
        assertTrue(emptyArray<Int?>().allNull())
    }

    @Test
    fun `anyNull and allNull for 2D arrays`() {
        val someNulls = arrayOf(arrayOf<Int?>(1, 2), arrayOf<Int?>(3, null))
        val onlyNulls = arrayOf(arrayOf<Int?>(null), arrayOf<Int?>(null, null))
        val noNulls = arrayOf(arrayOf<Int?>(1), arrayOf<Int?>(2, 3))

        assertTrue(someNulls.anyNull())
        assertFalse(someNulls.allNull())
        assertTrue(onlyNulls.anyNull())
        assertTrue(onlyNulls.allNull())
        assertFalse(noNulls.anyNull())
    }

    @Test
    fun `anyInner and allInner`() {
        val matrix = arrayOf(arrayOf(1, 2), arrayOf(3, 4))

        assertTrue(matrix.anyInner { it > 3 })
        assertFalse(matrix.anyInner { it > 4 })
        assertTrue(matrix.allInner { it > 0 })
        assertFalse(matrix.allInner { it > 1 })
    }

    @Test
    fun half() {
        assertEquals(2, arrayOf(1, 2, 3, 4, 5).half)
        assertEquals(2, arrayOf(1, 2, 3, 4).half)
        assertEquals(0, emptyArray<Int>().half)
    }

    @Test
    fun `swap exchanges two elements in place`() {
        val array = arrayOf(1, 2, 3)
        val result = array.swap(0, 2)

        assertSame(array, result)
        assertArrayEquals(arrayOf(3, 2, 1), array)
    }

    @Test
    fun getRandom() {
        val array = arrayOf(1, 2, 3)

        repeat(20) { assertTrue(array.getRandom() in array) }
        assertEquals(array.getRandom(Random(42)), array.getRandom(Random(42)))
        assertEquals(7, arrayOf(7).getRandom())
    }

    @Test
    fun `shuffle keeps the same elements in place`() {
        val array = Array(20) { it }
        val result = array.shuffle(Random(42))

        assertSame(array, result)
        assertArrayEquals(Array(20) { it }, array.sortedArray())
        assertArrayEquals(Array(20) { it }.shuffle(Random(42)), array)
    }

    @Test
    fun array2dOf() {
        assertEquals(0, array2dOf<Int>().size)

        val array = array2dOf(arrayOf(1, 2), arrayOf(3))
        assertEquals(2, array.size)
        assertArrayEquals(arrayOf(1, 2), array[0])
        assertArrayEquals(arrayOf(3), array[1])
    }

    @Test
    fun `array2d builds jagged arrays`() {
        val array = array2d(3) { row -> Array(row + 1) { row } }

        assertArrayEquals(arrayOf(0), array[0])
        assertArrayEquals(arrayOf(1, 1), array[1])
        assertArrayEquals(arrayOf(2, 2, 2), array[2])
    }

    @Test
    fun matrix() {
        val matrix = matrix(2, 3) { row, col -> row * 3 + col }

        assertArrayEquals(arrayOf(0, 1, 2), matrix[0])
        assertArrayEquals(arrayOf(3, 4, 5), matrix[1])
    }

    @Test
    fun matrixOf() {
        val matrix = matrixOf(2, 2, "x")

        assertTrue(matrix.allInner { it == "x" })
        assertEquals(4, matrix.totalSize)
    }

    @Test
    fun matrixOfNulls() {
        val matrix = matrixOfNulls<Int>(2, 3)

        assertEquals(2, matrix.rowSize)
        assertEquals(3, matrix.columnSize)
        assertTrue(matrix.allNull())
    }

    @Test
    fun `copy is independent of the original`() {
        val original = matrix(2, 2) { row, col -> row + col }
        val copy = original.copy()

        copy[0][0] = 9

        assertEquals(0, original[0][0])
        assertNotSame(original[0], copy[0])
        assertArrayEquals(original[1], copy[1])
    }

    @Test
    fun `matrix dimensions`() {
        val matrix = matrixOf(2, 3, 0)

        assertEquals(0..1, matrix.rows)
        assertEquals(0..2, matrix.columns)
        assertEquals(1, matrix.lastRowIndex)
        assertEquals(2, matrix.lastColumnIndex)
        assertEquals(2, matrix.rowSize)
        assertEquals(3, matrix.columnSize)
        assertEquals(6, matrix.totalSize)
    }

    @Test
    fun `empty matrix dimensions`() {
        val matrix = array2dOf<Int>()

        assertTrue(matrix.rows.isEmpty())
        assertTrue(matrix.columns.isEmpty())
        assertEquals(-1, matrix.lastRowIndex)
        assertEquals(-1, matrix.lastColumnIndex)
        assertEquals(0, matrix.rowSize)
        assertEquals(0, matrix.columnSize)
        assertEquals(0, matrix.totalSize)
    }

    @Test
    fun `totalSize of a jagged array`() {
        assertEquals(6, array2d(3) { row -> Array(row + 1) { 0 } }.totalSize)
    }
}
