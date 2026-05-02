package com.priyanshu.readora.data.repository

import com.priyanshu.readora.data.local.BookDao
import com.priyanshu.readora.data.local.BookmarkDao
import com.priyanshu.readora.data.model.Book
import com.priyanshu.readora.data.model.Bookmark
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookRepository @Inject constructor(
    private val bookDao: BookDao,
    private val bookmarkDao: BookmarkDao
) {
    fun getAllBooks(): Flow<List<Book>> = bookDao.getAllBooks()

    suspend fun getBookById(id: Long): Book? = bookDao.getBookById(id)

    suspend fun insertBook(book: Book) = bookDao.insertBook(book)

    suspend fun deleteBook(book: Book) = bookDao.deleteBook(book)

    suspend fun updateBook(book: Book) = bookDao.updateBook(book)

    fun getFavoriteBooks(): Flow<List<Book>> = bookDao.getFavoriteBooks()

    fun getBookmarksForBook(bookId: Long): Flow<List<Bookmark>> = bookmarkDao.getBookmarksForBook(bookId)

    suspend fun insertBookmark(bookmark: Bookmark) = bookmarkDao.insertBookmark(bookmark)

    suspend fun deleteBookmark(bookmark: Bookmark) = bookmarkDao.deleteBookmark(bookmark)
}
