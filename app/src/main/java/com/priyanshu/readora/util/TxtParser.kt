package com.priyanshu.readora.util

import android.content.Context
import android.net.Uri
import java.io.File

object TxtParser {
    fun parseTxt(context: Context, filePath: String): String {
        return try {
            if (filePath.startsWith("content://")) {
                context.contentResolver.openInputStream(Uri.parse(filePath))?.bufferedReader()?.use { it.readText() } ?: "Could not open URI"
            } else if (!filePath.contains("/")) {
                // Try assets
                context.assets.open(filePath).bufferedReader().use { it.readText() }
            } else {
                val file = File(filePath)
                if (!file.exists()) return "File not found: $filePath"
                file.readText()
            }
        } catch (e: Exception) {
            "Error reading TXT: ${e.message}"
        }
    }
}
