package com.example.domain.usecase

import com.example.domain.model.Book
import com.example.domain.model.Result
import com.example.domain.repository.IBookRepository

class GetBooksUseCase(
    private val bookRepository: IBookRepository
) {
    suspend operator fun invoke(query: String = "subject:fiction"): Result<List<Book>> {
        // пустой запрос заменяется дефолтным
        val sanitizedQuery = query.trim().ifEmpty { "subject:fiction" }
        return bookRepository.getBooks(sanitizedQuery)
    }
}
