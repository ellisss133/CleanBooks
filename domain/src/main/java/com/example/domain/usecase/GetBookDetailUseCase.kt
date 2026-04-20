package com.example.domain.usecase

import com.example.domain.model.Book
import com.example.domain.model.Result
import com.example.domain.repository.IBookRepository

class GetBookDetailUseCase(
    private val bookRepository: IBookRepository
) {
    suspend operator fun invoke(bookId: String): Result<Book> {
        if (bookId.isBlank()) {
            return Result.Error("Book ID cannot be empty")
        }
        return bookRepository.getBookById(bookId)
    }
}
