package com.example.data.remote.dto

import com.google.gson.annotations.SerializedName

data class BookResponseDto(
    @SerializedName("items") val items: List<BookItemDto>? = emptyList()
)

data class BookItemDto(
    @SerializedName("id") val id: String,
    @SerializedName("volumeInfo") val volumeInfo: VolumeInfoDto
)

data class VolumeInfoDto(
    @SerializedName("title") val title: String = "",
    @SerializedName("authors") val authors: List<String>? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("imageLinks") val imageLinks: ImageLinksDto? = null,
    @SerializedName("averageRating") val averageRating: Double? = null,
    @SerializedName("pageCount") val pageCount: Int? = null,
    @SerializedName("publishedDate") val publishedDate: String? = null,
    @SerializedName("categories") val categories: List<String>? = null
)

data class ImageLinksDto(
    @SerializedName("thumbnail") val thumbnail: String? = null
)
