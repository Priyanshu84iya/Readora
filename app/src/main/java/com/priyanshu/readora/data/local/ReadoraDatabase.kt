package com.priyanshu.readora.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.priyanshu.readora.data.model.Book
import com.priyanshu.readora.data.model.Bookmark

@Database(entities = [Book::class, Bookmark::class], version = 2, exportSchema = false)
abstract class ReadoraDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        const val DATABASE_NAME = "readora_db"
    }
}
