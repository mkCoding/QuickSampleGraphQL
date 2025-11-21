package com.example.quicksamplegraphql.domain

import com.example.quicksamplegraphql.domain.repository.CountryRepo
import com.example.quicksamplegraphql.domain.usecase.GetContinentsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    fun provideGetContinentsUseCase(repo: CountryRepo): GetContinentsUseCase {
        return GetContinentsUseCase(repo)
    }
}
