package com.example.data.remote.mapper

import com.example.data.remote.dto.BookItemDto
import com.example.domain.model.Book

fun BookItemDto.toDomain(): Book = Book(
    id = id,
    title = volumeInfo.title,
    authors = volumeInfo.authors ?: emptyList(),
    description = volumeInfo.description ?: "",
    thumbnailUrl = volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"),
    averageRating = volumeInfo.averageRating,
    pageCount = volumeInfo.pageCount,
    publishedDate = volumeInfo.publishedDate,
    categories = volumeInfo.categories ?: emptyList()
)
