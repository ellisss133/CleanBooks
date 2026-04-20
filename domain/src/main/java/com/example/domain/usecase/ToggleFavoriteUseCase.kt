package com.example.domain.usecase

import com.example.domain.model.Book
import com.example.domain.model.Result
import com.example.domain.repository.IBookRepository

class ToggleFavoriteUseCase(
    private val bookRepository: IBookRepository
) {
    suspend operator fun invoke(book: Book): Result<Unit> {
        return bookRepository.toggleFavorite(book)
    }
}
