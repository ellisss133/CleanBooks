package com.example.data.remote.api

import com.example.data.remote.dto.BookItemDto
import com.example.data.remote.dto.BookResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApiService {

    @GET("volumes")
    suspend fun getBooks(
        @Query("q") query: String
    ): BookResponseDto

    @GET("volumes/{id}")
    suspend fun getBookById(
        @Path("id") id: String
    ): BookItemDto
}
