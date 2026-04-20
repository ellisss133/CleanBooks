package com.example.presentation.di

import com.example.domain.repository.IBookRepository
import com.example.domain.usecase.GetBookDetailUseCase
import com.example.domain.usecase.GetBooksUseCase
import com.example.domain.usecase.GetFavoriteBooksUseCase
import com.example.domain.usecase.ToggleFavoriteUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    @Singleton
    fun provideGetBooksUseCase(repository: IBookRepository): GetBooksUseCase =
        GetBooksUseCase(repository)

    @Provides
    @Singleton
    fun provideGetBookDetailUseCase(repository: IBookRepository): GetBookDetailUseCase =
        GetBookDetailUseCase(repository)

    @Provides
    @Singleton
    fun provideToggleFavoriteUseCase(repository: IBookRepository): ToggleFavoriteUseCase =
        ToggleFavoriteUseCase(repository)

    @Provides
    @Singleton
    fun provideGetFavoriteBooksUseCase(repository: IBookRepository): GetFavoriteBooksUseCase =
        GetFavoriteBooksUseCase(repository)
}
