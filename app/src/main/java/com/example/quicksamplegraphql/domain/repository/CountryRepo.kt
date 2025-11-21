package com.example.quicksamplegraphql.domain.repository

import com.example.graphqlpractice.ContinentFetchingQuery

interface CountryRepo{
    suspend fun getContinents(): Result<ContinentFetchingQuery.Data>
}