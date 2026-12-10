package com.alisia.perpustakaanmini.viewmodel

import com.alisia.perpustakaanmini.model.Book

/** Satu representasi state yang diperlukan antarmuka. */

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val matchesSearch =
                book.title.contains(searchQuery, ignoreCase = true) ||
                        book.author.contains(searchQuery, ignoreCase = true)

            val matchesStock =
                !onlyAvailable || book.stock > 0

            matchesSearch && matchesStock
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
