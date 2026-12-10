package com.alisia.perpustakaanmini.data

import com.alisia.perpustakaanmini.model.Book
/** Repository sementara: data masih berasal dari memori, belum menggunakan DB Room maupun API. */
class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}