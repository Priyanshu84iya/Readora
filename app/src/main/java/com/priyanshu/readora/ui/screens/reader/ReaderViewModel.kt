package com.priyanshu.readora.ui.screens.reader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.priyanshu.readora.data.model.Book
import com.priyanshu.readora.data.model.Bookmark
import com.priyanshu.readora.data.repository.BookRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ReaderViewModel.Factory::class)
class ReaderViewModel @AssistedInject constructor(
    @Assisted private val bookId: Long,
    private val repository: BookRepository
) : ViewModel() {

    private val _book = MutableStateFlow<Book?>(null)
    val book = _book.asStateFlow()

    private val _currentPage = MutableStateFlow(0)
    val currentPage = _currentPage.asStateFlow()

    val bookmarks: StateFlow<List<Bookmark>> = repository.getBookmarksForBook(bookId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadBook()
    }

    private fun loadBook() {
        viewModelScope.launch {
            val bookData = repository.getBookById(bookId)
            _book.value = bookData
            _currentPage.value = (bookData?.progress ?: 0f).toInt() // Placeholder logic
        }
    }

    fun updateProgress(page: Int, totalPages: Int) {
        _currentPage.value = page
        viewModelScope.launch {
            _book.value?.let { currentBook ->
                val progress = if (totalPages > 0) page.toFloat() / totalPages else 0f
                repository.updateBook(currentBook.copy(progress = progress, lastRead = System.currentTimeMillis()))
            }
        }
    }

    fun addBookmark(page: Int, title: String) {
        viewModelScope.launch {
            repository.insertBookmark(Bookmark(bookId = bookId, page = page, title = title))
        }
    }

    fun deleteBookmark(bookmark: Bookmark) {
        viewModelScope.launch {
            repository.deleteBookmark(bookmark)
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(bookId: Long): ReaderViewModel
    }
}
