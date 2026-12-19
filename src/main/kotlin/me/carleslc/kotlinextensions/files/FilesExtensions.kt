@file:Suppress("NOTHING_TO_INLINE")

package me.carleslc.kotlinextensions.files

import java.io.File

/**
 * Recursively deletes all the contents of this directory, but keeps the directory itself.
 *
 * @throws IllegalStateException if this file is not a directory or it does not exist.
 */
inline fun File.deleteDirContents() {
    if (!isDirectory) throw IllegalStateException()
    walk().filterNot { it.absolutePath == absolutePath }.forEach { it.deleteRecursively() }
}
