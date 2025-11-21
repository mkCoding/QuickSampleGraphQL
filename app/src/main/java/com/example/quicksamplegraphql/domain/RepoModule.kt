package com.example.quicksamplegraphql.domain

import com.example.quicksamplegraphql.data.repository.CountryRepoImpl
import com.example.quicksamplegraphql.domain.repository.CountryRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {
    @Binds
    abstract fun bindCountryRepo(
        impl: CountryRepoImpl
    ): CountryRepo
}
