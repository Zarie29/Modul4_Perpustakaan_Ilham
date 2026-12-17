package com.ilham.perpustakaanmini.data

import com.ilham.perpustakaanmini.model.Book

class BookRepository {

    fun getAllBooks(): List<Book> {
        return sampleBooks
    }
}