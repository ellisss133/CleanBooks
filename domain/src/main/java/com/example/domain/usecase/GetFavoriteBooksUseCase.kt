package com.example.domain.usecase

import com.example.domain.model.Book
import com.example.domain.model.Result
import com.example.domain.repository.IBookRepository

class GetFavoriteBooksUseCase(
    private val bookRepository: IBookRepository
) {
    suspend operator fun invoke(): Result<List<Book>> {
        return bookRepository.getFavoriteBooks()
    }
}
