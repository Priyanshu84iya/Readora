package com.priyanshu.readora.di

import android.content.Context
import androidx.room.Room
import com.priyanshu.readora.data.local.BookDao
import com.priyanshu.readora.data.local.BookmarkDao
import com.priyanshu.readora.data.local.ReadoraDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ReadoraDatabase {
        return Room.databaseBuilder(
            context,
            ReadoraDatabase::class.java,
            ReadoraDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideBookDao(database: ReadoraDatabase): BookDao {
        return database.bookDao()
    }

    @Provides
    @Singleton
    fun provideBookmarkDao(database: ReadoraDatabase): BookmarkDao {
        return database.bookmarkDao()
    }
}
