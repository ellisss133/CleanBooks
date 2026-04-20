package com.example.domain.model

data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val description: String,
    val thumbnailUrl: String?,
    val averageRating: Double?,
    val pageCount: Int?,
    val publishedDate: String?,
    val categories: List<String>
)
