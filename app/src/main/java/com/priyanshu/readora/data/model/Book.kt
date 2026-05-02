package com.priyanshu.readora.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val author: String,
    val filePath: String,
    val format: String, // PDF, EPUB, etc.
    val coverPath: String? = null,
    val progress: Float = 0f, // 0.0 to 1.0
    val lastRead: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)
