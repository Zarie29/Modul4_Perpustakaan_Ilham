package com.ilham.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilham.perpustakaanmini.data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibraryViewModel : ViewModel() {

    private val repository = BookRepository()

    private val _uiState = MutableStateFlow(
        LibraryUiState(
            books = repository.getAllBooks()
        )
    )

    val uiState: StateFlow<LibraryUiState> =
        _uiState.asStateFlow()

    // Mengubah kata kunci pencarian
    fun updateSearchQuery(query: String) {
        _uiState.update { current ->
            current.copy(searchQuery = query)
        }
    }

    // Menambah atau menghapus buku dari favorit
    fun toggleFavorite(bookId: String) {
        _uiState.update { current ->

            val nextIds =
                if (bookId in current.favoriteIds) {
                    current.favoriteIds - bookId
                } else {
                    current.favoriteIds + bookId
                }

            current.copy(favoriteIds = nextIds)
        }
    }

    // Mengaktifkan dan menonaktifkan filter stok
    fun toggleAvailableFilter() {
        _uiState.update { current ->
            current.copy(
                onlyAvailable = !current.onlyAvailable
            )
        }
    }
}