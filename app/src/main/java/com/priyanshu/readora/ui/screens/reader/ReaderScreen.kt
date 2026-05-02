package com.priyanshu.readora.ui.screens.reader

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.priyanshu.readora.ui.components.PageFlipContainer
import com.priyanshu.readora.ui.components.PdfReader
import com.priyanshu.readora.ui.components.VideoPlayer
import com.priyanshu.readora.util.EpubParser
import com.priyanshu.readora.util.RtfParser
import com.priyanshu.readora.util.TxtParser
import com.priyanshu.readora.data.model.Bookmark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    viewModel: ReaderViewModel,
    onBack: () -> Unit
) {
    val book by viewModel.book.collectAsState()
    val bookmarks by viewModel.bookmarks.collectAsState()
    val currentPage by viewModel.currentPage.collectAsState()
    var showBookmarksDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val isBookmarked = bookmarks.any { it.page == currentPage }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(book?.title ?: "Reading...") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        if (isBookmarked) {
                            bookmarks.find { it.page == currentPage }?.let { viewModel.deleteBookmark(it) }
                        } else {
                            viewModel.addBookmark(currentPage, "Bookmark at page $currentPage")
                        }
                    }) {
                        Icon(
                            if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = "Bookmark"
                        )
                    }
                    IconButton(onClick = { showBookmarksDialog = true }) {
                        Icon(Icons.Rounded.Bookmarks, contentDescription = "Bookmarks List")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.9f)
                )
            )
        }
    ) { paddingValues ->
        if (showBookmarksDialog) {
            BookmarksDialog(
                bookmarks = bookmarks,
                onDismiss = { showBookmarksDialog = false },
                onBookmarkClick = { bookmark ->
                    // Navigate to page logic here
                    showBookmarksDialog = false
                }
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .consumeWindowInsets(paddingValues)
        ) {
            book?.let { currentBook ->
                if (currentBook.format == "MP4" || currentBook.format == "MKV") {
                    VideoPlayer(filePath = currentBook.filePath)
                } else {
                    PageFlipContainer { page ->
                        viewModel.updateProgress(page, 100)
                        
                        val content = remember(currentBook, page) {
                            when (currentBook.format) {
                                "PDF" -> null
                                "EPUB" -> {
                                    val epubBook = EpubParser.parseEpub(context, currentBook.filePath)
                                    epubBook?.let { EpubParser.getChapterContent(it, page) } ?: "Content not available"
                                }
                                "RTF" -> RtfParser.parseRtf(context, currentBook.filePath)
                                "TXT" -> TxtParser.parseTxt(context, currentBook.filePath)
                                else -> "Unsupported format"
                            }
                        }

                        if (currentBook.format == "PDF" && currentBook.filePath.startsWith("/")) {
                            PdfReader(filePath = currentBook.filePath, pageIndex = page)
                        } else {
                            ReaderPageContent(
                                page = page,
                                title = currentBook.title,
                                format = currentBook.format,
                                content = content ?: ""
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookmarksDialog(
    bookmarks: List<Bookmark>,
    onDismiss: () -> Unit,
    onBookmarkClick: (Bookmark) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Bookmarks") },
        text = {
            if (bookmarks.isEmpty()) {
                Text("No bookmarks yet.")
            } else {
                LazyColumn {
                    items(bookmarks) { bookmark ->
                        ListItem(
                            headlineContent = { Text(bookmark.title) },
                            supportingContent = { Text("Page ${bookmark.page}") },
                            modifier = Modifier.clickable { onBookmarkClick(bookmark) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}

@Composable
fun ReaderPageContent(page: Int, title: String, format: String, content: String) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Page $page of $title",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Start,
                modifier = Modifier.verticalScroll(rememberScrollState())
            )
        }
    }
}
