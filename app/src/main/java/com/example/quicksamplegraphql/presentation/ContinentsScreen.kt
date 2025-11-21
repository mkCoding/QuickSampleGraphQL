package com.example.quicksamplegraphql.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quicksamplegraphql.domain.model.Continent

@Composable
fun ContinentsScreen(
    viewModel: ContinentsViewModel? = null,
    previewState: ContinentUiState? = null
) {
    // If previewState is provided, use it.
    val state: ContinentUiState = previewState ?: run {
        // Runtime: get state from ViewModel
        val vm = viewModel ?: hiltViewModel<ContinentsViewModel>()
        val s by vm.uiState.collectAsState()
        s
    }

    when {
        state.isLoading -> CircularProgressIndicator()
        state.error != null -> Text("Error: ${state.error}")
        else -> {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 30.dp).fillMaxSize(),

            ) {
                items(state.continents) { continent ->
                    Text(
                        "${continent.name} (${continent.code})",
                        fontSize = 30.sp
                        )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ContinentsScreenPreview() {
    val fakeState = ContinentUiState(
        isLoading = false,
        continents = listOf(
            Continent(name = "Europe", code = "EU"),
            Continent(name = "Asia", code = "AS")
        ),
        error = null
    )

    Column(Modifier.fillMaxSize()) {

        ContinentsScreen(previewState = fakeState)


    }
}
