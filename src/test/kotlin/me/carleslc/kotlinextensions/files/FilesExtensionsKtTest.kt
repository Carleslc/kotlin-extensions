package me.carleslc.kotlinextensions.files

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File

class FilesExtensionsKtTest {

    @Test
    fun `deleteDirContents deletes everything inside but keeps the directory`(@TempDir dir: File) {
        File(dir, "a.txt").writeText("a")
        File(dir, "sub/nested").mkdirs()
        File(dir, "sub/nested/b.txt").writeText("b")
        File(dir, "empty").mkdir()

        dir.deleteDirContents()

        assertTrue(dir.isDirectory)
        assertArrayEquals(emptyArray<File>(), dir.listFiles())
    }

    @Test
    fun `deleteDirContents on an empty directory does nothing`(@TempDir dir: File) {
        dir.deleteDirContents()

        assertTrue(dir.isDirectory)
    }

    @Test
    fun `deleteDirContents fails for files`(@TempDir dir: File) {
        val file = File(dir, "file.txt").apply { writeText("content") }

        assertThrows(IllegalStateException::class.java) { file.deleteDirContents() }
        assertEquals("content", file.readText())
    }

    @Test
    fun `deleteDirContents fails for missing files`(@TempDir dir: File) {
        assertThrows(IllegalStateException::class.java) { File(dir, "missing").deleteDirContents() }
    }
}
