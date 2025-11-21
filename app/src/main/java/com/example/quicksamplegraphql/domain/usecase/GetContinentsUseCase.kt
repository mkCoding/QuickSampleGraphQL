package com.example.quicksamplegraphql.domain.usecase

import com.example.quicksamplegraphql.domain.model.Continent
import com.example.quicksamplegraphql.domain.repository.CountryRepo
import javax.inject.Inject

class GetContinentsUseCase @Inject constructor(
private val repo: CountryRepo
) {

    /**
     * Executes the use case to fetch continents.
     * Returns a Kotlin Result wrapping a List of domain Continent models.
     */
    suspend operator fun invoke(): Result<List<Continent>> {
        return repo.getContinents().map { data ->
            // Map Apollo GraphQL generated ContinentFetchingQuery.Continent
            // to your domain Continent model
            data.continents.map {
                Continent(
                    name = it.name,
                    code = it.code
                )
            }
        }
    }
}