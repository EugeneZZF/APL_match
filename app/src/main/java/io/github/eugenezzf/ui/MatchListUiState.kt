package io.github.eugenezzf.ui

import io.github.eugenezzf.domain.model.Match

data class MatchListUiState(
    val matches: List<Match> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val errorMessage: String? = null,
    val selectedMatch: Match? = null
)
