package com.example.quicksamplegraphql.data.repository

import com.apollographql.apollo3.ApolloClient
import com.example.graphqlpractice.ContinentFetchingQuery
import com.example.quicksamplegraphql.domain.repository.CountryRepo
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountryRepoImpl @Inject constructor(
    private val apolloClient: ApolloClient
) : CountryRepo {

    override suspend fun getContinents(): Result<ContinentFetchingQuery.Data> {
        return try {
            val response = apolloClient.query(ContinentFetchingQuery()).execute()

            if (response.hasErrors()) {
                Result.failure(Exception(response.errors?.first()?.message ?: "Unknown GraphQL error"))
            } else {
                response.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}