package com.priyanshu.readora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.priyanshu.readora.ui.navigation.Destination
import com.priyanshu.readora.ui.screens.library.LibraryScreen
import com.priyanshu.readora.ui.screens.library.LibraryViewModel
import com.priyanshu.readora.ui.screens.reader.ReaderScreen
import com.priyanshu.readora.ui.screens.reader.ReaderViewModel
import com.priyanshu.readora.ui.screens.splash.SplashScreen
import com.priyanshu.readora.ui.theme.ReadoraTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReadoraTheme {
                ReadoraApp()
            }
        }
    }
}

@Composable
fun ReadoraApp() {
    val backStack = remember { mutableStateListOf<Destination>(Destination.Splash) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Destination.Splash> {
                    SplashScreen(onSplashFinished = {
                        backStack.removeLastOrNull()
                        backStack.add(Destination.Library)
                    })
                }
                entry<Destination.Library> {
                    val viewModel: LibraryViewModel = hiltViewModel()
                    LibraryScreen(
                        viewModel = viewModel,
                        onBookClick = { book ->
                            backStack.add(Destination.Reader(book.id))
                        }
                    )
                }
                entry<Destination.Reader> { key ->
                    val viewModel = hiltViewModel<ReaderViewModel, ReaderViewModel.Factory>(
                        creationCallback = { factory -> factory.create(key.bookId) }
                    )
                    ReaderScreen(
                        viewModel = viewModel,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}
