package com.priyanshu.readora.util

import android.content.Context
import android.net.Uri
import com.rtfparserkit.parser.RtfListenerAdaptor
import com.rtfparserkit.parser.RtfStreamSource
import com.rtfparserkit.parser.standard.StandardRtfParser
import java.io.File
import java.io.FileInputStream
import java.io.InputStream

object RtfParser {
    fun parseRtf(context: Context, filePath: String): String {
        return try {
            val inputStream: InputStream = if (filePath.startsWith("content://")) {
                context.contentResolver.openInputStream(Uri.parse(filePath)) ?: throw Exception("Could not open URI")
            } else {
                val file = File(filePath)
                if (!file.exists()) return "File not found"
                FileInputStream(file)
            }
            val parser = StandardRtfParser()
            val listener = TextExtractingListener()
            parser.parse(RtfStreamSource(inputStream), listener)
            listener.getText()
        } catch (e: Exception) {
            "Error parsing RTF: ${e.message}"
        }
    }
}

class TextExtractingListener : RtfListenerAdaptor() {
    private val buffer = StringBuilder()

    fun getText() = buffer.toString()

    override fun processString(text: String) {
        buffer.append(text)
    }
}
