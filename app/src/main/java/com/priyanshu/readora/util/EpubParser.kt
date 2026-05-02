package com.priyanshu.readora.util

import android.content.Context
import android.net.Uri
import nl.siegmann.epublib.domain.Book
import nl.siegmann.epublib.epub.EpubReader
import java.io.File
import java.io.FileInputStream
import java.io.InputStream

object EpubParser {
    fun parseEpub(context: android.content.Context, filePath: String): Book? {
        return try {
            val inputStream: InputStream = if (filePath.startsWith("content://")) {
                context.contentResolver.openInputStream(Uri.parse(filePath)) ?: throw Exception("Could not open URI")
            } else {
                val file = File(filePath)
                if (!file.exists()) return null
                FileInputStream(file)
            }
            EpubReader().readEpub(inputStream)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun getChapterContent(book: Book, index: Int): String {
        return try {
            val resource = book.spine.spineReferences[index].resource
            String(resource.data, charset("UTF-8"))
        } catch (e: Exception) {
            "Error loading chapter: ${e.message}"
        }
    }
}
