package com.example.domain.repository

import com.example.domain.model.Book
import com.example.domain.model.Result

interface IBookRepository {

    suspend fun getBooks(query: String): Result<List<Book>>

    suspend fun getBookById(id: String): Result<Book>

    suspend fun getFavoriteBooks(): Result<List<Book>>

    suspend fun toggleFavorite(book: Book): Result<Unit>

    suspend fun isFavorite(bookId: String): Boolean
}
