package com.example.data.repository

import com.example.data.remote.api.BookApiService
import com.example.data.remote.mapper.toDomain
import com.example.domain.model.Book
import com.example.domain.model.Result
import com.example.domain.repository.IBookRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Пункт 3: Реализация репозитория в Data слое.
 *
 * Реализует IBookRepository из :domain — это инверсия зависимостей:
 * Domain определяет контракт, Data его выполняет.
 *
 * @Inject constructor — Hilt создаёт экземпляр автоматически.
 */
@Singleton
class BookRepositoryImpl @Inject constructor(
    private val apiService: BookApiService
) : IBookRepository {

    // Простой in-memory кэш избранных (в реальном проекте — Room)
    private val favorites = mutableSetOf<String>()

    override suspend fun getBooks(query: String): Result<List<Book>> {
        return try {
            val response = apiService.getBooks(query)
            val books = response.items?.map { it.toDomain() } ?: emptyList()
            Result.Success(books)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error", e)
        }
    }

    override suspend fun getBookById(id: String): Result<Book> {
        return try {
            val dto = apiService.getBookById(id)
            Result.Success(dto.toDomain())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error", e)
        }
    }

    override suspend fun getFavoriteBooks(): Result<List<Book>> {
        // В реальном приложении — Room запрос
        return Result.Success(emptyList())
    }

    override suspend fun toggleFavorite(book: Book): Result<Unit> {
        return try {
            if (favorites.contains(book.id)) favorites.remove(book.id)
            else favorites.add(book.id)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error", e)
        }
    }

    override suspend fun isFavorite(bookId: String): Boolean = favorites.contains(bookId)
}
